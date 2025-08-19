package com.bytedance.android.live.profit.fansclub.panel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes26.dex */
public final class FansClubPanelTypes {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FansClubPanelTypes[] $VALUES;
    public static final FansClubPanelTypes Lynx;
    public static final FansClubPanelTypes Native;
    public static final FansClubPanelTypes Redirect;
    public static final FansClubPanelTypes Web;

    public static EnumEntries<FansClubPanelTypes> getEntries() {
        return $ENTRIES;
    }

    public static FansClubPanelTypes[] values() {
        return (FansClubPanelTypes[]) $VALUES.clone();
    }

    static {
        FansClubPanelTypes fansClubPanelTypes = new FansClubPanelTypes("Native", 0);
        Native = fansClubPanelTypes;
        FansClubPanelTypes fansClubPanelTypes2 = new FansClubPanelTypes("Web", 1);
        Web = fansClubPanelTypes2;
        FansClubPanelTypes fansClubPanelTypes3 = new FansClubPanelTypes("Lynx", 2);
        Lynx = fansClubPanelTypes3;
        FansClubPanelTypes fansClubPanelTypes4 = new FansClubPanelTypes("Redirect", 3);
        Redirect = fansClubPanelTypes4;
        FansClubPanelTypes[] fansClubPanelTypesArr = {fansClubPanelTypes, fansClubPanelTypes2, fansClubPanelTypes3, fansClubPanelTypes4};
        $VALUES = fansClubPanelTypesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fansClubPanelTypesArr);
    }

    public static FansClubPanelTypes valueOf(String str) {
        return (FansClubPanelTypes) Enum.valueOf(FansClubPanelTypes.class, str);
    }

    public FansClubPanelTypes(String str, int i) {
    }
}
