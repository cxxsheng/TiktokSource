package com.bytedance.android.live.broadcast.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class SwitchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SwitchType[] $VALUES;
    public static final SwitchType Gift;
    public static final SwitchType LiveFansClub;
    public static final SwitchType RedPacket;
    public static final SwitchType ShoppingFansClub;
    public static final SwitchType Vip;

    public static EnumEntries<SwitchType> getEntries() {
        return $ENTRIES;
    }

    public static SwitchType[] values() {
        return (SwitchType[]) $VALUES.clone();
    }

    static {
        SwitchType switchType = new SwitchType("Gift", 0);
        Gift = switchType;
        SwitchType switchType2 = new SwitchType("Vip", 1);
        Vip = switchType2;
        SwitchType switchType3 = new SwitchType("LiveFansClub", 2);
        LiveFansClub = switchType3;
        SwitchType switchType4 = new SwitchType("ShoppingFansClub", 3);
        ShoppingFansClub = switchType4;
        SwitchType switchType5 = new SwitchType("RedPacket", 4);
        RedPacket = switchType5;
        SwitchType[] switchTypeArr = {switchType, switchType2, switchType3, switchType4, switchType5};
        $VALUES = switchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(switchTypeArr);
    }

    public static SwitchType valueOf(String str) {
        return (SwitchType) Enum.valueOf(SwitchType.class, str);
    }

    public SwitchType(String str, int i) {
    }
}
