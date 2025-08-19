package com.bytedance.android.live.broadcast.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class CategoryScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CategoryScene[] $VALUES;
    public static final CategoryScene GAME;
    public static final CategoryScene VIDEO;
    public final int value;

    public static EnumEntries<CategoryScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CategoryScene[] values() {
        return (CategoryScene[]) $VALUES.clone();
    }

    static {
        CategoryScene categoryScene = new CategoryScene("VIDEO", 0, 1);
        VIDEO = categoryScene;
        CategoryScene categoryScene2 = new CategoryScene("GAME", 1, 2);
        GAME = categoryScene2;
        CategoryScene[] categorySceneArr = {categoryScene, categoryScene2};
        $VALUES = categorySceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(categorySceneArr);
    }

    public static CategoryScene valueOf(String str) {
        return (CategoryScene) Enum.valueOf(CategoryScene.class, str);
    }

    public CategoryScene(String str, int i, int i2) {
        this.value = i2;
    }
}
