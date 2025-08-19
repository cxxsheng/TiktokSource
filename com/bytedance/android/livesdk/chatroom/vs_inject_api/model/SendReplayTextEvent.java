package com.bytedance.android.livesdk.chatroom.vs_inject_api.model;

import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes34.dex */
public final class SendReplayTextEvent {
    public String LIZ = "";
    public Sender LIZIZ = Sender.Unknown;
    public Map<String, ? extends Object> LIZJ = MapsKt__MapsKt.emptyMap();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Sender {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Sender[] $VALUES;
        public static final Sender CommentWidget;
        public static final Sender Lottery;
        public static final Sender Unknown;
        public static final Sender VsPlusOne;

        public static EnumEntries<Sender> getEntries() {
            return $ENTRIES;
        }

        public static Sender[] values() {
            return (Sender[]) $VALUES.clone();
        }

        static {
            Sender sender = new Sender("Unknown", 0);
            Unknown = sender;
            Sender sender2 = new Sender("CommentWidget", 1);
            CommentWidget = sender2;
            Sender sender3 = new Sender("Lottery", 2);
            Lottery = sender3;
            Sender sender4 = new Sender("VsPlusOne", 3);
            VsPlusOne = sender4;
            Sender[] senderArr = {sender, sender2, sender3, sender4};
            $VALUES = senderArr;
            $ENTRIES = EnumEntriesKt.enumEntries(senderArr);
        }

        public static Sender valueOf(String str) {
            return (Sender) Enum.valueOf(Sender.class, str);
        }

        public Sender(String str, int i) {
        }
    }
}
