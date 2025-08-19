package com.bytedance.android.ec.window.base.shopping.floatlive;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FloatScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FloatScene[] $VALUES;
    public static final FloatScene SHOP;
    public static final FloatScene WINDOW;
    public final String value;

    public static EnumEntries<FloatScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static FloatScene[] values() {
        return (FloatScene[]) $VALUES.clone();
    }

    static {
        FloatScene floatScene = new FloatScene("SHOP", 0, "shop");
        SHOP = floatScene;
        FloatScene floatScene2 = new FloatScene("WINDOW", 1, "window");
        WINDOW = floatScene2;
        FloatScene[] floatSceneArr = {floatScene, floatScene2};
        $VALUES = floatSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(floatSceneArr);
    }

    public static FloatScene valueOf(String str) {
        return (FloatScene) Enum.valueOf(FloatScene.class, str);
    }

    public FloatScene(String str, int i, String str2) {
        this.value = str2;
    }
}
