package com.bytedance.android.live.liveinteract.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class RtcAudioScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RtcAudioScene[] $VALUES;
    public static final RtcAudioScene CHAT_ROOM;
    public static final RtcAudioScene KTV;
    public static final RtcAudioScene NORMAL;
    public static final RtcAudioScene PK;
    public static final RtcAudioScene REAL_TIME_CHORUS;
    public final String value;

    public static EnumEntries<RtcAudioScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RtcAudioScene[] values() {
        return (RtcAudioScene[]) $VALUES.clone();
    }

    static {
        RtcAudioScene rtcAudioScene = new RtcAudioScene("NORMAL", 0, "IES_normal");
        NORMAL = rtcAudioScene;
        RtcAudioScene rtcAudioScene2 = new RtcAudioScene("CHAT_ROOM", 1, "IES_chatroom");
        CHAT_ROOM = rtcAudioScene2;
        RtcAudioScene rtcAudioScene3 = new RtcAudioScene("KTV", 2, "IES_KTV");
        KTV = rtcAudioScene3;
        RtcAudioScene rtcAudioScene4 = new RtcAudioScene("PK", 3, "IES_PK");
        PK = rtcAudioScene4;
        RtcAudioScene rtcAudioScene5 = new RtcAudioScene("REAL_TIME_CHORUS", 4, "IES_REALTIME_CHORUS");
        REAL_TIME_CHORUS = rtcAudioScene5;
        RtcAudioScene[] rtcAudioSceneArr = {rtcAudioScene, rtcAudioScene2, rtcAudioScene3, rtcAudioScene4, rtcAudioScene5};
        $VALUES = rtcAudioSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rtcAudioSceneArr);
    }

    public static RtcAudioScene valueOf(String str) {
        return (RtcAudioScene) Enum.valueOf(RtcAudioScene.class, str);
    }

    public RtcAudioScene(String str, int i, String str2) {
        this.value = str2;
    }
}
