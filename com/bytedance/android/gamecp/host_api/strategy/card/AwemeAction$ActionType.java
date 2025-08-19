package com.bytedance.android.gamecp.host_api.strategy.card;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class AwemeAction$ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AwemeAction$ActionType[] $VALUES;
    public static final AwemeAction$ActionType ACTION_COLLECT;
    public static final AwemeAction$ActionType ACTION_COMMENT;
    public static final AwemeAction$ActionType ACTION_DIGG;
    public static final AwemeAction$ActionType ACTION_MUTE;
    public static final AwemeAction$ActionType ACTION_SHARE;
    public static final AwemeAction$ActionType UNDEFINED;
    public final int type;

    public static EnumEntries<AwemeAction$ActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static AwemeAction$ActionType[] values() {
        return (AwemeAction$ActionType[]) $VALUES.clone();
    }

    static {
        AwemeAction$ActionType awemeAction$ActionType = new AwemeAction$ActionType("UNDEFINED", 0, 0);
        UNDEFINED = awemeAction$ActionType;
        AwemeAction$ActionType awemeAction$ActionType2 = new AwemeAction$ActionType("ACTION_DIGG", 1, 1);
        ACTION_DIGG = awemeAction$ActionType2;
        AwemeAction$ActionType awemeAction$ActionType3 = new AwemeAction$ActionType("ACTION_COLLECT", 2, 2);
        ACTION_COLLECT = awemeAction$ActionType3;
        AwemeAction$ActionType awemeAction$ActionType4 = new AwemeAction$ActionType("ACTION_SHARE", 3, 3);
        ACTION_SHARE = awemeAction$ActionType4;
        AwemeAction$ActionType awemeAction$ActionType5 = new AwemeAction$ActionType("ACTION_COMMENT", 4, 4);
        ACTION_COMMENT = awemeAction$ActionType5;
        AwemeAction$ActionType awemeAction$ActionType6 = new AwemeAction$ActionType("ACTION_MUTE", 5, 5);
        ACTION_MUTE = awemeAction$ActionType6;
        AwemeAction$ActionType[] awemeAction$ActionTypeArr = {awemeAction$ActionType, awemeAction$ActionType2, awemeAction$ActionType3, awemeAction$ActionType4, awemeAction$ActionType5, awemeAction$ActionType6};
        $VALUES = awemeAction$ActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(awemeAction$ActionTypeArr);
    }

    public static AwemeAction$ActionType valueOf(String str) {
        return (AwemeAction$ActionType) Enum.valueOf(AwemeAction$ActionType.class, str);
    }

    public AwemeAction$ActionType(String str, int i, int i2) {
        this.type = i2;
    }
}
