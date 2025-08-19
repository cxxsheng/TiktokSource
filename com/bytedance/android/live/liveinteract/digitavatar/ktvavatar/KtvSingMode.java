package com.bytedance.android.live.liveinteract.digitavatar.ktvavatar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class KtvSingMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KtvSingMode[] $VALUES;
    public static final KtvSingMode AUDIO;
    public static final KtvSingMode DIGIT_AVATAR;
    public static final KtvSingMode VIDEO;
    public final int type;

    public static EnumEntries<KtvSingMode> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static KtvSingMode[] values() {
        return (KtvSingMode[]) $VALUES.clone();
    }

    static {
        KtvSingMode ktvSingMode = new KtvSingMode("AUDIO", 0, 2);
        AUDIO = ktvSingMode;
        KtvSingMode ktvSingMode2 = new KtvSingMode("VIDEO", 1, 1);
        VIDEO = ktvSingMode2;
        KtvSingMode ktvSingMode3 = new KtvSingMode("DIGIT_AVATAR", 2, 3);
        DIGIT_AVATAR = ktvSingMode3;
        KtvSingMode[] ktvSingModeArr = {ktvSingMode, ktvSingMode2, ktvSingMode3};
        $VALUES = ktvSingModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ktvSingModeArr);
    }

    public static KtvSingMode valueOf(String str) {
        return (KtvSingMode) Enum.valueOf(KtvSingMode.class, str);
    }

    public KtvSingMode(String str, int i, int i2) {
        this.type = i2;
    }
}
