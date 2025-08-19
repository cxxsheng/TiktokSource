package com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class MicSeatScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MicSeatScene[] $VALUES;
    public static final MicSeatScene AUDIO_LINK;
    public static final MicSeatScene AUDIO_LINK_ANCHOR;
    public static final MicSeatScene AUDIO_LINK_C_POSITION;
    public static final MicSeatScene AUDIO_LINK_C_POSITION_V2;
    public static final MicSeatScene AUDIO_LINK_DYNAMIC_ISLAND;
    public static final MicSeatScene AUDIO_LINK_HAMLET_AVATAR;
    public static final MicSeatScene AUDIO_LINK_HAMLET_AVATAR_C_POSITION;
    public static final MicSeatScene AUDIO_LINK_HEAD_RADIO;
    public static final MicSeatScene AUDIO_LINK_LARGE;
    public static final MicSeatScene AUDIO_LINK_STAGE_ENLARGE;
    public static final MicSeatScene AUDIO_LINK_STAGE_ENLARGE_MAIN;
    public static final MicSeatScene KTV;
    public static final MicSeatScene VIDEO_LINK;
    public static final MicSeatScene VIDEO_LINK_EQUAL;

    public static EnumEntries<MicSeatScene> getEntries() {
        return $ENTRIES;
    }

    public static MicSeatScene[] values() {
        return (MicSeatScene[]) $VALUES.clone();
    }

    static {
        MicSeatScene micSeatScene = new MicSeatScene("AUDIO_LINK", 0);
        AUDIO_LINK = micSeatScene;
        MicSeatScene micSeatScene2 = new MicSeatScene("AUDIO_LINK_ANCHOR", 1);
        AUDIO_LINK_ANCHOR = micSeatScene2;
        MicSeatScene micSeatScene3 = new MicSeatScene("AUDIO_LINK_LARGE", 2);
        AUDIO_LINK_LARGE = micSeatScene3;
        MicSeatScene micSeatScene4 = new MicSeatScene("AUDIO_LINK_C_POSITION", 3);
        AUDIO_LINK_C_POSITION = micSeatScene4;
        MicSeatScene micSeatScene5 = new MicSeatScene("AUDIO_LINK_C_POSITION_V2", 4);
        AUDIO_LINK_C_POSITION_V2 = micSeatScene5;
        MicSeatScene micSeatScene6 = new MicSeatScene("AUDIO_LINK_HEAD_RADIO", 5);
        AUDIO_LINK_HEAD_RADIO = micSeatScene6;
        MicSeatScene micSeatScene7 = new MicSeatScene("AUDIO_LINK_DYNAMIC_ISLAND", 6);
        AUDIO_LINK_DYNAMIC_ISLAND = micSeatScene7;
        MicSeatScene micSeatScene8 = new MicSeatScene("AUDIO_LINK_HAMLET_AVATAR", 7);
        AUDIO_LINK_HAMLET_AVATAR = micSeatScene8;
        MicSeatScene micSeatScene9 = new MicSeatScene("AUDIO_LINK_HAMLET_AVATAR_C_POSITION", 8);
        AUDIO_LINK_HAMLET_AVATAR_C_POSITION = micSeatScene9;
        MicSeatScene micSeatScene10 = new MicSeatScene("AUDIO_LINK_STAGE_ENLARGE", 9);
        AUDIO_LINK_STAGE_ENLARGE = micSeatScene10;
        MicSeatScene micSeatScene11 = new MicSeatScene("AUDIO_LINK_STAGE_ENLARGE_MAIN", 10);
        AUDIO_LINK_STAGE_ENLARGE_MAIN = micSeatScene11;
        MicSeatScene micSeatScene12 = new MicSeatScene("VIDEO_LINK", 11);
        VIDEO_LINK = micSeatScene12;
        MicSeatScene micSeatScene13 = new MicSeatScene("VIDEO_LINK_EQUAL", 12);
        VIDEO_LINK_EQUAL = micSeatScene13;
        MicSeatScene micSeatScene14 = new MicSeatScene("KTV", 13);
        KTV = micSeatScene14;
        MicSeatScene[] micSeatSceneArr = {micSeatScene, micSeatScene2, micSeatScene3, micSeatScene4, micSeatScene5, micSeatScene6, micSeatScene7, micSeatScene8, micSeatScene9, micSeatScene10, micSeatScene11, micSeatScene12, micSeatScene13, micSeatScene14};
        $VALUES = micSeatSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(micSeatSceneArr);
    }

    public static MicSeatScene valueOf(String str) {
        return (MicSeatScene) Enum.valueOf(MicSeatScene.class, str);
    }

    public MicSeatScene(String str, int i) {
    }
}
