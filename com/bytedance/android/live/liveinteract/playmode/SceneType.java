package com.bytedance.android.live.liveinteract.playmode;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class SceneType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SceneType[] $VALUES;
    public static final SceneType SCENE_AUDIO_TALKROOM;
    public static final SceneType SCENE_INTERACT_AUDIENCE;
    public static final SceneType SCENE_KTV;
    public static final SceneType SCENE_VIDEO_TALKROOM;

    public static EnumEntries<SceneType> getEntries() {
        return $ENTRIES;
    }

    public static SceneType[] values() {
        return (SceneType[]) $VALUES.clone();
    }

    static {
        SceneType sceneType = new SceneType("SCENE_VIDEO_TALKROOM", 0);
        SCENE_VIDEO_TALKROOM = sceneType;
        SceneType sceneType2 = new SceneType("SCENE_AUDIO_TALKROOM", 1);
        SCENE_AUDIO_TALKROOM = sceneType2;
        SceneType sceneType3 = new SceneType("SCENE_INTERACT_AUDIENCE", 2);
        SCENE_INTERACT_AUDIENCE = sceneType3;
        SceneType sceneType4 = new SceneType("SCENE_KTV", 3);
        SCENE_KTV = sceneType4;
        SceneType[] sceneTypeArr = {sceneType, sceneType2, sceneType3, sceneType4};
        $VALUES = sceneTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneTypeArr);
    }

    public static SceneType valueOf(String str) {
        return (SceneType) Enum.valueOf(SceneType.class, str);
    }

    public SceneType(String str, int i) {
    }
}
