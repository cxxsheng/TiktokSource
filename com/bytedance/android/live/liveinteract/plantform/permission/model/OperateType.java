package com.bytedance.android.live.liveinteract.plantform.permission.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class OperateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OperateType[] $VALUES;
    public static final OperateType APPLY;
    public static final OperateType JOIN;
    public static final OperateType MIDI;
    public static final OperateType PRE_APPLY;
    public static final OperateType PRE_REPLY;
    public static final OperateType REPLY;
    public static final OperateType RESUME;
    public static final OperateType UniversalAnimForSaas;
    public final String opTypeStr;

    public static EnumEntries<OperateType> getEntries() {
        return $ENTRIES;
    }

    public final String getOpTypeStr() {
        return this.opTypeStr;
    }

    public static OperateType[] values() {
        return (OperateType[]) $VALUES.clone();
    }

    static {
        OperateType operateType = new OperateType("APPLY", 0, "apply");
        APPLY = operateType;
        OperateType operateType2 = new OperateType("REPLY", 1, "replay");
        REPLY = operateType2;
        OperateType operateType3 = new OperateType("PRE_APPLY", 2, "pre_apply");
        PRE_APPLY = operateType3;
        OperateType operateType4 = new OperateType("RESUME", 3, "resume");
        RESUME = operateType4;
        OperateType operateType5 = new OperateType("JOIN", 4, "join");
        JOIN = operateType5;
        OperateType operateType6 = new OperateType("PRE_REPLY", 5, "pre_reply");
        PRE_REPLY = operateType6;
        OperateType operateType7 = new OperateType("MIDI", 6, "midi");
        MIDI = operateType7;
        OperateType operateType8 = new OperateType("UniversalAnimForSaas", 7, "universal_anim_for_saas");
        UniversalAnimForSaas = operateType8;
        OperateType[] operateTypeArr = {operateType, operateType2, operateType3, operateType4, operateType5, operateType6, operateType7, operateType8};
        $VALUES = operateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(operateTypeArr);
    }

    public static OperateType valueOf(String str) {
        return (OperateType) Enum.valueOf(OperateType.class, str);
    }

    public OperateType(String str, int i, String str2) {
        this.opTypeStr = str2;
    }
}
