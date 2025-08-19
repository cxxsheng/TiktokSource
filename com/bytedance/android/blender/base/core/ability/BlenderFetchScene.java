package com.bytedance.android.blender.base.core.ability;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class BlenderFetchScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BlenderFetchScene[] $VALUES;
    public static final BlenderFetchScene PREFETCH;
    public static final BlenderFetchScene RELOAD;
    public static final BlenderFetchScene UNKNOWN;
    public final int value;

    public static EnumEntries<BlenderFetchScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static BlenderFetchScene[] values() {
        return (BlenderFetchScene[]) $VALUES.clone();
    }

    static {
        BlenderFetchScene blenderFetchScene = new BlenderFetchScene("UNKNOWN", 0, 0);
        UNKNOWN = blenderFetchScene;
        BlenderFetchScene blenderFetchScene2 = new BlenderFetchScene("PREFETCH", 1, 1);
        PREFETCH = blenderFetchScene2;
        BlenderFetchScene blenderFetchScene3 = new BlenderFetchScene("RELOAD", 2, 2);
        RELOAD = blenderFetchScene3;
        BlenderFetchScene[] blenderFetchSceneArr = {blenderFetchScene, blenderFetchScene2, blenderFetchScene3};
        $VALUES = blenderFetchSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(blenderFetchSceneArr);
    }

    public static BlenderFetchScene valueOf(String str) {
        return (BlenderFetchScene) Enum.valueOf(BlenderFetchScene.class, str);
    }

    public BlenderFetchScene(String str, int i, int i2) {
        this.value = i2;
    }
}
