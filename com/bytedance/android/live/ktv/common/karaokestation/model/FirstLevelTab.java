package com.bytedance.android.live.ktv.common.karaokestation.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class FirstLevelTab {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FirstLevelTab[] $VALUES;
    public static final FirstLevelTab AudienceSingTab;
    public static final FirstLevelTab FirstOpenTab;
    public static final FirstLevelTab MySongTab;
    public static final FirstLevelTab OrderSongTab;
    public static final FirstLevelTab OrderedSongTab;
    public static final FirstLevelTab PersonalKaraokeSungTab;
    public static final FirstLevelTab RealTimeChorusTab;
    public static final FirstLevelTab Unknown;
    public static final FirstLevelTab WantListenTab;
    public final int value;

    public static EnumEntries<FirstLevelTab> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FirstLevelTab[] values() {
        return (FirstLevelTab[]) $VALUES.clone();
    }

    static {
        FirstLevelTab firstLevelTab = new FirstLevelTab("Unknown", 0, 0);
        Unknown = firstLevelTab;
        FirstLevelTab firstLevelTab2 = new FirstLevelTab("FirstOpenTab", 1, 1);
        FirstOpenTab = firstLevelTab2;
        FirstLevelTab firstLevelTab3 = new FirstLevelTab("OrderedSongTab", 2, 2);
        OrderedSongTab = firstLevelTab3;
        FirstLevelTab firstLevelTab4 = new FirstLevelTab("OrderSongTab", 3, 3);
        OrderSongTab = firstLevelTab4;
        FirstLevelTab firstLevelTab5 = new FirstLevelTab("MySongTab", 4, 4);
        MySongTab = firstLevelTab5;
        FirstLevelTab firstLevelTab6 = new FirstLevelTab("PersonalKaraokeSungTab", 5, 5);
        PersonalKaraokeSungTab = firstLevelTab6;
        FirstLevelTab firstLevelTab7 = new FirstLevelTab("RealTimeChorusTab", 6, 6);
        RealTimeChorusTab = firstLevelTab7;
        FirstLevelTab firstLevelTab8 = new FirstLevelTab("WantListenTab", 7, 100);
        WantListenTab = firstLevelTab8;
        FirstLevelTab firstLevelTab9 = new FirstLevelTab("AudienceSingTab", 8, 101);
        AudienceSingTab = firstLevelTab9;
        FirstLevelTab[] firstLevelTabArr = {firstLevelTab, firstLevelTab2, firstLevelTab3, firstLevelTab4, firstLevelTab5, firstLevelTab6, firstLevelTab7, firstLevelTab8, firstLevelTab9};
        $VALUES = firstLevelTabArr;
        $ENTRIES = EnumEntriesKt.enumEntries(firstLevelTabArr);
    }

    public static FirstLevelTab valueOf(String str) {
        return (FirstLevelTab) Enum.valueOf(FirstLevelTab.class, str);
    }

    public FirstLevelTab(String str, int i, int i2) {
        this.value = i2;
    }
}
