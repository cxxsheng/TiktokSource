package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class HotMsgType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HotMsgType[] $VALUES;
    public static final HotMsgType AggregateMsg;
    public static final HotMsgType ConfrontMsg;
    public static final HotMsgType UnknownMsg;
    public final int id;

    public static EnumEntries<HotMsgType> getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }

    public static HotMsgType[] values() {
        return (HotMsgType[]) $VALUES.clone();
    }

    static {
        HotMsgType hotMsgType = new HotMsgType("UnknownMsg", 0, 0);
        UnknownMsg = hotMsgType;
        HotMsgType hotMsgType2 = new HotMsgType("ConfrontMsg", 1, 1);
        ConfrontMsg = hotMsgType2;
        HotMsgType hotMsgType3 = new HotMsgType("AggregateMsg", 2, 2);
        AggregateMsg = hotMsgType3;
        HotMsgType[] hotMsgTypeArr = {hotMsgType, hotMsgType2, hotMsgType3};
        $VALUES = hotMsgTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hotMsgTypeArr);
    }

    public static HotMsgType valueOf(String str) {
        return (HotMsgType) Enum.valueOf(HotMsgType.class, str);
    }

    public HotMsgType(String str, int i, int i2) {
        this.id = i2;
    }
}
