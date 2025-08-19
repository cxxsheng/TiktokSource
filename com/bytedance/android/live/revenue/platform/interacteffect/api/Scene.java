package com.bytedance.android.live.revenue.platform.interacteffect.api;

import X.C21104617bd;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class Scene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Scene[] $VALUES;
    public static final Scene ATMOSPHERE;
    public static final C21104617bd Companion;
    public static final Scene GIFT;
    public static final Scene UNKNOWN;
    public final int value;

    public static EnumEntries<Scene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static Scene[] values() {
        return (Scene[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.17bd] */
    static {
        Scene scene = new Scene("GIFT", 0, 100);
        GIFT = scene;
        Scene scene2 = new Scene("ATMOSPHERE", 1, 101);
        ATMOSPHERE = scene2;
        Scene scene3 = new Scene("UNKNOWN", 2, -1);
        UNKNOWN = scene3;
        Scene[] sceneArr = {scene, scene2, scene3};
        $VALUES = sceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
        Companion = new Object() { // from class: X.17bd
        };
    }

    public static Scene valueOf(String str) {
        return (Scene) Enum.valueOf(Scene.class, str);
    }

    public Scene(String str, int i, int i2) {
        this.value = i2;
    }
}
