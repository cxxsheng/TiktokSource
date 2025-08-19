package com.bytedance.android.live.profit.vote.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class VoteMessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VoteMessageType[] $VALUES;
    public static final VoteMessageType Create;
    public static final VoteMessageType Finish;
    public static final VoteMessageType Pause;
    public static final VoteMessageType Resume;
    public static final VoteMessageType Update;
    public final long value;

    public static EnumEntries<VoteMessageType> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static VoteMessageType[] values() {
        return (VoteMessageType[]) $VALUES.clone();
    }

    static {
        VoteMessageType voteMessageType = new VoteMessageType("Update", 0, 1L);
        Update = voteMessageType;
        VoteMessageType voteMessageType2 = new VoteMessageType("Finish", 1, 2L);
        Finish = voteMessageType2;
        VoteMessageType voteMessageType3 = new VoteMessageType("Create", 2, 3L);
        Create = voteMessageType3;
        VoteMessageType voteMessageType4 = new VoteMessageType("Pause", 3, 4L);
        Pause = voteMessageType4;
        VoteMessageType voteMessageType5 = new VoteMessageType("Resume", 4, 5L);
        Resume = voteMessageType5;
        VoteMessageType[] voteMessageTypeArr = {voteMessageType, voteMessageType2, voteMessageType3, voteMessageType4, voteMessageType5};
        $VALUES = voteMessageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(voteMessageTypeArr);
    }

    public static VoteMessageType valueOf(String str) {
        return (VoteMessageType) Enum.valueOf(VoteMessageType.class, str);
    }

    public VoteMessageType(String str, int i, long j) {
        this.value = j;
    }
}
