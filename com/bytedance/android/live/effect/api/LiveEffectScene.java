package com.bytedance.android.live.effect.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class LiveEffectScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveEffectScene[] $VALUES;
    public static final LiveEffectScene GiftMenuLive;
    public static final LiveEffectScene GiftMenuPreview;
    public static final LiveEffectScene Live;
    public static final LiveEffectScene Preview;
    public static final LiveEffectScene Vr;
    public final String page;

    public static EnumEntries<LiveEffectScene> getEntries() {
        return $ENTRIES;
    }

    public final String getPage() {
        return this.page;
    }

    public static LiveEffectScene[] values() {
        return (LiveEffectScene[]) $VALUES.clone();
    }

    static {
        LiveEffectScene liveEffectScene = new LiveEffectScene("Preview", 0, "live_take_page");
        Preview = liveEffectScene;
        LiveEffectScene liveEffectScene2 = new LiveEffectScene("Live", 1, "live_take_detail");
        Live = liveEffectScene2;
        LiveEffectScene liveEffectScene3 = new LiveEffectScene("GiftMenuPreview", 2, "live_take_page_gift_menu");
        GiftMenuPreview = liveEffectScene3;
        LiveEffectScene liveEffectScene4 = new LiveEffectScene("GiftMenuLive", 3, "live_take_detail_gift_menu");
        GiftMenuLive = liveEffectScene4;
        LiveEffectScene liveEffectScene5 = new LiveEffectScene("Vr", 4, "live_vr");
        Vr = liveEffectScene5;
        LiveEffectScene[] liveEffectSceneArr = {liveEffectScene, liveEffectScene2, liveEffectScene3, liveEffectScene4, liveEffectScene5};
        $VALUES = liveEffectSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveEffectSceneArr);
    }

    public static LiveEffectScene valueOf(String str) {
        return (LiveEffectScene) Enum.valueOf(LiveEffectScene.class, str);
    }

    public LiveEffectScene(String str, int i, String str2) {
        this.page = str2;
    }
}
