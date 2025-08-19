package com.bytedance.android.live.profit.miniplay;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class SupportLiveScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SupportLiveScene[] $VALUES;
    public static final SupportLiveScene ALL_SCENE;
    public static final SupportLiveScene AUDIO_CHAT_ROOM;
    public static final SupportLiveScene AUDIO_DOUBLE_PLAYERS_PK;
    public static final SupportLiveScene AUDIO_KTV_ROOM;
    public static final SupportLiveScene AUDIO_LINK_ROOM;
    public static final SupportLiveScene AUDIO_SINGLE_BROADCAST;
    public static final SupportLiveScene MEDIA_BROADCAST;
    public static final SupportLiveScene MEDIA_MULTI_ANCHOR;
    public static final SupportLiveScene OBS_AUDIENCE_LINK;
    public static final SupportLiveScene OBS_AUDIO_CHAT_ROOM;
    public static final SupportLiveScene OBS_BROADCAST;
    public static final SupportLiveScene OBS_DOUBLE_PLAYERS_PK;
    public static final SupportLiveScene OBS_EQUAL_CHAT_ROOM;
    public static final SupportLiveScene OBS_KTV_ROOM;
    public static final SupportLiveScene OBS_LINK_ROOM;
    public static final SupportLiveScene OBS_MEDIA_MULTI_ANCHOR;
    public static final SupportLiveScene OBS_MULTI_ANCHOR_LINK;
    public static final SupportLiveScene OBS_VIDEO_CHAT_ROOM;
    public static final SupportLiveScene SCREEN_RECORD;
    public static final SupportLiveScene SCREEN_RECORD_LINK;
    public static final SupportLiveScene UNKNOWN_SCENE;
    public static final SupportLiveScene VIDEO_AUDIENCE_LINK;
    public static final SupportLiveScene VIDEO_CHAT_ROOM;
    public static final SupportLiveScene VIDEO_DOUBLE_PLAYERS_PK;
    public static final SupportLiveScene VIDEO_EQUAL_CHAT_ROOM;
    public static final SupportLiveScene VIDEO_LINK_ROOM;
    public static final SupportLiveScene VIDEO_MEDIA_MULTI_ANCHOR;
    public static final SupportLiveScene VIDEO_MULTI_ANCHOR_LINK;
    public static final SupportLiveScene VIDEO_SINGLE_BROADCAST;
    public final int value;

    public static EnumEntries<SupportLiveScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SupportLiveScene[] values() {
        return (SupportLiveScene[]) $VALUES.clone();
    }

    static {
        SupportLiveScene supportLiveScene = new SupportLiveScene("ALL_SCENE", 0, -1);
        ALL_SCENE = supportLiveScene;
        SupportLiveScene supportLiveScene2 = new SupportLiveScene("UNKNOWN_SCENE", 1, 0);
        UNKNOWN_SCENE = supportLiveScene2;
        SupportLiveScene supportLiveScene3 = new SupportLiveScene("VIDEO_SINGLE_BROADCAST", 2, 1);
        VIDEO_SINGLE_BROADCAST = supportLiveScene3;
        SupportLiveScene supportLiveScene4 = new SupportLiveScene("VIDEO_DOUBLE_PLAYERS_PK", 3, 2);
        VIDEO_DOUBLE_PLAYERS_PK = supportLiveScene4;
        SupportLiveScene supportLiveScene5 = new SupportLiveScene("VIDEO_MULTI_ANCHOR_LINK", 4, 4);
        VIDEO_MULTI_ANCHOR_LINK = supportLiveScene5;
        SupportLiveScene supportLiveScene6 = new SupportLiveScene("VIDEO_AUDIENCE_LINK", 5, 5);
        VIDEO_AUDIENCE_LINK = supportLiveScene6;
        SupportLiveScene supportLiveScene7 = new SupportLiveScene("VIDEO_CHAT_ROOM", 6, 6);
        VIDEO_CHAT_ROOM = supportLiveScene7;
        SupportLiveScene supportLiveScene8 = new SupportLiveScene("VIDEO_EQUAL_CHAT_ROOM", 7, 7);
        VIDEO_EQUAL_CHAT_ROOM = supportLiveScene8;
        SupportLiveScene supportLiveScene9 = new SupportLiveScene("VIDEO_MEDIA_MULTI_ANCHOR", 8, 8);
        VIDEO_MEDIA_MULTI_ANCHOR = supportLiveScene9;
        SupportLiveScene supportLiveScene10 = new SupportLiveScene("VIDEO_LINK_ROOM", 9, 9);
        VIDEO_LINK_ROOM = supportLiveScene10;
        SupportLiveScene supportLiveScene11 = new SupportLiveScene("AUDIO_SINGLE_BROADCAST", 10, 100);
        AUDIO_SINGLE_BROADCAST = supportLiveScene11;
        SupportLiveScene supportLiveScene12 = new SupportLiveScene("AUDIO_CHAT_ROOM", 11, 101);
        AUDIO_CHAT_ROOM = supportLiveScene12;
        SupportLiveScene supportLiveScene13 = new SupportLiveScene("AUDIO_KTV_ROOM", 12, 102);
        AUDIO_KTV_ROOM = supportLiveScene13;
        SupportLiveScene supportLiveScene14 = new SupportLiveScene("AUDIO_LINK_ROOM", 13, 103);
        AUDIO_LINK_ROOM = supportLiveScene14;
        SupportLiveScene supportLiveScene15 = new SupportLiveScene("AUDIO_DOUBLE_PLAYERS_PK", 14, 104);
        AUDIO_DOUBLE_PLAYERS_PK = supportLiveScene15;
        SupportLiveScene supportLiveScene16 = new SupportLiveScene("SCREEN_RECORD", 15, CameraPositionSearchWaitTime.DEFAULT);
        SCREEN_RECORD = supportLiveScene16;
        SupportLiveScene supportLiveScene17 = new SupportLiveScene("SCREEN_RECORD_LINK", 16, 201);
        SCREEN_RECORD_LINK = supportLiveScene17;
        SupportLiveScene supportLiveScene18 = new SupportLiveScene("OBS_BROADCAST", 17, 300);
        OBS_BROADCAST = supportLiveScene18;
        SupportLiveScene supportLiveScene19 = new SupportLiveScene("OBS_DOUBLE_PLAYERS_PK", 18, 301);
        OBS_DOUBLE_PLAYERS_PK = supportLiveScene19;
        SupportLiveScene supportLiveScene20 = new SupportLiveScene("OBS_MULTI_ANCHOR_LINK", 19, 302);
        OBS_MULTI_ANCHOR_LINK = supportLiveScene20;
        SupportLiveScene supportLiveScene21 = new SupportLiveScene("OBS_AUDIENCE_LINK", 20, 303);
        OBS_AUDIENCE_LINK = supportLiveScene21;
        SupportLiveScene supportLiveScene22 = new SupportLiveScene("OBS_VIDEO_CHAT_ROOM", 21, 304);
        OBS_VIDEO_CHAT_ROOM = supportLiveScene22;
        SupportLiveScene supportLiveScene23 = new SupportLiveScene("OBS_AUDIO_CHAT_ROOM", 22, 305);
        OBS_AUDIO_CHAT_ROOM = supportLiveScene23;
        SupportLiveScene supportLiveScene24 = new SupportLiveScene("OBS_EQUAL_CHAT_ROOM", 23, 306);
        OBS_EQUAL_CHAT_ROOM = supportLiveScene24;
        SupportLiveScene supportLiveScene25 = new SupportLiveScene("OBS_KTV_ROOM", 24, 307);
        OBS_KTV_ROOM = supportLiveScene25;
        SupportLiveScene supportLiveScene26 = new SupportLiveScene("OBS_LINK_ROOM", 25, 308);
        OBS_LINK_ROOM = supportLiveScene26;
        SupportLiveScene supportLiveScene27 = new SupportLiveScene("OBS_MEDIA_MULTI_ANCHOR", 26, 309);
        OBS_MEDIA_MULTI_ANCHOR = supportLiveScene27;
        SupportLiveScene supportLiveScene28 = new SupportLiveScene("MEDIA_BROADCAST", 27, 400);
        MEDIA_BROADCAST = supportLiveScene28;
        SupportLiveScene supportLiveScene29 = new SupportLiveScene("MEDIA_MULTI_ANCHOR", 28, 401);
        MEDIA_MULTI_ANCHOR = supportLiveScene29;
        SupportLiveScene[] supportLiveSceneArr = {supportLiveScene, supportLiveScene2, supportLiveScene3, supportLiveScene4, supportLiveScene5, supportLiveScene6, supportLiveScene7, supportLiveScene8, supportLiveScene9, supportLiveScene10, supportLiveScene11, supportLiveScene12, supportLiveScene13, supportLiveScene14, supportLiveScene15, supportLiveScene16, supportLiveScene17, supportLiveScene18, supportLiveScene19, supportLiveScene20, supportLiveScene21, supportLiveScene22, supportLiveScene23, supportLiveScene24, supportLiveScene25, supportLiveScene26, supportLiveScene27, supportLiveScene28, supportLiveScene29};
        $VALUES = supportLiveSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(supportLiveSceneArr);
    }

    public static SupportLiveScene valueOf(String str) {
        return (SupportLiveScene) Enum.valueOf(SupportLiveScene.class, str);
    }

    public SupportLiveScene(String str, int i, int i2) {
        this.value = i2;
    }
}
