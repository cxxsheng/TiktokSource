package com.bytedance.android.live.revlink.impl.behavior;

import X.C17A7;
import X.C17AG;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class PkPanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PkPanelType[] $VALUES;
    public static final PkPanelType Anchor;
    public static final C17AG Companion;
    public static final PkPanelType GAME;
    public static final PkPanelType PK;

    public static EnumEntries<PkPanelType> getEntries() {
        return $ENTRIES;
    }

    public static PkPanelType[] values() {
        return (PkPanelType[]) $VALUES.clone();
    }

    public final int toConstInt() {
        int i = C17A7.LIZ[ordinal()];
        if (i != 1) {
            if (i == 2) {
                return 1;
            }
            if (i == 3) {
                return 2;
            }
            throw new NoWhenBranchMatchedException();
        }
        return 0;
    }

    static {
        PkPanelType pkPanelType = new PkPanelType("PK", 0);
        PK = pkPanelType;
        PkPanelType pkPanelType2 = new PkPanelType("Anchor", 1);
        Anchor = pkPanelType2;
        PkPanelType pkPanelType3 = new PkPanelType("GAME", 2);
        GAME = pkPanelType3;
        PkPanelType[] pkPanelTypeArr = {pkPanelType, pkPanelType2, pkPanelType3};
        $VALUES = pkPanelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pkPanelTypeArr);
        Companion = new C17AG();
    }

    public static PkPanelType valueOf(String str) {
        return (PkPanelType) Enum.valueOf(PkPanelType.class, str);
    }

    public PkPanelType(String str, int i) {
    }
}
