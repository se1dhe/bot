package dev.se1dhe.bot.util.menu;

import dev.se1dhe.bot.model.DbUser;
import dev.se1dhe.bot.service.LocalizationService;
import org.springframework.data.domain.Page;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardRow;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class Menu {

    public static InlineKeyboardMarkup channelMenu(DbUser dbUser){
        return InlineKeyboardMarkup.builder()
                .keyboard(
                        List.of(
                                new InlineKeyboardRow(Arrays.asList(
                                        InlineKeyboardButton.builder()
                                                .text(LocalizationService.getString("channels.add", dbUser.getLang()))
                                                .callbackData("channel-add")
                                                .build(),
                                        InlineKeyboardButton.builder()
                                                .text(LocalizationService.getString("channels.list", dbUser.getLang()))
                                                .callbackData("channel-list")
                                                .build()
                                ))
                        )
                )
                .build();
    }



    public static InlineKeyboardMarkup mainMenu(DbUser dbUser) {
        return InlineKeyboardMarkup.builder()
                .keyboard(
                        Arrays.asList(
                                new InlineKeyboardRow(Arrays.asList(
                                        InlineKeyboardButton.builder()
                                                .text(LocalizationService.getString("adminMenu.fastContest", dbUser.getLang()))
                                                .callbackData("fast-contest-add")
                                                .build(),
                                        InlineKeyboardButton.builder()
                                                .text(LocalizationService.getString("adminMenu.createContest", dbUser.getLang()))
                                                .callbackData("contest-add")
                                                .build()
                                )),
                                new InlineKeyboardRow(Arrays.asList(
                                        InlineKeyboardButton.builder()
                                                .text(LocalizationService.getString("adminMenu.management", dbUser.getLang()))
                                                .callbackData("control-contest")
                                                .build(),
                                        InlineKeyboardButton.builder()
                                                .text(LocalizationService.getString("adminMenu.channels", dbUser.getLang()))
                                                .callbackData("channel-add")
                                                .build()
                                ))

                        )
                )
                .build();
    }



}