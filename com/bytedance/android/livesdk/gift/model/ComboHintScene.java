package com.bytedance.android.livesdk.gift.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ComboHintScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComboHintScene[] $VALUES;
    public static final ComboHintScene GIFT_EXHIBITION;
    public static final ComboHintScene SEND_GOLD;
    public static final ComboHintScene SEND_TOGETHER;
    public final int scene;

    public static EnumEntries<ComboHintScene> getEntries() {
        return $ENTRIES;
    }

    public final int getScene() {
        return this.scene;
    }

    public static ComboHintScene[] values() {
        return (ComboHintScene[]) $VALUES.clone();
    }

    static {
        ComboHintScene comboHintScene = new ComboHintScene("GIFT_EXHIBITION", 0, 1);
        GIFT_EXHIBITION = comboHintScene;
        ComboHintScene comboHintScene2 = new ComboHintScene("SEND_TOGETHER", 1, 2);
        SEND_TOGETHER = comboHintScene2;
        ComboHintScene comboHintScene3 = new ComboHintScene("SEND_GOLD", 2, 3);
        SEND_GOLD = comboHintScene3;
        ComboHintScene[] comboHintSceneArr = {comboHintScene, comboHintScene2, comboHintScene3};
        $VALUES = comboHintSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(comboHintSceneArr);
    }

    public static ComboHintScene valueOf(String str) {
        return (ComboHintScene) Enum.valueOf(ComboHintScene.class, str);
    }

    public ComboHintScene(String str, int i, int i2) {
        this.scene = i2;
    }
}
