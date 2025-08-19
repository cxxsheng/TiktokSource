package com.bytedance.android.live.revlink.link.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class UILayoutIOSIndex {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UILayoutIOSIndex[] $VALUES;
    public static final UILayoutIOSIndex DoublePK;
    public static final UILayoutIOSIndex LinkGameHorizontal;
    public static final UILayoutIOSIndex MultiFocus;
    public static final UILayoutIOSIndex MultiFullIncludeScreenV;
    public static final UILayoutIOSIndex MultiFullScreenH;
    public static final UILayoutIOSIndex MultiNormal;
    public static final UILayoutIOSIndex None;
    public static final UILayoutIOSIndex PKGame;
    public static final UILayoutIOSIndex PKWithGuest;

    public static EnumEntries<UILayoutIOSIndex> getEntries() {
        return $ENTRIES;
    }

    public static UILayoutIOSIndex[] values() {
        return (UILayoutIOSIndex[]) $VALUES.clone();
    }

    static {
        UILayoutIOSIndex uILayoutIOSIndex = new UILayoutIOSIndex("None", 0);
        None = uILayoutIOSIndex;
        UILayoutIOSIndex uILayoutIOSIndex2 = new UILayoutIOSIndex("DoublePK", 1);
        DoublePK = uILayoutIOSIndex2;
        UILayoutIOSIndex uILayoutIOSIndex3 = new UILayoutIOSIndex("PKWithGuest", 2);
        PKWithGuest = uILayoutIOSIndex3;
        UILayoutIOSIndex uILayoutIOSIndex4 = new UILayoutIOSIndex("PKGame", 3);
        PKGame = uILayoutIOSIndex4;
        UILayoutIOSIndex uILayoutIOSIndex5 = new UILayoutIOSIndex("MultiNormal", 4);
        MultiNormal = uILayoutIOSIndex5;
        UILayoutIOSIndex uILayoutIOSIndex6 = new UILayoutIOSIndex("MultiFocus", 5);
        MultiFocus = uILayoutIOSIndex6;
        UILayoutIOSIndex uILayoutIOSIndex7 = new UILayoutIOSIndex("MultiFullIncludeScreenV", 6);
        MultiFullIncludeScreenV = uILayoutIOSIndex7;
        UILayoutIOSIndex uILayoutIOSIndex8 = new UILayoutIOSIndex("MultiFullScreenH", 7);
        MultiFullScreenH = uILayoutIOSIndex8;
        UILayoutIOSIndex uILayoutIOSIndex9 = new UILayoutIOSIndex("LinkGameHorizontal", 8);
        LinkGameHorizontal = uILayoutIOSIndex9;
        UILayoutIOSIndex[] uILayoutIOSIndexArr = {uILayoutIOSIndex, uILayoutIOSIndex2, uILayoutIOSIndex3, uILayoutIOSIndex4, uILayoutIOSIndex5, uILayoutIOSIndex6, uILayoutIOSIndex7, uILayoutIOSIndex8, uILayoutIOSIndex9};
        $VALUES = uILayoutIOSIndexArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uILayoutIOSIndexArr);
    }

    public static UILayoutIOSIndex valueOf(String str) {
        return (UILayoutIOSIndex) Enum.valueOf(UILayoutIOSIndex.class, str);
    }

    public UILayoutIOSIndex(String str, int i) {
    }
}
