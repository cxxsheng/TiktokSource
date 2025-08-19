package com.bytedance.android.dynamic;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class VIDEO_TYPE {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VIDEO_TYPE[] $VALUES;
    public static final VIDEO_TYPE ECOM_EXPLAIN_REPLAY;
    public static final VIDEO_TYPE MOMENT;
    public static final VIDEO_TYPE RECORD;
    public static final VIDEO_TYPE RECREATION_MOMENT;
    public static final VIDEO_TYPE REPLAY;
    public static final VIDEO_TYPE VS_VIDEO;
    public final long value;

    public static EnumEntries<VIDEO_TYPE> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static VIDEO_TYPE[] values() {
        return (VIDEO_TYPE[]) $VALUES.clone();
    }

    static {
        VIDEO_TYPE video_type = new VIDEO_TYPE("MOMENT", 0, 1L);
        MOMENT = video_type;
        VIDEO_TYPE video_type2 = new VIDEO_TYPE("RECORD", 1, 2L);
        RECORD = video_type2;
        VIDEO_TYPE video_type3 = new VIDEO_TYPE("REPLAY", 2, 3L);
        REPLAY = video_type3;
        VIDEO_TYPE video_type4 = new VIDEO_TYPE("RECREATION_MOMENT", 3, 4L);
        RECREATION_MOMENT = video_type4;
        VIDEO_TYPE video_type5 = new VIDEO_TYPE("VS_VIDEO", 4, 5L);
        VS_VIDEO = video_type5;
        VIDEO_TYPE video_type6 = new VIDEO_TYPE("ECOM_EXPLAIN_REPLAY", 5, 6L);
        ECOM_EXPLAIN_REPLAY = video_type6;
        VIDEO_TYPE[] video_typeArr = {video_type, video_type2, video_type3, video_type4, video_type5, video_type6};
        $VALUES = video_typeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(video_typeArr);
    }

    public static VIDEO_TYPE valueOf(String str) {
        return (VIDEO_TYPE) Enum.valueOf(VIDEO_TYPE.class, str);
    }

    public VIDEO_TYPE(String str, int i, long j) {
        this.value = j;
    }
}
