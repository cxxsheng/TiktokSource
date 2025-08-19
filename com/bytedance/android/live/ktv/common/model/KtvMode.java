package com.bytedance.android.live.ktv.common.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class KtvMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KtvMode[] $VALUES;
    public static final KtvMode LIVE_KTV;
    public static final KtvMode SOLO_KTV;
    public final String Mode;

    public static EnumEntries<KtvMode> getEntries() {
        return $ENTRIES;
    }

    public final String getMode() {
        return this.Mode;
    }

    public static KtvMode[] values() {
        return (KtvMode[]) $VALUES.clone();
    }

    static {
        KtvMode ktvMode = new KtvMode("SOLO_KTV", 0, "SoloKtv");
        SOLO_KTV = ktvMode;
        KtvMode ktvMode2 = new KtvMode("LIVE_KTV", 1, "LiveKtv");
        LIVE_KTV = ktvMode2;
        KtvMode[] ktvModeArr = {ktvMode, ktvMode2};
        $VALUES = ktvModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ktvModeArr);
    }

    public static KtvMode valueOf(String str) {
        return (KtvMode) Enum.valueOf(KtvMode.class, str);
    }

    public KtvMode(String str, int i, String str2) {
        this.Mode = str2;
    }
}
