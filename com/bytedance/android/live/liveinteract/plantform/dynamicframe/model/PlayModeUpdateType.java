package com.bytedance.android.live.liveinteract.plantform.dynamicframe.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class PlayModeUpdateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayModeUpdateType[] $VALUES;
    public static final PlayModeUpdateType ADD_PLAYMODE;
    public static final PlayModeUpdateType NONE;
    public static final PlayModeUpdateType REMOVE_PLAYMODE;

    public static EnumEntries<PlayModeUpdateType> getEntries() {
        return $ENTRIES;
    }

    public static PlayModeUpdateType[] values() {
        return (PlayModeUpdateType[]) $VALUES.clone();
    }

    static {
        PlayModeUpdateType playModeUpdateType = new PlayModeUpdateType("NONE", 0);
        NONE = playModeUpdateType;
        PlayModeUpdateType playModeUpdateType2 = new PlayModeUpdateType("ADD_PLAYMODE", 1);
        ADD_PLAYMODE = playModeUpdateType2;
        PlayModeUpdateType playModeUpdateType3 = new PlayModeUpdateType("REMOVE_PLAYMODE", 2);
        REMOVE_PLAYMODE = playModeUpdateType3;
        PlayModeUpdateType[] playModeUpdateTypeArr = {playModeUpdateType, playModeUpdateType2, playModeUpdateType3};
        $VALUES = playModeUpdateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playModeUpdateTypeArr);
    }

    public static PlayModeUpdateType valueOf(String str) {
        return (PlayModeUpdateType) Enum.valueOf(PlayModeUpdateType.class, str);
    }

    public PlayModeUpdateType(String str, int i) {
    }
}
