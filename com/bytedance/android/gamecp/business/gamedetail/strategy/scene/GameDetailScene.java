package com.bytedance.android.gamecp.business.gamedetail.strategy.scene;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class GameDetailScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameDetailScene[] $VALUES;
    public static final GameDetailScene LIVE;
    public static final GameDetailScene OFFICIAL;
    public static final GameDetailScene SAAS_NOVEL;
    public static final GameDetailScene VIDEO;

    public static EnumEntries<GameDetailScene> getEntries() {
        return $ENTRIES;
    }

    public static GameDetailScene[] values() {
        return (GameDetailScene[]) $VALUES.clone();
    }

    static {
        GameDetailScene gameDetailScene = new GameDetailScene("LIVE", 0);
        LIVE = gameDetailScene;
        GameDetailScene gameDetailScene2 = new GameDetailScene("VIDEO", 1);
        VIDEO = gameDetailScene2;
        GameDetailScene gameDetailScene3 = new GameDetailScene("OFFICIAL", 2);
        OFFICIAL = gameDetailScene3;
        GameDetailScene gameDetailScene4 = new GameDetailScene("SAAS_NOVEL", 3);
        SAAS_NOVEL = gameDetailScene4;
        GameDetailScene[] gameDetailSceneArr = {gameDetailScene, gameDetailScene2, gameDetailScene3, gameDetailScene4};
        $VALUES = gameDetailSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameDetailSceneArr);
    }

    public static GameDetailScene valueOf(String str) {
        return (GameDetailScene) Enum.valueOf(GameDetailScene.class, str);
    }

    public GameDetailScene(String str, int i) {
    }
}
