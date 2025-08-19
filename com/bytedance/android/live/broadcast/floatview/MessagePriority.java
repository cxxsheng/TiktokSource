package com.bytedance.android.live.broadcast.floatview;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class MessagePriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MessagePriority[] $VALUES;
    public static final MessagePriority MESSAGE_1;
    public static final MessagePriority MESSAGE_2;
    public static final MessagePriority MESSAGE_3;
    public static final MessagePriority MESSAGE_4;
    public static final MessagePriority MESSAGE_5;
    public static final MessagePriority MESSAGE_6;
    public static final MessagePriority MESSAGE_7;
    public static final MessagePriority NONE;
    public final String logStr;
    public final int priority;

    public static EnumEntries<MessagePriority> getEntries() {
        return $ENTRIES;
    }

    public final String getLogStr() {
        return this.logStr;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static MessagePriority[] values() {
        return (MessagePriority[]) $VALUES.clone();
    }

    static {
        MessagePriority messagePriority = new MessagePriority("MESSAGE_7", 0, 700, "7");
        MESSAGE_7 = messagePriority;
        MessagePriority messagePriority2 = new MessagePriority("MESSAGE_6", 1, 600, "6");
        MESSAGE_6 = messagePriority2;
        MessagePriority messagePriority3 = new MessagePriority("MESSAGE_5", 2, LivePhotoEditExperiments.DEFAULT, "5");
        MESSAGE_5 = messagePriority3;
        MessagePriority messagePriority4 = new MessagePriority("MESSAGE_4", 3, 400, "4");
        MESSAGE_4 = messagePriority4;
        MessagePriority messagePriority5 = new MessagePriority("MESSAGE_3", 4, 300, "3");
        MESSAGE_3 = messagePriority5;
        MessagePriority messagePriority6 = new MessagePriority("MESSAGE_2", 5, CameraPositionSearchWaitTime.DEFAULT, "2");
        MESSAGE_2 = messagePriority6;
        MessagePriority messagePriority7 = new MessagePriority("MESSAGE_1", 6, 100, ProfileManager.VERSION);
        MESSAGE_1 = messagePriority7;
        MessagePriority messagePriority8 = new MessagePriority("NONE", 7, 0, "0");
        NONE = messagePriority8;
        MessagePriority[] messagePriorityArr = {messagePriority, messagePriority2, messagePriority3, messagePriority4, messagePriority5, messagePriority6, messagePriority7, messagePriority8};
        $VALUES = messagePriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(messagePriorityArr);
    }

    public static MessagePriority valueOf(String str) {
        return (MessagePriority) Enum.valueOf(MessagePriority.class, str);
    }

    public MessagePriority(String str, int i, int i2, String str2) {
        this.priority = i2;
        this.logStr = str2;
    }
}
