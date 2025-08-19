package com.bytedance.android.live.recharge.platform.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class NoPasswordGuideSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NoPasswordGuideSource[] $VALUES;
    public static final NoPasswordGuideSource DOUYIN_OR_ZFB;
    public static final NoPasswordGuideSource FANS_CLUB_JOIN;
    public static final NoPasswordGuideSource FANS_CLUB_SEND_LIGHT_BOARD;
    public static final NoPasswordGuideSource PK_ONE_STEP;
    public final String value;

    public static EnumEntries<NoPasswordGuideSource> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static NoPasswordGuideSource[] values() {
        return (NoPasswordGuideSource[]) $VALUES.clone();
    }

    static {
        NoPasswordGuideSource noPasswordGuideSource = new NoPasswordGuideSource("PK_ONE_STEP", 0, "pk_free_v2");
        PK_ONE_STEP = noPasswordGuideSource;
        NoPasswordGuideSource noPasswordGuideSource2 = new NoPasswordGuideSource("DOUYIN_OR_ZFB", 1, "52");
        DOUYIN_OR_ZFB = noPasswordGuideSource2;
        NoPasswordGuideSource noPasswordGuideSource3 = new NoPasswordGuideSource("FANS_CLUB_JOIN", 2, "fanclub_free");
        FANS_CLUB_JOIN = noPasswordGuideSource3;
        NoPasswordGuideSource noPasswordGuideSource4 = new NoPasswordGuideSource("FANS_CLUB_SEND_LIGHT_BOARD", 3, "fansclub_panel_light_board_free");
        FANS_CLUB_SEND_LIGHT_BOARD = noPasswordGuideSource4;
        NoPasswordGuideSource[] noPasswordGuideSourceArr = {noPasswordGuideSource, noPasswordGuideSource2, noPasswordGuideSource3, noPasswordGuideSource4};
        $VALUES = noPasswordGuideSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(noPasswordGuideSourceArr);
    }

    public static NoPasswordGuideSource valueOf(String str) {
        return (NoPasswordGuideSource) Enum.valueOf(NoPasswordGuideSource.class, str);
    }

    public NoPasswordGuideSource(String str, int i, String str2) {
        this.value = str2;
    }
}
