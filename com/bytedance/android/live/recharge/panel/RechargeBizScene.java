package com.bytedance.android.live.recharge.panel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class RechargeBizScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RechargeBizScene[] $VALUES;
    public static final RechargeBizScene SCENE_FANS_NOPASSWORD;
    public static final RechargeBizScene SCENE_NORMAL;
    public static final RechargeBizScene SCENE_PK_NOPASSWORD;
    public final int scene;

    public static EnumEntries<RechargeBizScene> getEntries() {
        return $ENTRIES;
    }

    public final int getScene() {
        return this.scene;
    }

    public static RechargeBizScene[] values() {
        return (RechargeBizScene[]) $VALUES.clone();
    }

    static {
        RechargeBizScene rechargeBizScene = new RechargeBizScene("SCENE_NORMAL", 0, 0);
        SCENE_NORMAL = rechargeBizScene;
        RechargeBizScene rechargeBizScene2 = new RechargeBizScene("SCENE_PK_NOPASSWORD", 1, 1);
        SCENE_PK_NOPASSWORD = rechargeBizScene2;
        RechargeBizScene rechargeBizScene3 = new RechargeBizScene("SCENE_FANS_NOPASSWORD", 2, 2);
        SCENE_FANS_NOPASSWORD = rechargeBizScene3;
        RechargeBizScene[] rechargeBizSceneArr = {rechargeBizScene, rechargeBizScene2, rechargeBizScene3};
        $VALUES = rechargeBizSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rechargeBizSceneArr);
    }

    public static RechargeBizScene valueOf(String str) {
        return (RechargeBizScene) Enum.valueOf(RechargeBizScene.class, str);
    }

    public RechargeBizScene(String str, int i, int i2) {
        this.scene = i2;
    }
}
