package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.barrage;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ReplayMessagePopupScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReplayMessagePopupScene[] $VALUES;
    public static final ReplayMessagePopupScene LANDSCAPE_DANMAKU;
    public static final ReplayMessagePopupScene PORTRAIT_DANMAKU;

    public static EnumEntries<ReplayMessagePopupScene> getEntries() {
        return $ENTRIES;
    }

    public static ReplayMessagePopupScene[] values() {
        return (ReplayMessagePopupScene[]) $VALUES.clone();
    }

    static {
        ReplayMessagePopupScene replayMessagePopupScene = new ReplayMessagePopupScene("PORTRAIT_DANMAKU", 0);
        PORTRAIT_DANMAKU = replayMessagePopupScene;
        ReplayMessagePopupScene replayMessagePopupScene2 = new ReplayMessagePopupScene("LANDSCAPE_DANMAKU", 1);
        LANDSCAPE_DANMAKU = replayMessagePopupScene2;
        ReplayMessagePopupScene[] replayMessagePopupSceneArr = {replayMessagePopupScene, replayMessagePopupScene2};
        $VALUES = replayMessagePopupSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(replayMessagePopupSceneArr);
    }

    public static ReplayMessagePopupScene valueOf(String str) {
        return (ReplayMessagePopupScene) Enum.valueOf(ReplayMessagePopupScene.class, str);
    }

    public ReplayMessagePopupScene(String str, int i) {
    }
}
