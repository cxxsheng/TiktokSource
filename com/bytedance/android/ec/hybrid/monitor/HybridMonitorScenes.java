package com.bytedance.android.ec.hybrid.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class HybridMonitorScenes {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HybridMonitorScenes[] $VALUES;
    public static final HybridMonitorScenes EC_STORE_FPS;
    public static final HybridMonitorScenes EC_WINDOW_FPS;
    public final String sceneName;

    public static EnumEntries<HybridMonitorScenes> getEntries() {
        return $ENTRIES;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public static HybridMonitorScenes[] values() {
        return (HybridMonitorScenes[]) $VALUES.clone();
    }

    static {
        HybridMonitorScenes hybridMonitorScenes = new HybridMonitorScenes("EC_STORE_FPS", 0, "ec_store_fps");
        EC_STORE_FPS = hybridMonitorScenes;
        HybridMonitorScenes hybridMonitorScenes2 = new HybridMonitorScenes("EC_WINDOW_FPS", 1, "ec_window_fps");
        EC_WINDOW_FPS = hybridMonitorScenes2;
        HybridMonitorScenes[] hybridMonitorScenesArr = {hybridMonitorScenes, hybridMonitorScenes2};
        $VALUES = hybridMonitorScenesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hybridMonitorScenesArr);
    }

    public static HybridMonitorScenes valueOf(String str) {
        return (HybridMonitorScenes) Enum.valueOf(HybridMonitorScenes.class, str);
    }

    public HybridMonitorScenes(String str, int i, String str2) {
        this.sceneName = str2;
    }
}
