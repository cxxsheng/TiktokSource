package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class MusicOperateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicOperateType[] $VALUES;
    public static final MusicOperateType ADJUST;
    public static final MusicOperateType CHALLENGE;
    public static final MusicOperateType PAUSE_RESTART;
    public static final MusicOperateType SILENCE;
    public static final MusicOperateType UNKNOWN;
    public final int value;

    public static EnumEntries<MusicOperateType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MusicOperateType[] values() {
        return (MusicOperateType[]) $VALUES.clone();
    }

    static {
        MusicOperateType musicOperateType = new MusicOperateType("UNKNOWN", 0, 0);
        UNKNOWN = musicOperateType;
        MusicOperateType musicOperateType2 = new MusicOperateType("ADJUST", 1, 1);
        ADJUST = musicOperateType2;
        MusicOperateType musicOperateType3 = new MusicOperateType("PAUSE_RESTART", 2, 2);
        PAUSE_RESTART = musicOperateType3;
        MusicOperateType musicOperateType4 = new MusicOperateType("CHALLENGE", 3, 3);
        CHALLENGE = musicOperateType4;
        MusicOperateType musicOperateType5 = new MusicOperateType("SILENCE", 4, 4);
        SILENCE = musicOperateType5;
        MusicOperateType[] musicOperateTypeArr = {musicOperateType, musicOperateType2, musicOperateType3, musicOperateType4, musicOperateType5};
        $VALUES = musicOperateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicOperateTypeArr);
    }

    public static MusicOperateType valueOf(String str) {
        return (MusicOperateType) Enum.valueOf(MusicOperateType.class, str);
    }

    public MusicOperateType(String str, int i, int i2) {
        this.value = i2;
    }
}
