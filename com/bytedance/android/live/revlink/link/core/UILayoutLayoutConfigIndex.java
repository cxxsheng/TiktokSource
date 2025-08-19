package com.bytedance.android.live.revlink.link.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class UILayoutLayoutConfigIndex {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UILayoutLayoutConfigIndex[] $VALUES;
    public static final UILayoutLayoutConfigIndex Focus;
    public static final UILayoutLayoutConfigIndex Full;
    public static final UILayoutLayoutConfigIndex FullRecord;
    public static final UILayoutLayoutConfigIndex FullRecordNormal;
    public static final UILayoutLayoutConfigIndex LinkGameHorizontal;
    public static final UILayoutLayoutConfigIndex LinkGameLandscape;
    public static final UILayoutLayoutConfigIndex MediaFocus;
    public static final UILayoutLayoutConfigIndex MediaNormal;
    public static final UILayoutLayoutConfigIndex Normal;
    public static final UILayoutLayoutConfigIndex PK;
    public static final UILayoutLayoutConfigIndex PKGame;
    public static final UILayoutLayoutConfigIndex PKGameFull;
    public static final UILayoutLayoutConfigIndex PKWithAudience;
    public final int layoutKey;

    public static EnumEntries<UILayoutLayoutConfigIndex> getEntries() {
        return $ENTRIES;
    }

    public final int getLayoutKey() {
        return this.layoutKey;
    }

    public static UILayoutLayoutConfigIndex[] values() {
        return (UILayoutLayoutConfigIndex[]) $VALUES.clone();
    }

    static {
        UILayoutLayoutConfigIndex uILayoutLayoutConfigIndex = new UILayoutLayoutConfigIndex("Normal", 0, 0);
        Normal = uILayoutLayoutConfigIndex;
        UILayoutLayoutConfigIndex uILayoutLayoutConfigIndex2 = new UILayoutLayoutConfigIndex("Focus", 1, 1);
        Focus = uILayoutLayoutConfigIndex2;
        UILayoutLayoutConfigIndex uILayoutLayoutConfigIndex3 = new UILayoutLayoutConfigIndex("Full", 2, 2);
        Full = uILayoutLayoutConfigIndex3;
        UILayoutLayoutConfigIndex uILayoutLayoutConfigIndex4 = new UILayoutLayoutConfigIndex("FullRecord", 3, 3);
        FullRecord = uILayoutLayoutConfigIndex4;
        UILayoutLayoutConfigIndex uILayoutLayoutConfigIndex5 = new UILayoutLayoutConfigIndex("FullRecordNormal", 4, 4);
        FullRecordNormal = uILayoutLayoutConfigIndex5;
        UILayoutLayoutConfigIndex uILayoutLayoutConfigIndex6 = new UILayoutLayoutConfigIndex("PK", 5, 5);
        PK = uILayoutLayoutConfigIndex6;
        UILayoutLayoutConfigIndex uILayoutLayoutConfigIndex7 = new UILayoutLayoutConfigIndex("PKWithAudience", 6, 6);
        PKWithAudience = uILayoutLayoutConfigIndex7;
        UILayoutLayoutConfigIndex uILayoutLayoutConfigIndex8 = new UILayoutLayoutConfigIndex("PKGame", 7, 7);
        PKGame = uILayoutLayoutConfigIndex8;
        UILayoutLayoutConfigIndex uILayoutLayoutConfigIndex9 = new UILayoutLayoutConfigIndex("PKGameFull", 8, 8);
        PKGameFull = uILayoutLayoutConfigIndex9;
        UILayoutLayoutConfigIndex uILayoutLayoutConfigIndex10 = new UILayoutLayoutConfigIndex("LinkGameHorizontal", 9, 9);
        LinkGameHorizontal = uILayoutLayoutConfigIndex10;
        UILayoutLayoutConfigIndex uILayoutLayoutConfigIndex11 = new UILayoutLayoutConfigIndex("LinkGameLandscape", 10, 10);
        LinkGameLandscape = uILayoutLayoutConfigIndex11;
        UILayoutLayoutConfigIndex uILayoutLayoutConfigIndex12 = new UILayoutLayoutConfigIndex("MediaNormal", 11, 10000);
        MediaNormal = uILayoutLayoutConfigIndex12;
        UILayoutLayoutConfigIndex uILayoutLayoutConfigIndex13 = new UILayoutLayoutConfigIndex("MediaFocus", 12, 10001);
        MediaFocus = uILayoutLayoutConfigIndex13;
        UILayoutLayoutConfigIndex[] uILayoutLayoutConfigIndexArr = {uILayoutLayoutConfigIndex, uILayoutLayoutConfigIndex2, uILayoutLayoutConfigIndex3, uILayoutLayoutConfigIndex4, uILayoutLayoutConfigIndex5, uILayoutLayoutConfigIndex6, uILayoutLayoutConfigIndex7, uILayoutLayoutConfigIndex8, uILayoutLayoutConfigIndex9, uILayoutLayoutConfigIndex10, uILayoutLayoutConfigIndex11, uILayoutLayoutConfigIndex12, uILayoutLayoutConfigIndex13};
        $VALUES = uILayoutLayoutConfigIndexArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uILayoutLayoutConfigIndexArr);
    }

    public static UILayoutLayoutConfigIndex valueOf(String str) {
        return (UILayoutLayoutConfigIndex) Enum.valueOf(UILayoutLayoutConfigIndex.class, str);
    }

    public UILayoutLayoutConfigIndex(String str, int i, int i2) {
        this.layoutKey = i2;
    }
}
