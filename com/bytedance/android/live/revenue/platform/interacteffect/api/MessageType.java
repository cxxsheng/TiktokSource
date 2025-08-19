package com.bytedance.android.live.revenue.platform.interacteffect.api;

import X.C21104517bc;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class MessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MessageType[] $VALUES;
    public static final C21104517bc Companion;
    public static final MessageType MSG_TYPE_LIVE_GIFT_NOTIFY;
    public static final MessageType MSG_TYPE_LIVE_INTERACTION;
    public static final MessageType UNKNOWN;
    public final int value;

    public static EnumEntries<MessageType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MessageType[] values() {
        return (MessageType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.17bc] */
    static {
        MessageType messageType = new MessageType("MSG_TYPE_LIVE_INTERACTION", 0, 40);
        MSG_TYPE_LIVE_INTERACTION = messageType;
        MessageType messageType2 = new MessageType("MSG_TYPE_LIVE_GIFT_NOTIFY", 1, 57);
        MSG_TYPE_LIVE_GIFT_NOTIFY = messageType2;
        MessageType messageType3 = new MessageType("UNKNOWN", 2, -1);
        UNKNOWN = messageType3;
        MessageType[] messageTypeArr = {messageType, messageType2, messageType3};
        $VALUES = messageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(messageTypeArr);
        Companion = new Object() { // from class: X.17bc
        };
    }

    public static MessageType valueOf(String str) {
        return (MessageType) Enum.valueOf(MessageType.class, str);
    }

    public MessageType(String str, int i, int i2) {
        this.value = i2;
    }
}
