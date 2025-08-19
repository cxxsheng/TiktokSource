package com.bytedance.android.live.room.incentiveinfo.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class UpdateAreaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateAreaType[] $VALUES;
    public static final UpdateAreaType FIRST_LINE;
    public static final UpdateAreaType SECOND_LINE;
    public final int value;

    public static EnumEntries<UpdateAreaType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static UpdateAreaType[] values() {
        return (UpdateAreaType[]) $VALUES.clone();
    }

    static {
        UpdateAreaType updateAreaType = new UpdateAreaType("FIRST_LINE", 0, 0);
        FIRST_LINE = updateAreaType;
        UpdateAreaType updateAreaType2 = new UpdateAreaType("SECOND_LINE", 1, 1);
        SECOND_LINE = updateAreaType2;
        UpdateAreaType[] updateAreaTypeArr = {updateAreaType, updateAreaType2};
        $VALUES = updateAreaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateAreaTypeArr);
    }

    public static UpdateAreaType valueOf(String str) {
        return (UpdateAreaType) Enum.valueOf(UpdateAreaType.class, str);
    }

    public UpdateAreaType(String str, int i, int i2) {
        this.value = i2;
    }
}
