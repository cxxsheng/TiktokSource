package com.bytedance.android.livesdk.ktvapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class KtvConflictScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KtvConflictScene[] $VALUES;
    public static final KtvConflictScene SCENE_ANCHOR_GAME;
    public static final KtvConflictScene SCENE_DRAW_AND_GUESS;
    public static final KtvConflictScene SCENE_INTERACTIVE_SONG;
    public static final KtvConflictScene SCENE_KSONG;
    public static final KtvConflictScene SCENE_KTV;
    public static final KtvConflictScene SCENE_KTV_CHORUS;
    public static final KtvConflictScene SCENE_NONE;
    public static final KtvConflictScene SCENE_PAUSE_LIVE;
    public static final KtvConflictScene SCENE_SOUND_EFFECT;
    public static final KtvConflictScene SCENE_WGAME;

    public static EnumEntries<KtvConflictScene> getEntries() {
        return $ENTRIES;
    }

    public static KtvConflictScene[] values() {
        return (KtvConflictScene[]) $VALUES.clone();
    }

    static {
        KtvConflictScene ktvConflictScene = new KtvConflictScene("SCENE_NONE", 0);
        SCENE_NONE = ktvConflictScene;
        KtvConflictScene ktvConflictScene2 = new KtvConflictScene("SCENE_ANCHOR_GAME", 1);
        SCENE_ANCHOR_GAME = ktvConflictScene2;
        KtvConflictScene ktvConflictScene3 = new KtvConflictScene("SCENE_DRAW_AND_GUESS", 2);
        SCENE_DRAW_AND_GUESS = ktvConflictScene3;
        KtvConflictScene ktvConflictScene4 = new KtvConflictScene("SCENE_SOUND_EFFECT", 3);
        SCENE_SOUND_EFFECT = ktvConflictScene4;
        KtvConflictScene ktvConflictScene5 = new KtvConflictScene("SCENE_KTV", 4);
        SCENE_KTV = ktvConflictScene5;
        KtvConflictScene ktvConflictScene6 = new KtvConflictScene("SCENE_KSONG", 5);
        SCENE_KSONG = ktvConflictScene6;
        KtvConflictScene ktvConflictScene7 = new KtvConflictScene("SCENE_KTV_CHORUS", 6);
        SCENE_KTV_CHORUS = ktvConflictScene7;
        KtvConflictScene ktvConflictScene8 = new KtvConflictScene("SCENE_INTERACTIVE_SONG", 7);
        SCENE_INTERACTIVE_SONG = ktvConflictScene8;
        KtvConflictScene ktvConflictScene9 = new KtvConflictScene("SCENE_PAUSE_LIVE", 8);
        SCENE_PAUSE_LIVE = ktvConflictScene9;
        KtvConflictScene ktvConflictScene10 = new KtvConflictScene("SCENE_WGAME", 9);
        SCENE_WGAME = ktvConflictScene10;
        KtvConflictScene[] ktvConflictSceneArr = {ktvConflictScene, ktvConflictScene2, ktvConflictScene3, ktvConflictScene4, ktvConflictScene5, ktvConflictScene6, ktvConflictScene7, ktvConflictScene8, ktvConflictScene9, ktvConflictScene10};
        $VALUES = ktvConflictSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ktvConflictSceneArr);
    }

    public static KtvConflictScene valueOf(String str) {
        return (KtvConflictScene) Enum.valueOf(KtvConflictScene.class, str);
    }

    public KtvConflictScene(String str, int i) {
    }
}
