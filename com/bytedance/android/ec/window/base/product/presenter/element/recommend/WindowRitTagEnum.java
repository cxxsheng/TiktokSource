package com.bytedance.android.ec.window.base.product.presenter.element.recommend;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class WindowRitTagEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowRitTagEnum[] $VALUES;
    public static final WindowRitTagEnum WINDOW_EQUAL_LIVE;
    public static final WindowRitTagEnum WINDOW_HOT_LIVE;
    public static final WindowRitTagEnum WINDOW_LIMIT_TIME_SPECIAL;
    public static final WindowRitTagEnum WINDOW_SELLPOINT_AUTHOR_SAY;
    public static final WindowRitTagEnum WINDOW_SELLPOINT_INVENTORY;
    public static final WindowRitTagEnum WINDOW_SELLPOINT_RANK;
    public final String labelName;

    public static EnumEntries<WindowRitTagEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getLabelName() {
        return this.labelName;
    }

    public static WindowRitTagEnum[] values() {
        return (WindowRitTagEnum[]) $VALUES.clone();
    }

    static {
        WindowRitTagEnum windowRitTagEnum = new WindowRitTagEnum("WINDOW_SELLPOINT_INVENTORY", 0, "window_sellpoint_inventory");
        WINDOW_SELLPOINT_INVENTORY = windowRitTagEnum;
        WindowRitTagEnum windowRitTagEnum2 = new WindowRitTagEnum("WINDOW_SELLPOINT_RANK", 1, "window_sellpoint_rank");
        WINDOW_SELLPOINT_RANK = windowRitTagEnum2;
        WindowRitTagEnum windowRitTagEnum3 = new WindowRitTagEnum("WINDOW_SELLPOINT_AUTHOR_SAY", 2, "window_sellpoint_author_say");
        WINDOW_SELLPOINT_AUTHOR_SAY = windowRitTagEnum3;
        WindowRitTagEnum windowRitTagEnum4 = new WindowRitTagEnum("WINDOW_LIMIT_TIME_SPECIAL", 3, "window_limit_time_special");
        WINDOW_LIMIT_TIME_SPECIAL = windowRitTagEnum4;
        WindowRitTagEnum windowRitTagEnum5 = new WindowRitTagEnum("WINDOW_EQUAL_LIVE", 4, "window_equal_live");
        WINDOW_EQUAL_LIVE = windowRitTagEnum5;
        WindowRitTagEnum windowRitTagEnum6 = new WindowRitTagEnum("WINDOW_HOT_LIVE", 5, "window_hot_live");
        WINDOW_HOT_LIVE = windowRitTagEnum6;
        WindowRitTagEnum[] windowRitTagEnumArr = {windowRitTagEnum, windowRitTagEnum2, windowRitTagEnum3, windowRitTagEnum4, windowRitTagEnum5, windowRitTagEnum6};
        $VALUES = windowRitTagEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowRitTagEnumArr);
    }

    public static WindowRitTagEnum valueOf(String str) {
        return (WindowRitTagEnum) Enum.valueOf(WindowRitTagEnum.class, str);
    }

    public WindowRitTagEnum(String str, int i, String str2) {
        this.labelName = str2;
    }
}
