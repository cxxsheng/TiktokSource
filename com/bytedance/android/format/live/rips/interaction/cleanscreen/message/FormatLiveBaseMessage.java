package com.bytedance.android.format.live.rips.interaction.cleanscreen.message;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes46.dex */
public abstract class FormatLiveBaseMessage {
    public abstract int LIZ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MessageType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MessageType[] $VALUES;
        public static final MessageType CHAT;
        public static final MessageType REPLY;
        public static final MessageType SYSTEM;
        public final int type;

        public static EnumEntries<MessageType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static MessageType[] values() {
            return (MessageType[]) $VALUES.clone();
        }

        static {
            MessageType messageType = new MessageType("CHAT", 0, 0);
            CHAT = messageType;
            MessageType messageType2 = new MessageType("SYSTEM", 1, 1);
            SYSTEM = messageType2;
            MessageType messageType3 = new MessageType("REPLY", 2, 2);
            REPLY = messageType3;
            MessageType[] messageTypeArr = {messageType, messageType2, messageType3};
            $VALUES = messageTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(messageTypeArr);
        }

        public static MessageType valueOf(String str) {
            return (MessageType) Enum.valueOf(MessageType.class, str);
        }

        public MessageType(String str, int i, int i2) {
            this.type = i2;
        }
    }
}
