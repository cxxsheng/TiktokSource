package com.bytedance.android.formatapi.typer;

import X.C2279021E2f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class TyperScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TyperScene[] $VALUES;
    public static final C2279021E2f Companion;
    public static final TyperScene DEFAULT;
    public static final TyperScene FORMAT_LIVE;
    public static final TyperScene IM_FORMAT;
    public final String scene;

    public static EnumEntries<TyperScene> getEntries() {
        return $ENTRIES;
    }

    public final String getScene() {
        return this.scene;
    }

    public static TyperScene[] values() {
        return (TyperScene[]) $VALUES.clone();
    }

    static {
        TyperScene typerScene = new TyperScene("IM_FORMAT", 0, "im_format");
        IM_FORMAT = typerScene;
        TyperScene typerScene2 = new TyperScene("FORMAT_LIVE", 1, "format_live");
        FORMAT_LIVE = typerScene2;
        TyperScene typerScene3 = new TyperScene("DEFAULT", 2, "default");
        DEFAULT = typerScene3;
        TyperScene[] typerSceneArr = {typerScene, typerScene2, typerScene3};
        $VALUES = typerSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(typerSceneArr);
        Companion = new C2279021E2f();
    }

    public static TyperScene valueOf(String str) {
        return (TyperScene) Enum.valueOf(TyperScene.class, str);
    }

    public TyperScene(String str, int i, String str2) {
        this.scene = str2;
    }
}
