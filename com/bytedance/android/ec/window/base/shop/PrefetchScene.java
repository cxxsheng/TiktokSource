package com.bytedance.android.ec.window.base.shop;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class PrefetchScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PrefetchScene[] $VALUES;
    public static final PrefetchScene TABKIT;
    public static final PrefetchScene WINDOW;

    public static EnumEntries<PrefetchScene> getEntries() {
        return $ENTRIES;
    }

    public static PrefetchScene[] values() {
        return (PrefetchScene[]) $VALUES.clone();
    }

    static {
        PrefetchScene prefetchScene = new PrefetchScene("WINDOW", 0);
        WINDOW = prefetchScene;
        PrefetchScene prefetchScene2 = new PrefetchScene("TABKIT", 1);
        TABKIT = prefetchScene2;
        PrefetchScene[] prefetchSceneArr = {prefetchScene, prefetchScene2};
        $VALUES = prefetchSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(prefetchSceneArr);
    }

    public static PrefetchScene valueOf(String str) {
        return (PrefetchScene) Enum.valueOf(PrefetchScene.class, str);
    }

    public PrefetchScene(String str, int i) {
    }
}
