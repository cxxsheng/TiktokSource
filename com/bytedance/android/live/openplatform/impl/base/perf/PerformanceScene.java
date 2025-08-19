package com.bytedance.android.live.openplatform.impl.base.perf;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class PerformanceScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PerformanceScene[] $VALUES;
    public static final PerformanceScene CHOOSE_PAGE;
    public static final PerformanceScene CHOOSE_PAGE_LIST;
    public static final PerformanceScene CHOOSE_PAGE_LYNX;
    public static final PerformanceScene EXPLAIN_CARD;
    public static final PerformanceScene EXPLAIN_CARD_SETTING_DIALOG;
    public static final PerformanceScene MINI_APP_CONTEXT;
    public static final PerformanceScene SHELF_DIALOG;
    public static final PerformanceScene SHELF_MANAGEMENT_PAGE;
    public static final PerformanceScene SHELF_REQUEST;
    public static final PerformanceScene SNOW_FLAKE;
    public static final PerformanceScene UNKNOWN;
    public final String value;

    public static EnumEntries<PerformanceScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PerformanceScene[] values() {
        return (PerformanceScene[]) $VALUES.clone();
    }

    static {
        PerformanceScene performanceScene = new PerformanceScene("UNKNOWN", 0, "unknown");
        UNKNOWN = performanceScene;
        PerformanceScene performanceScene2 = new PerformanceScene("CHOOSE_PAGE", 1, "open_choose_page");
        CHOOSE_PAGE = performanceScene2;
        PerformanceScene performanceScene3 = new PerformanceScene("CHOOSE_PAGE_LIST", 2, "open_choose_page_list");
        CHOOSE_PAGE_LIST = performanceScene3;
        PerformanceScene performanceScene4 = new PerformanceScene("CHOOSE_PAGE_LYNX", 3, "open_choose_page_lynx");
        CHOOSE_PAGE_LYNX = performanceScene4;
        PerformanceScene performanceScene5 = new PerformanceScene("SHELF_MANAGEMENT_PAGE", 4, "open_shelf_management_page");
        SHELF_MANAGEMENT_PAGE = performanceScene5;
        PerformanceScene performanceScene6 = new PerformanceScene("SHELF_DIALOG", 5, "shelf_dialog");
        SHELF_DIALOG = performanceScene6;
        PerformanceScene performanceScene7 = new PerformanceScene("EXPLAIN_CARD_SETTING_DIALOG", 6, "explain_card_setting_dialog");
        EXPLAIN_CARD_SETTING_DIALOG = performanceScene7;
        PerformanceScene performanceScene8 = new PerformanceScene("MINI_APP_CONTEXT", 7, "mini_app_context");
        MINI_APP_CONTEXT = performanceScene8;
        PerformanceScene performanceScene9 = new PerformanceScene("SHELF_REQUEST", 8, "shelf_request");
        SHELF_REQUEST = performanceScene9;
        PerformanceScene performanceScene10 = new PerformanceScene("SNOW_FLAKE", 9, "snow_icon");
        SNOW_FLAKE = performanceScene10;
        PerformanceScene performanceScene11 = new PerformanceScene("EXPLAIN_CARD", 10, "explain_card");
        EXPLAIN_CARD = performanceScene11;
        PerformanceScene[] performanceSceneArr = {performanceScene, performanceScene2, performanceScene3, performanceScene4, performanceScene5, performanceScene6, performanceScene7, performanceScene8, performanceScene9, performanceScene10, performanceScene11};
        $VALUES = performanceSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(performanceSceneArr);
    }

    public static PerformanceScene valueOf(String str) {
        return (PerformanceScene) Enum.valueOf(PerformanceScene.class, str);
    }

    public PerformanceScene(String str, int i, String str2) {
        this.value = str2;
    }
}
