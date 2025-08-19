package com.bytedance.android.live.revlink.impl.mergepk.params;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class ReplyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReplyType[] $VALUES;
    public static final ReplyType Accept;
    public static final ReplyType Reject;
    public static final ReplyType Undefined;

    public static EnumEntries<ReplyType> getEntries() {
        return $ENTRIES;
    }

    public static ReplyType[] values() {
        return (ReplyType[]) $VALUES.clone();
    }

    static {
        ReplyType replyType = new ReplyType("Undefined", 0);
        Undefined = replyType;
        ReplyType replyType2 = new ReplyType("Accept", 1);
        Accept = replyType2;
        ReplyType replyType3 = new ReplyType("Reject", 2);
        Reject = replyType3;
        ReplyType[] replyTypeArr = {replyType, replyType2, replyType3};
        $VALUES = replyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(replyTypeArr);
    }

    public static ReplyType valueOf(String str) {
        return (ReplyType) Enum.valueOf(ReplyType.class, str);
    }

    public ReplyType(String str, int i) {
    }
}
