package com.bytedance.android.gamecp.host_api.cloudgame;

import X.C0PIA;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class CGDownloadMediaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CGDownloadMediaType[] $VALUES;
    public static final C0PIA Companion;
    public static final CGDownloadMediaType IMAGE;
    public static final CGDownloadMediaType VIDEO;
    public final int type;

    public static EnumEntries<CGDownloadMediaType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static CGDownloadMediaType[] values() {
        return (CGDownloadMediaType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0PIA] */
    static {
        CGDownloadMediaType cGDownloadMediaType = new CGDownloadMediaType("VIDEO", 0, 1);
        VIDEO = cGDownloadMediaType;
        CGDownloadMediaType cGDownloadMediaType2 = new CGDownloadMediaType("IMAGE", 1, 2);
        IMAGE = cGDownloadMediaType2;
        CGDownloadMediaType[] cGDownloadMediaTypeArr = {cGDownloadMediaType, cGDownloadMediaType2};
        $VALUES = cGDownloadMediaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cGDownloadMediaTypeArr);
        Companion = new Object() { // from class: X.0PIA
        };
    }

    public static CGDownloadMediaType valueOf(String str) {
        return (CGDownloadMediaType) Enum.valueOf(CGDownloadMediaType.class, str);
    }

    public CGDownloadMediaType(String str, int i, int i2) {
        this.type = i2;
    }
}
