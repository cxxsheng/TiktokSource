package com.bytedance.android.gamecp.business.gamedetail.base.model;

import X.C19692411uR;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class GroupJoinStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GroupJoinStatus[] $VALUES;
    public static final GroupJoinStatus ALREADY_IN;
    public static final GroupJoinStatus APLLYING;
    public static final GroupJoinStatus APPLY_TO_JOIN;
    public static final C19692411uR Companion;
    public static final GroupJoinStatus GROUP_IS_FULL;
    public static final GroupJoinStatus JOIN_NOW;
    public static final GroupJoinStatus NOT_APPLY;
    public static final GroupJoinStatus VIEW_CONDITIONS;
    public final String des;
    public final int status;

    public static EnumEntries<GroupJoinStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getDes() {
        return this.des;
    }

    public final int getStatus() {
        return this.status;
    }

    public static GroupJoinStatus[] values() {
        return (GroupJoinStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.11uR] */
    static {
        GroupJoinStatus groupJoinStatus = new GroupJoinStatus("NOT_APPLY", 0, 0, "申请加入");
        NOT_APPLY = groupJoinStatus;
        GroupJoinStatus groupJoinStatus2 = new GroupJoinStatus("APLLYING", 1, 1, "已申请");
        APLLYING = groupJoinStatus2;
        GroupJoinStatus groupJoinStatus3 = new GroupJoinStatus("ALREADY_IN", 2, 2, "已加入");
        ALREADY_IN = groupJoinStatus3;
        GroupJoinStatus groupJoinStatus4 = new GroupJoinStatus("GROUP_IS_FULL", 3, 3, "群已满");
        GROUP_IS_FULL = groupJoinStatus4;
        GroupJoinStatus groupJoinStatus5 = new GroupJoinStatus("APPLY_TO_JOIN", 4, 4, "申请加入");
        APPLY_TO_JOIN = groupJoinStatus5;
        GroupJoinStatus groupJoinStatus6 = new GroupJoinStatus("JOIN_NOW", 5, 5, "加入");
        JOIN_NOW = groupJoinStatus6;
        GroupJoinStatus groupJoinStatus7 = new GroupJoinStatus("VIEW_CONDITIONS", 6, 6, "查看条件");
        VIEW_CONDITIONS = groupJoinStatus7;
        GroupJoinStatus[] groupJoinStatusArr = {groupJoinStatus, groupJoinStatus2, groupJoinStatus3, groupJoinStatus4, groupJoinStatus5, groupJoinStatus6, groupJoinStatus7};
        $VALUES = groupJoinStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(groupJoinStatusArr);
        Companion = new Object() { // from class: X.11uR
        };
    }

    public static GroupJoinStatus valueOf(String str) {
        return (GroupJoinStatus) Enum.valueOf(GroupJoinStatus.class, str);
    }

    public GroupJoinStatus(String str, int i, int i2, String str2) {
        this.status = i2;
        this.des = str2;
    }
}
