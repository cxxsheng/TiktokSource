package com.bytedance.android.livesdk.interactivity.api.monitorV2.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PSMessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PSMessageType[] $VALUES;
    public static final PSMessageType CHAT;
    public static final PSMessageType GIFT;
    public static final PSMessageType OTHER;
    public static final PSMessageType SYSTEM;
    public final String msgType;

    public static EnumEntries<PSMessageType> getEntries() {
        return $ENTRIES;
    }

    public final String getMsgType() {
        return this.msgType;
    }

    public static PSMessageType[] values() {
        return (PSMessageType[]) $VALUES.clone();
    }

    static {
        PSMessageType pSMessageType = new PSMessageType("CHAT", 0, "chat");
        CHAT = pSMessageType;
        PSMessageType pSMessageType2 = new PSMessageType("GIFT", 1, "gift");
        GIFT = pSMessageType2;
        PSMessageType pSMessageType3 = new PSMessageType("SYSTEM", 2, "system");
        SYSTEM = pSMessageType3;
        PSMessageType pSMessageType4 = new PSMessageType("OTHER", 3, "other");
        OTHER = pSMessageType4;
        PSMessageType[] pSMessageTypeArr = {pSMessageType, pSMessageType2, pSMessageType3, pSMessageType4};
        $VALUES = pSMessageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pSMessageTypeArr);
    }

    public static PSMessageType valueOf(String str) {
        return (PSMessageType) Enum.valueOf(PSMessageType.class, str);
    }

    public PSMessageType(String str, int i, String str2) {
        this.msgType = str2;
    }
}
