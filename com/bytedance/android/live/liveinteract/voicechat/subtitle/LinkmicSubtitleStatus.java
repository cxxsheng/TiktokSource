package com.bytedance.android.live.liveinteract.voicechat.subtitle;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class LinkmicSubtitleStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LinkmicSubtitleStatus[] $VALUES;
    public static final LinkmicSubtitleStatus CHECK_IN;
    public static final LinkmicSubtitleStatus CLOSE;
    public static final LinkmicSubtitleStatus OPEN;
    public static final LinkmicSubtitleStatus UNKNOWN;
    public final int value;

    public static EnumEntries<LinkmicSubtitleStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LinkmicSubtitleStatus[] values() {
        return (LinkmicSubtitleStatus[]) $VALUES.clone();
    }

    static {
        LinkmicSubtitleStatus linkmicSubtitleStatus = new LinkmicSubtitleStatus("UNKNOWN", 0, 0);
        UNKNOWN = linkmicSubtitleStatus;
        LinkmicSubtitleStatus linkmicSubtitleStatus2 = new LinkmicSubtitleStatus("CHECK_IN", 1, 1);
        CHECK_IN = linkmicSubtitleStatus2;
        LinkmicSubtitleStatus linkmicSubtitleStatus3 = new LinkmicSubtitleStatus("OPEN", 2, 2);
        OPEN = linkmicSubtitleStatus3;
        LinkmicSubtitleStatus linkmicSubtitleStatus4 = new LinkmicSubtitleStatus("CLOSE", 3, 3);
        CLOSE = linkmicSubtitleStatus4;
        LinkmicSubtitleStatus[] linkmicSubtitleStatusArr = {linkmicSubtitleStatus, linkmicSubtitleStatus2, linkmicSubtitleStatus3, linkmicSubtitleStatus4};
        $VALUES = linkmicSubtitleStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(linkmicSubtitleStatusArr);
    }

    public static LinkmicSubtitleStatus valueOf(String str) {
        return (LinkmicSubtitleStatus) Enum.valueOf(LinkmicSubtitleStatus.class, str);
    }

    public LinkmicSubtitleStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
