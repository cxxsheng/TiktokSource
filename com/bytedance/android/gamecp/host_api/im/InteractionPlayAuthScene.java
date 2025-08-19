package com.bytedance.android.gamecp.host_api.im;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class InteractionPlayAuthScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InteractionPlayAuthScene[] $VALUES;
    public static final InteractionPlayAuthScene InteractionPlayDefaultAuth;
    public static final InteractionPlayAuthScene InteractionPlayExchangeAuth;
    public final long scene;

    public static EnumEntries<InteractionPlayAuthScene> getEntries() {
        return $ENTRIES;
    }

    public final long getScene() {
        return this.scene;
    }

    public static InteractionPlayAuthScene[] values() {
        return (InteractionPlayAuthScene[]) $VALUES.clone();
    }

    static {
        InteractionPlayAuthScene interactionPlayAuthScene = new InteractionPlayAuthScene("InteractionPlayDefaultAuth", 0, 0L);
        InteractionPlayDefaultAuth = interactionPlayAuthScene;
        InteractionPlayAuthScene interactionPlayAuthScene2 = new InteractionPlayAuthScene("InteractionPlayExchangeAuth", 1, 1L);
        InteractionPlayExchangeAuth = interactionPlayAuthScene2;
        InteractionPlayAuthScene[] interactionPlayAuthSceneArr = {interactionPlayAuthScene, interactionPlayAuthScene2};
        $VALUES = interactionPlayAuthSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interactionPlayAuthSceneArr);
    }

    public static InteractionPlayAuthScene valueOf(String str) {
        return (InteractionPlayAuthScene) Enum.valueOf(InteractionPlayAuthScene.class, str);
    }

    public InteractionPlayAuthScene(String str, int i, long j) {
        this.scene = j;
    }
}
