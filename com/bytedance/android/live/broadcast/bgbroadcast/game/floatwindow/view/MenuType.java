package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class MenuType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MenuType[] $VALUES;
    public static final MenuType GIFT;
    public static final MenuType MANAGEMENT;
    public static final MenuType MESSAGE;
    public static final MenuType PROMOTE;
    public static final MenuType SETUP;
    public static final MenuType UNKNOWN;
    public final String menu;
    public final int viewType;

    public static EnumEntries<MenuType> getEntries() {
        return $ENTRIES;
    }

    public final String getMenu() {
        return this.menu;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public static MenuType[] values() {
        return (MenuType[]) $VALUES.clone();
    }

    static {
        MenuType menuType = new MenuType("UNKNOWN", 0, "未知", 0);
        UNKNOWN = menuType;
        MenuType menuType2 = new MenuType("MESSAGE", 1, "消息", 1);
        MESSAGE = menuType2;
        MenuType menuType3 = new MenuType("GIFT", 2, "礼物", 2);
        GIFT = menuType3;
        MenuType menuType4 = new MenuType("PROMOTE", 3, "推广", 3);
        PROMOTE = menuType4;
        MenuType menuType5 = new MenuType("MANAGEMENT", 4, "队伍", 4);
        MANAGEMENT = menuType5;
        MenuType menuType6 = new MenuType("SETUP", 5, "设置", 5);
        SETUP = menuType6;
        MenuType[] menuTypeArr = {menuType, menuType2, menuType3, menuType4, menuType5, menuType6};
        $VALUES = menuTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(menuTypeArr);
    }

    public static MenuType valueOf(String str) {
        return (MenuType) Enum.valueOf(MenuType.class, str);
    }

    public MenuType(String str, int i, String str2, int i2) {
        this.menu = str2;
        this.viewType = i2;
    }
}
