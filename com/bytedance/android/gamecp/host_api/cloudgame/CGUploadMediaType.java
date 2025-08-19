package com.bytedance.android.gamecp.host_api.cloudgame;

import X.C774820UKv;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CGUploadMediaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CGUploadMediaType[] $VALUES;
    public static final C774820UKv Companion;
    public static final CGUploadMediaType IMAGE;
    public static final CGUploadMediaType VIDEO;
    public final int type;

    public static EnumEntries<CGUploadMediaType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static CGUploadMediaType[] values() {
        return (CGUploadMediaType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0UKv] */
    static {
        CGUploadMediaType cGUploadMediaType = new CGUploadMediaType("IMAGE", 0, 0);
        IMAGE = cGUploadMediaType;
        CGUploadMediaType cGUploadMediaType2 = new CGUploadMediaType("VIDEO", 1, 1);
        VIDEO = cGUploadMediaType2;
        CGUploadMediaType[] cGUploadMediaTypeArr = {cGUploadMediaType, cGUploadMediaType2};
        $VALUES = cGUploadMediaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cGUploadMediaTypeArr);
        Companion = new Object() { // from class: X.0UKv
        };
    }

    public static CGUploadMediaType valueOf(String str) {
        return (CGUploadMediaType) Enum.valueOf(CGUploadMediaType.class, str);
    }

    public CGUploadMediaType(String str, int i, int i2) {
        this.type = i2;
    }
}
