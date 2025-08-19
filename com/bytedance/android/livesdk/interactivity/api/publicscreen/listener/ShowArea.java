package com.bytedance.android.livesdk.interactivity.api.publicscreen.listener;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ShowArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShowArea[] $VALUES;
    public static final ShowArea Float;
    public static final ShowArea Fold;
    public static final ShowArea Scroll;

    public static EnumEntries<ShowArea> getEntries() {
        return $ENTRIES;
    }

    public static ShowArea[] values() {
        return (ShowArea[]) $VALUES.clone();
    }

    static {
        ShowArea showArea = new ShowArea("Scroll", 0);
        Scroll = showArea;
        ShowArea showArea2 = new ShowArea("Fold", 1);
        Fold = showArea2;
        ShowArea showArea3 = new ShowArea("Float", 2);
        Float = showArea3;
        ShowArea[] showAreaArr = {showArea, showArea2, showArea3};
        $VALUES = showAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(showAreaArr);
    }

    public static ShowArea valueOf(String str) {
        return (ShowArea) Enum.valueOf(ShowArea.class, str);
    }

    public ShowArea(String str, int i) {
    }
}
