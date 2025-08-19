package com.bytedance.android.livesdk.ktvapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class KtvRoomUserLabel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KtvRoomUserLabel[] $VALUES;
    public static final KtvRoomUserLabel NEXT;
    public static final KtvRoomUserLabel ORDERED;
    public static final KtvRoomUserLabel SINGER;
    public static final KtvRoomUserLabel UNKNOWN;

    public static EnumEntries<KtvRoomUserLabel> getEntries() {
        return $ENTRIES;
    }

    public static KtvRoomUserLabel[] values() {
        return (KtvRoomUserLabel[]) $VALUES.clone();
    }

    static {
        KtvRoomUserLabel ktvRoomUserLabel = new KtvRoomUserLabel("UNKNOWN", 0);
        UNKNOWN = ktvRoomUserLabel;
        KtvRoomUserLabel ktvRoomUserLabel2 = new KtvRoomUserLabel("SINGER", 1);
        SINGER = ktvRoomUserLabel2;
        KtvRoomUserLabel ktvRoomUserLabel3 = new KtvRoomUserLabel("NEXT", 2);
        NEXT = ktvRoomUserLabel3;
        KtvRoomUserLabel ktvRoomUserLabel4 = new KtvRoomUserLabel("ORDERED", 3);
        ORDERED = ktvRoomUserLabel4;
        KtvRoomUserLabel[] ktvRoomUserLabelArr = {ktvRoomUserLabel, ktvRoomUserLabel2, ktvRoomUserLabel3, ktvRoomUserLabel4};
        $VALUES = ktvRoomUserLabelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ktvRoomUserLabelArr);
    }

    public static KtvRoomUserLabel valueOf(String str) {
        return (KtvRoomUserLabel) Enum.valueOf(KtvRoomUserLabel.class, str);
    }

    public KtvRoomUserLabel(String str, int i) {
    }
}
