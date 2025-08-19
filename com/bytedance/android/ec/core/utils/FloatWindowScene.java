package com.bytedance.android.ec.core.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class FloatWindowScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FloatWindowScene[] $VALUES;
    public static final FloatWindowScene SCENE_3D;

    public static EnumEntries<FloatWindowScene> getEntries() {
        return $ENTRIES;
    }

    public static FloatWindowScene[] values() {
        return (FloatWindowScene[]) $VALUES.clone();
    }

    static {
        FloatWindowScene floatWindowScene = new FloatWindowScene();
        SCENE_3D = floatWindowScene;
        FloatWindowScene[] floatWindowSceneArr = {floatWindowScene};
        $VALUES = floatWindowSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(floatWindowSceneArr);
    }

    public static FloatWindowScene valueOf(String str) {
        return (FloatWindowScene) Enum.valueOf(FloatWindowScene.class, str);
    }
}
