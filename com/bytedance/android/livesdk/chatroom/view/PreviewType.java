package com.bytedance.android.livesdk.chatroom.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PreviewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewType[] $VALUES;
    public static final PreviewType LOCAL_IMAGE;
    public static final PreviewType SERVER_IMAGE;
    public static final PreviewType UNKNOWN;
    public static final PreviewType VIDEO;

    public static EnumEntries<PreviewType> getEntries() {
        return $ENTRIES;
    }

    public static PreviewType[] values() {
        return (PreviewType[]) $VALUES.clone();
    }

    static {
        PreviewType previewType = new PreviewType("UNKNOWN", 0);
        UNKNOWN = previewType;
        PreviewType previewType2 = new PreviewType("SERVER_IMAGE", 1);
        SERVER_IMAGE = previewType2;
        PreviewType previewType3 = new PreviewType("VIDEO", 2);
        VIDEO = previewType3;
        PreviewType previewType4 = new PreviewType("LOCAL_IMAGE", 3);
        LOCAL_IMAGE = previewType4;
        PreviewType[] previewTypeArr = {previewType, previewType2, previewType3, previewType4};
        $VALUES = previewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewTypeArr);
    }

    public static PreviewType valueOf(String str) {
        return (PreviewType) Enum.valueOf(PreviewType.class, str);
    }

    public PreviewType(String str, int i) {
    }
}
