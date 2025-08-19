package com.bytedance.android.ec.local.api.debug;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class ECDebugScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECDebugScene[] $VALUES;
    public static final ECDebugScene MALL;
    public static final ECDebugScene SHOP;
    public static final ECDebugScene WINDOW;

    public static EnumEntries<ECDebugScene> getEntries() {
        return $ENTRIES;
    }

    public static ECDebugScene[] values() {
        return (ECDebugScene[]) $VALUES.clone();
    }

    static {
        ECDebugScene eCDebugScene = new ECDebugScene("MALL", 0);
        MALL = eCDebugScene;
        ECDebugScene eCDebugScene2 = new ECDebugScene("SHOP", 1);
        SHOP = eCDebugScene2;
        ECDebugScene eCDebugScene3 = new ECDebugScene("WINDOW", 2);
        WINDOW = eCDebugScene3;
        ECDebugScene[] eCDebugSceneArr = {eCDebugScene, eCDebugScene2, eCDebugScene3};
        $VALUES = eCDebugSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCDebugSceneArr);
    }

    public static ECDebugScene valueOf(String str) {
        return (ECDebugScene) Enum.valueOf(ECDebugScene.class, str);
    }

    public ECDebugScene(String str, int i) {
    }
}
