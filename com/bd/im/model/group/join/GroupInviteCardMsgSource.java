package com.bd.im.model.group.join;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class GroupInviteCardMsgSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GroupInviteCardMsgSource[] $VALUES;
    public static final GroupInviteCardMsgSource DEFAULT_SEND;
    public static final GroupInviteCardMsgSource FORWARD;
    public final int value;

    public static EnumEntries<GroupInviteCardMsgSource> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GroupInviteCardMsgSource[] values() {
        return (GroupInviteCardMsgSource[]) $VALUES.clone();
    }

    static {
        GroupInviteCardMsgSource groupInviteCardMsgSource = new GroupInviteCardMsgSource("DEFAULT_SEND", 0, 0);
        DEFAULT_SEND = groupInviteCardMsgSource;
        GroupInviteCardMsgSource groupInviteCardMsgSource2 = new GroupInviteCardMsgSource("FORWARD", 1, 1);
        FORWARD = groupInviteCardMsgSource2;
        GroupInviteCardMsgSource[] groupInviteCardMsgSourceArr = {groupInviteCardMsgSource, groupInviteCardMsgSource2};
        $VALUES = groupInviteCardMsgSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(groupInviteCardMsgSourceArr);
    }

    public static GroupInviteCardMsgSource valueOf(String str) {
        return (GroupInviteCardMsgSource) Enum.valueOf(GroupInviteCardMsgSource.class, str);
    }

    public GroupInviteCardMsgSource(String str, int i, int i2) {
        this.value = i2;
    }
}
