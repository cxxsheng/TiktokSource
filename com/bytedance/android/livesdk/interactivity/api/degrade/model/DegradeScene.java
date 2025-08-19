package com.bytedance.android.livesdk.interactivity.api.degrade.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class DegradeScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DegradeScene[] $VALUES;
    public static final DegradeScene AUDIENCE_EXP_COMMENT_CARNIVAL;
    public static final DegradeScene AUDIENCE_EXP_DISABLE_HIGH_LEVEL_ENTER;
    public static final DegradeScene AUDIENCE_EXP_HIGH_LEVEL_ECOM_ANIM;
    public static final DegradeScene AUDIENCE_EXP_HIGH_LEVEL_ENTER_ANIM;
    public static final DegradeScene AUDIENCE_EXP_HOT_COMMENT_TRAY;
    public static final DegradeScene AUDIENCE_EXP_LIKE_FLOW;
    public static final DegradeScene AUDIENCE_EXP_PORTRAIT_DANMAKU;
    public static final DegradeScene AUDIENCE_EXP_PUBLIC_SCREEN_ANIM;
    public static final DegradeScene ECOM;
    public static final DegradeScene ENTER_ROOM_DURATION;
    public static final DegradeScene GAME;
    public static final DegradeScene LOW_PERFORMANCE_PHONE;
    public static final DegradeScene PERFORMANCE_FRAME;
    public static final DegradeScene STRATEGY_PLATFORM_FLOW_LIKE_DEGRADE;
    public static final DegradeScene STRATEGY_PLATFORM_TAP_LIKE_DEGRADE;

    public static EnumEntries<DegradeScene> getEntries() {
        return $ENTRIES;
    }

    public static DegradeScene[] values() {
        return (DegradeScene[]) $VALUES.clone();
    }

    static {
        DegradeScene degradeScene = new DegradeScene("PERFORMANCE_FRAME", 0);
        PERFORMANCE_FRAME = degradeScene;
        DegradeScene degradeScene2 = new DegradeScene("ECOM", 1);
        ECOM = degradeScene2;
        DegradeScene degradeScene3 = new DegradeScene("GAME", 2);
        GAME = degradeScene3;
        DegradeScene degradeScene4 = new DegradeScene("LOW_PERFORMANCE_PHONE", 3);
        LOW_PERFORMANCE_PHONE = degradeScene4;
        DegradeScene degradeScene5 = new DegradeScene("STRATEGY_PLATFORM_FLOW_LIKE_DEGRADE", 4);
        STRATEGY_PLATFORM_FLOW_LIKE_DEGRADE = degradeScene5;
        DegradeScene degradeScene6 = new DegradeScene("STRATEGY_PLATFORM_TAP_LIKE_DEGRADE", 5);
        STRATEGY_PLATFORM_TAP_LIKE_DEGRADE = degradeScene6;
        DegradeScene degradeScene7 = new DegradeScene("ENTER_ROOM_DURATION", 6);
        ENTER_ROOM_DURATION = degradeScene7;
        DegradeScene degradeScene8 = new DegradeScene("AUDIENCE_EXP_HIGH_LEVEL_ENTER_ANIM", 7);
        AUDIENCE_EXP_HIGH_LEVEL_ENTER_ANIM = degradeScene8;
        DegradeScene degradeScene9 = new DegradeScene("AUDIENCE_EXP_HIGH_LEVEL_ECOM_ANIM", 8);
        AUDIENCE_EXP_HIGH_LEVEL_ECOM_ANIM = degradeScene9;
        DegradeScene degradeScene10 = new DegradeScene("AUDIENCE_EXP_DISABLE_HIGH_LEVEL_ENTER", 9);
        AUDIENCE_EXP_DISABLE_HIGH_LEVEL_ENTER = degradeScene10;
        DegradeScene degradeScene11 = new DegradeScene("AUDIENCE_EXP_HOT_COMMENT_TRAY", 10);
        AUDIENCE_EXP_HOT_COMMENT_TRAY = degradeScene11;
        DegradeScene degradeScene12 = new DegradeScene("AUDIENCE_EXP_PORTRAIT_DANMAKU", 11);
        AUDIENCE_EXP_PORTRAIT_DANMAKU = degradeScene12;
        DegradeScene degradeScene13 = new DegradeScene("AUDIENCE_EXP_LIKE_FLOW", 12);
        AUDIENCE_EXP_LIKE_FLOW = degradeScene13;
        DegradeScene degradeScene14 = new DegradeScene("AUDIENCE_EXP_COMMENT_CARNIVAL", 13);
        AUDIENCE_EXP_COMMENT_CARNIVAL = degradeScene14;
        DegradeScene degradeScene15 = new DegradeScene("AUDIENCE_EXP_PUBLIC_SCREEN_ANIM", 14);
        AUDIENCE_EXP_PUBLIC_SCREEN_ANIM = degradeScene15;
        DegradeScene[] degradeSceneArr = {degradeScene, degradeScene2, degradeScene3, degradeScene4, degradeScene5, degradeScene6, degradeScene7, degradeScene8, degradeScene9, degradeScene10, degradeScene11, degradeScene12, degradeScene13, degradeScene14, degradeScene15};
        $VALUES = degradeSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(degradeSceneArr);
    }

    public static DegradeScene valueOf(String str) {
        return (DegradeScene) Enum.valueOf(DegradeScene.class, str);
    }

    public DegradeScene(String str, int i) {
    }
}
