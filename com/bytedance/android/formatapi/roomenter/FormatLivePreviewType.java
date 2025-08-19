package com.bytedance.android.formatapi.roomenter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FormatLivePreviewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FormatLivePreviewType[] $VALUES;
    public static final FormatLivePreviewType INTERACT_LIVE;
    public static final FormatLivePreviewType MANUFACTURE_EDIT;
    public static final FormatLivePreviewType MANUFACTURE_PREVIEW;
    public final int type;

    public static EnumEntries<FormatLivePreviewType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static FormatLivePreviewType[] values() {
        return (FormatLivePreviewType[]) $VALUES.clone();
    }

    static {
        FormatLivePreviewType formatLivePreviewType = new FormatLivePreviewType("INTERACT_LIVE", 0, 0);
        INTERACT_LIVE = formatLivePreviewType;
        FormatLivePreviewType formatLivePreviewType2 = new FormatLivePreviewType("MANUFACTURE_EDIT", 1, 1);
        MANUFACTURE_EDIT = formatLivePreviewType2;
        FormatLivePreviewType formatLivePreviewType3 = new FormatLivePreviewType("MANUFACTURE_PREVIEW", 2, 2);
        MANUFACTURE_PREVIEW = formatLivePreviewType3;
        FormatLivePreviewType[] formatLivePreviewTypeArr = {formatLivePreviewType, formatLivePreviewType2, formatLivePreviewType3};
        $VALUES = formatLivePreviewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(formatLivePreviewTypeArr);
    }

    public static FormatLivePreviewType valueOf(String str) {
        return (FormatLivePreviewType) Enum.valueOf(FormatLivePreviewType.class, str);
    }

    public FormatLivePreviewType(String str, int i, int i2) {
        this.type = i2;
    }
}
