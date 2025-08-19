package com.bytedance.android.ec.model.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PdpAddShopCartEventScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PdpAddShopCartEventScene[] $VALUES;
    public static final PdpAddShopCartEventScene CART_ANIMATION_ACTION;
    public static final PdpAddShopCartEventScene CART_NUM_UPDATE_ACTION;

    public static EnumEntries<PdpAddShopCartEventScene> getEntries() {
        return $ENTRIES;
    }

    public static PdpAddShopCartEventScene[] values() {
        return (PdpAddShopCartEventScene[]) $VALUES.clone();
    }

    static {
        PdpAddShopCartEventScene pdpAddShopCartEventScene = new PdpAddShopCartEventScene("CART_ANIMATION_ACTION", 0);
        CART_ANIMATION_ACTION = pdpAddShopCartEventScene;
        PdpAddShopCartEventScene pdpAddShopCartEventScene2 = new PdpAddShopCartEventScene("CART_NUM_UPDATE_ACTION", 1);
        CART_NUM_UPDATE_ACTION = pdpAddShopCartEventScene2;
        PdpAddShopCartEventScene[] pdpAddShopCartEventSceneArr = {pdpAddShopCartEventScene, pdpAddShopCartEventScene2};
        $VALUES = pdpAddShopCartEventSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pdpAddShopCartEventSceneArr);
    }

    public static PdpAddShopCartEventScene valueOf(String str) {
        return (PdpAddShopCartEventScene) Enum.valueOf(PdpAddShopCartEventScene.class, str);
    }

    public PdpAddShopCartEventScene(String str, int i) {
    }
}
