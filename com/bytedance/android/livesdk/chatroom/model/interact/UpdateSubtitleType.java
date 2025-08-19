package com.bytedance.android.livesdk.chatroom.model.interact;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class UpdateSubtitleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateSubtitleType[] $VALUES;
    public static final UpdateSubtitleType COORDINATE;
    public static final UpdateSubtitleType STYLE;
    public static final UpdateSubtitleType TYPE;
    public static final UpdateSubtitleType UNKNOWN;

    public static EnumEntries<UpdateSubtitleType> getEntries() {
        return $ENTRIES;
    }

    public static UpdateSubtitleType[] values() {
        return (UpdateSubtitleType[]) $VALUES.clone();
    }

    static {
        UpdateSubtitleType updateSubtitleType = new UpdateSubtitleType("UNKNOWN", 0);
        UNKNOWN = updateSubtitleType;
        UpdateSubtitleType updateSubtitleType2 = new UpdateSubtitleType("STYLE", 1);
        STYLE = updateSubtitleType2;
        UpdateSubtitleType updateSubtitleType3 = new UpdateSubtitleType("COORDINATE", 2);
        COORDINATE = updateSubtitleType3;
        UpdateSubtitleType updateSubtitleType4 = new UpdateSubtitleType("TYPE", 3);
        TYPE = updateSubtitleType4;
        UpdateSubtitleType[] updateSubtitleTypeArr = {updateSubtitleType, updateSubtitleType2, updateSubtitleType3, updateSubtitleType4};
        $VALUES = updateSubtitleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateSubtitleTypeArr);
    }

    public static UpdateSubtitleType valueOf(String str) {
        return (UpdateSubtitleType) Enum.valueOf(UpdateSubtitleType.class, str);
    }

    public UpdateSubtitleType(String str, int i) {
    }
}
