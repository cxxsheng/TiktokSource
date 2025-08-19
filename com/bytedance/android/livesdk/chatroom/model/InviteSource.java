package com.bytedance.android.livesdk.chatroom.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class InviteSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InviteSource[] $VALUES;
    public static final Companion Companion;
    public static final InviteSource FROM_MUTUAL_FOLLOW;
    public static final InviteSource FROM_RECOMMEND;
    public static final InviteSource FROM_SEARCH;
    public static final InviteSource RANDOM_MATCH;
    public static final InviteSource UNKNOWN;
    public final int value;

    public static EnumEntries<InviteSource> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static InviteSource[] values() {
        return (InviteSource[]) $VALUES.clone();
    }

    static {
        InviteSource inviteSource = new InviteSource("UNKNOWN", 0, 0);
        UNKNOWN = inviteSource;
        InviteSource inviteSource2 = new InviteSource("FROM_MUTUAL_FOLLOW", 1, 1);
        FROM_MUTUAL_FOLLOW = inviteSource2;
        InviteSource inviteSource3 = new InviteSource("FROM_RECOMMEND", 2, 2);
        FROM_RECOMMEND = inviteSource3;
        InviteSource inviteSource4 = new InviteSource("FROM_SEARCH", 3, 3);
        FROM_SEARCH = inviteSource4;
        InviteSource inviteSource5 = new InviteSource("RANDOM_MATCH", 4, 4);
        RANDOM_MATCH = inviteSource5;
        InviteSource[] inviteSourceArr = {inviteSource, inviteSource2, inviteSource3, inviteSource4, inviteSource5};
        $VALUES = inviteSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inviteSourceArr);
        Companion = new Companion();
    }

    public static InviteSource valueOf(String str) {
        return (InviteSource) Enum.valueOf(InviteSource.class, str);
    }

    public static final class Companion {
        public final InviteSource fromInt(Integer num) {
            for (InviteSource inviteSource : InviteSource.values()) {
                int value = inviteSource.getValue();
                if (num != null && value == num.intValue()) {
                    return inviteSource;
                }
            }
            return InviteSource.UNKNOWN;
        }
    }

    public InviteSource(String str, int i, int i2) {
        this.value = i2;
    }
}
