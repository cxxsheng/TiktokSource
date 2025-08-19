package com.bytedance.android.live.revenue.model.extension;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class GroupLiveModeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GroupLiveModeEnum[] $VALUES;
    public static final GroupLiveModeEnum GroupLiveModeFactionCompetition;
    public static final GroupLiveModeEnum GroupLiveModeNormal;
    public final int value;

    public static EnumEntries<GroupLiveModeEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GroupLiveModeEnum[] values() {
        return (GroupLiveModeEnum[]) $VALUES.clone();
    }

    static {
        GroupLiveModeEnum groupLiveModeEnum = new GroupLiveModeEnum("GroupLiveModeNormal", 0, 0);
        GroupLiveModeNormal = groupLiveModeEnum;
        GroupLiveModeEnum groupLiveModeEnum2 = new GroupLiveModeEnum("GroupLiveModeFactionCompetition", 1, 1);
        GroupLiveModeFactionCompetition = groupLiveModeEnum2;
        GroupLiveModeEnum[] groupLiveModeEnumArr = {groupLiveModeEnum, groupLiveModeEnum2};
        $VALUES = groupLiveModeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(groupLiveModeEnumArr);
    }

    public static GroupLiveModeEnum valueOf(String str) {
        return (GroupLiveModeEnum) Enum.valueOf(GroupLiveModeEnum.class, str);
    }

    public GroupLiveModeEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
