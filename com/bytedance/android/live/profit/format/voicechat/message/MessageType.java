package com.bytedance.android.live.profit.format.voicechat.message;

import X.C19913512p0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class MessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MessageType[] $VALUES;
    public static final MessageType AGENT_STATE;
    public static final C19913512p0 Companion;
    public static final MessageType UNKNOWN;
    public static final MessageType WARMUP_TOPIC;
    public final String type;

    public static EnumEntries<MessageType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static MessageType[] values() {
        return (MessageType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.12p0] */
    static {
        MessageType messageType = new MessageType("AGENT_STATE", 0, "agent_state");
        AGENT_STATE = messageType;
        MessageType messageType2 = new MessageType("WARMUP_TOPIC", 1, "warmup_topic");
        WARMUP_TOPIC = messageType2;
        MessageType messageType3 = new MessageType("UNKNOWN", 2, "unknown");
        UNKNOWN = messageType3;
        MessageType[] messageTypeArr = {messageType, messageType2, messageType3};
        $VALUES = messageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(messageTypeArr);
        Companion = new Object() { // from class: X.12p0
        };
    }

    public static MessageType valueOf(String str) {
        return (MessageType) Enum.valueOf(MessageType.class, str);
    }

    public MessageType(String str, int i, String str2) {
        this.type = str2;
    }
}
