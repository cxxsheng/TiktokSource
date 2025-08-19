package com.bytedance.android.live.broadcastgame.api.xplay;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class XplayScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XplayScene[] $VALUES;
    public static final XplayScene RevenueLink;
    public static final XplayScene TalkRoom;
    public static final XplayScene Video;
    public final int sceneId;

    public static EnumEntries<XplayScene> getEntries() {
        return $ENTRIES;
    }

    public final int getSceneId() {
        return this.sceneId;
    }

    public static XplayScene[] values() {
        return (XplayScene[]) $VALUES.clone();
    }

    static {
        XplayScene xplayScene = new XplayScene("Video", 0, 1);
        Video = xplayScene;
        XplayScene xplayScene2 = new XplayScene("TalkRoom", 1, 2);
        TalkRoom = xplayScene2;
        XplayScene xplayScene3 = new XplayScene("RevenueLink", 2, 3);
        RevenueLink = xplayScene3;
        XplayScene[] xplaySceneArr = {xplayScene, xplayScene2, xplayScene3};
        $VALUES = xplaySceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xplaySceneArr);
    }

    public static XplayScene valueOf(String str) {
        return (XplayScene) Enum.valueOf(XplayScene.class, str);
    }

    public XplayScene(String str, int i, int i2) {
        this.sceneId = i2;
    }
}
