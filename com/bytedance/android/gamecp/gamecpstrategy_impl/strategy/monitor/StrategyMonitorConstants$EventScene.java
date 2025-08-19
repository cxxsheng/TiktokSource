package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class StrategyMonitorConstants$EventScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StrategyMonitorConstants$EventScene[] $VALUES;
    public static final StrategyMonitorConstants$EventScene DETAIL_TAB_LABEL;
    public static final StrategyMonitorConstants$EventScene STRATEGY_TAB_DEFAULT;
    public static final StrategyMonitorConstants$EventScene STRATEGY_TAB_FEEDS_LOAD_MORE;
    public static final StrategyMonitorConstants$EventScene STRATEGY_TAB_LABEL;
    public static final StrategyMonitorConstants$EventScene STRATEGY_TAB_LOAD_MORE;
    public final String scene;

    public static EnumEntries<StrategyMonitorConstants$EventScene> getEntries() {
        return $ENTRIES;
    }

    public final String getScene() {
        return this.scene;
    }

    public static StrategyMonitorConstants$EventScene[] values() {
        return (StrategyMonitorConstants$EventScene[]) $VALUES.clone();
    }

    static {
        StrategyMonitorConstants$EventScene strategyMonitorConstants$EventScene = new StrategyMonitorConstants$EventScene("STRATEGY_TAB_LOAD_MORE", 0, "STRATEGY_TAB_LOAD_MORE");
        STRATEGY_TAB_LOAD_MORE = strategyMonitorConstants$EventScene;
        StrategyMonitorConstants$EventScene strategyMonitorConstants$EventScene2 = new StrategyMonitorConstants$EventScene("STRATEGY_TAB_FEEDS_LOAD_MORE", 1, "STRATEGY_TAB_FEEDS_LOAD_MORE");
        STRATEGY_TAB_FEEDS_LOAD_MORE = strategyMonitorConstants$EventScene2;
        StrategyMonitorConstants$EventScene strategyMonitorConstants$EventScene3 = new StrategyMonitorConstants$EventScene("DETAIL_TAB_LABEL", 2, "DETAIL_TAB_LABEL");
        DETAIL_TAB_LABEL = strategyMonitorConstants$EventScene3;
        StrategyMonitorConstants$EventScene strategyMonitorConstants$EventScene4 = new StrategyMonitorConstants$EventScene("STRATEGY_TAB_LABEL", 3, "STRATEGY_TAB_LABEL");
        STRATEGY_TAB_LABEL = strategyMonitorConstants$EventScene4;
        StrategyMonitorConstants$EventScene strategyMonitorConstants$EventScene5 = new StrategyMonitorConstants$EventScene("STRATEGY_TAB_DEFAULT", 4, "STRATEGY_TAB_DEFAULT");
        STRATEGY_TAB_DEFAULT = strategyMonitorConstants$EventScene5;
        StrategyMonitorConstants$EventScene[] strategyMonitorConstants$EventSceneArr = {strategyMonitorConstants$EventScene, strategyMonitorConstants$EventScene2, strategyMonitorConstants$EventScene3, strategyMonitorConstants$EventScene4, strategyMonitorConstants$EventScene5};
        $VALUES = strategyMonitorConstants$EventSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(strategyMonitorConstants$EventSceneArr);
    }

    public static StrategyMonitorConstants$EventScene valueOf(String str) {
        return (StrategyMonitorConstants$EventScene) Enum.valueOf(StrategyMonitorConstants$EventScene.class, str);
    }

    public StrategyMonitorConstants$EventScene(String str, int i, String str2) {
        this.scene = str2;
    }
}
