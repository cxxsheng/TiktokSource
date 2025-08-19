package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class MultiSceneInnerDrawPreloadConfig {
    public static final MultiSceneInnerDrawPreloadConfig INSTANCE = new MultiSceneInnerDrawPreloadConfig();

    public final boolean fixMemoryLeak() {
        if (LIVE_PLAYER_SMOOTH_ENTER_ROOM.INSTANCE.getValue().LJIIJJI() && new SSettingKey<Boolean>() { // from class: X.0PTd
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public final boolean isInnerDrawPreload() {
        if (LIVE_PLAYER_SMOOTH_ENTER_ROOM.INSTANCE.getValue().LJIIJJI() && new SSettingKey<Boolean>() { // from class: X.0OnB
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public final boolean isNitaInflateFeedViewLayout() {
        if (LIVE_PLAYER_SMOOTH_ENTER_ROOM.INSTANCE.getValue().LJIIJJI() && new SSettingKey<Boolean>() { // from class: X.0OoZ
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return true;
        }
        return false;
    }
}
