package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class LaunchStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LaunchStage[] $VALUES;
    public static final LaunchStage CLOUDGAME_FIRST_FRAME;
    public static final LaunchStage CLOUDGAME_INIT;
    public static final LaunchStage CLOUDGAME_INIT_REQ;
    public static final LaunchStage CLOUDGAME_PLAY;
    public static final LaunchStage LAUNCH_START;
    public static final LaunchStage XPLAY_PLUGIN_READY;

    public static EnumEntries<LaunchStage> getEntries() {
        return $ENTRIES;
    }

    public static LaunchStage[] values() {
        return (LaunchStage[]) $VALUES.clone();
    }

    static {
        LaunchStage launchStage = new LaunchStage("LAUNCH_START", 0);
        LAUNCH_START = launchStage;
        LaunchStage launchStage2 = new LaunchStage("XPLAY_PLUGIN_READY", 1);
        XPLAY_PLUGIN_READY = launchStage2;
        LaunchStage launchStage3 = new LaunchStage("CLOUDGAME_INIT_REQ", 2);
        CLOUDGAME_INIT_REQ = launchStage3;
        LaunchStage launchStage4 = new LaunchStage("CLOUDGAME_INIT", 3);
        CLOUDGAME_INIT = launchStage4;
        LaunchStage launchStage5 = new LaunchStage("CLOUDGAME_FIRST_FRAME", 4);
        CLOUDGAME_FIRST_FRAME = launchStage5;
        LaunchStage launchStage6 = new LaunchStage("CLOUDGAME_PLAY", 5);
        CLOUDGAME_PLAY = launchStage6;
        LaunchStage[] launchStageArr = {launchStage, launchStage2, launchStage3, launchStage4, launchStage5, launchStage6};
        $VALUES = launchStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(launchStageArr);
    }

    public static LaunchStage valueOf(String str) {
        return (LaunchStage) Enum.valueOf(LaunchStage.class, str);
    }

    public LaunchStage(String str, int i) {
    }
}
