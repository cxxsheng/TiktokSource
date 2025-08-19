package com.bytedance.android.livesdk.chatroom.vs_base.player;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ReplayPlayerScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReplayPlayerScene[] $VALUES;
    public static final ReplayPlayerScene NORMAL;
    public static final ReplayPlayerScene PRE_PLAY;
    public final String desc;

    public static EnumEntries<ReplayPlayerScene> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static ReplayPlayerScene[] values() {
        return (ReplayPlayerScene[]) $VALUES.clone();
    }

    static {
        ReplayPlayerScene replayPlayerScene = new ReplayPlayerScene("NORMAL", 0, LiveAudienceAvatarConfig.DEFAULT);
        NORMAL = replayPlayerScene;
        ReplayPlayerScene replayPlayerScene2 = new ReplayPlayerScene("PRE_PLAY", 1, "pre_play");
        PRE_PLAY = replayPlayerScene2;
        ReplayPlayerScene[] replayPlayerSceneArr = {replayPlayerScene, replayPlayerScene2};
        $VALUES = replayPlayerSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(replayPlayerSceneArr);
    }

    public static ReplayPlayerScene valueOf(String str) {
        return (ReplayPlayerScene) Enum.valueOf(ReplayPlayerScene.class, str);
    }

    public ReplayPlayerScene(String str, int i, String str2) {
        this.desc = str2;
    }
}
