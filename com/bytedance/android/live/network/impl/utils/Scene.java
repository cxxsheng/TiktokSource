package com.bytedance.android.live.network.impl.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class Scene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Scene[] $VALUES;
    public static final Scene SCENE_INNER_DRAW;
    public final String scene = "inner_draw";
    public final String desc = "内流";

    public static EnumEntries<Scene> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getScene() {
        return this.scene;
    }

    public static Scene[] values() {
        return (Scene[]) $VALUES.clone();
    }

    static {
        Scene scene = new Scene();
        SCENE_INNER_DRAW = scene;
        Scene[] sceneArr = {scene};
        $VALUES = sceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
    }

    public static Scene valueOf(String str) {
        return (Scene) Enum.valueOf(Scene.class, str);
    }
}
