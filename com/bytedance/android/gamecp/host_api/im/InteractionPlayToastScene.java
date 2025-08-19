package com.bytedance.android.gamecp.host_api.im;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class InteractionPlayToastScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InteractionPlayToastScene[] $VALUES;
    public static final Companion Companion;
    public static final InteractionPlayToastScene InteractionPlayAppNotSupportToast;
    public static final InteractionPlayToastScene InteractionPlayDefaultToast;
    public static final InteractionPlayToastScene InteractionPlayMinorHealthToast;
    public final int value;

    public static EnumEntries<InteractionPlayToastScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static InteractionPlayToastScene[] values() {
        return (InteractionPlayToastScene[]) $VALUES.clone();
    }

    static {
        InteractionPlayToastScene interactionPlayToastScene = new InteractionPlayToastScene("InteractionPlayDefaultToast", 0, 0);
        InteractionPlayDefaultToast = interactionPlayToastScene;
        InteractionPlayToastScene interactionPlayToastScene2 = new InteractionPlayToastScene("InteractionPlayMinorHealthToast", 1, 1);
        InteractionPlayMinorHealthToast = interactionPlayToastScene2;
        InteractionPlayToastScene interactionPlayToastScene3 = new InteractionPlayToastScene("InteractionPlayAppNotSupportToast", 2, 2);
        InteractionPlayAppNotSupportToast = interactionPlayToastScene3;
        InteractionPlayToastScene[] interactionPlayToastSceneArr = {interactionPlayToastScene, interactionPlayToastScene2, interactionPlayToastScene3};
        $VALUES = interactionPlayToastSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interactionPlayToastSceneArr);
        Companion = new Companion();
    }

    public static InteractionPlayToastScene valueOf(String str) {
        return (InteractionPlayToastScene) Enum.valueOf(InteractionPlayToastScene.class, str);
    }

    public static final class Companion {
        public final InteractionPlayToastScene fromValue(int i) {
            for (InteractionPlayToastScene interactionPlayToastScene : InteractionPlayToastScene.values()) {
                if (interactionPlayToastScene.getValue() == i) {
                    return interactionPlayToastScene;
                }
            }
            return InteractionPlayToastScene.InteractionPlayDefaultToast;
        }
    }

    public InteractionPlayToastScene(String str, int i, int i2) {
        this.value = i2;
    }
}
