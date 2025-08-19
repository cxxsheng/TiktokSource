package com.bytedance.android.live.profit.vote.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class VoteType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VoteType[] $VALUES;
    public static final VoteType Ktv;
    public static final VoteType Normal;
    public final long value;

    public static EnumEntries<VoteType> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static VoteType[] values() {
        return (VoteType[]) $VALUES.clone();
    }

    static {
        VoteType voteType = new VoteType("Normal", 0, 1L);
        Normal = voteType;
        VoteType voteType2 = new VoteType("Ktv", 1, 2L);
        Ktv = voteType2;
        VoteType[] voteTypeArr = {voteType, voteType2};
        $VALUES = voteTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(voteTypeArr);
    }

    public static VoteType valueOf(String str) {
        return (VoteType) Enum.valueOf(VoteType.class, str);
    }

    public VoteType(String str, int i, long j) {
        this.value = j;
    }
}
