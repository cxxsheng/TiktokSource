package com.bytedance.android.live.broadcastgame.opengame.cloudgame.model;

import X.C1474940oNN;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class LiveCloudGameSceneType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveCloudGameSceneType[] $VALUES;
    public static final C1474940oNN Companion;
    public static final LiveCloudGameSceneType TIME_LIMITED;
    public static final LiveCloudGameSceneType TIME_UNLIMITED;
    public final String extra2Game;
    public final boolean isUnLimited;
    public final int scene;

    public static EnumEntries<LiveCloudGameSceneType> getEntries() {
        return $ENTRIES;
    }

    public final String getExtra2Game() {
        return this.extra2Game;
    }

    public final int getScene() {
        return this.scene;
    }

    public final boolean isUnLimited() {
        return this.isUnLimited;
    }

    public static LiveCloudGameSceneType[] values() {
        return (LiveCloudGameSceneType[]) $VALUES.clone();
    }

    static {
        LiveCloudGameSceneType liveCloudGameSceneType = new LiveCloudGameSceneType(0, 1, "TIME_UNLIMITED", ProfileManager.VERSION, true);
        TIME_UNLIMITED = liveCloudGameSceneType;
        LiveCloudGameSceneType liveCloudGameSceneType2 = new LiveCloudGameSceneType(1, 2, "TIME_LIMITED", "0", false);
        TIME_LIMITED = liveCloudGameSceneType2;
        LiveCloudGameSceneType[] liveCloudGameSceneTypeArr = {liveCloudGameSceneType, liveCloudGameSceneType2};
        $VALUES = liveCloudGameSceneTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveCloudGameSceneTypeArr);
        Companion = new C1474940oNN();
    }

    public static LiveCloudGameSceneType valueOf(String str) {
        return (LiveCloudGameSceneType) Enum.valueOf(LiveCloudGameSceneType.class, str);
    }

    public LiveCloudGameSceneType(int i, int i2, String str, String str2, boolean z) {
        this.isUnLimited = z;
        this.extra2Game = str2;
        this.scene = i2;
    }
}
