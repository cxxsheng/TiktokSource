package com.bytedance.android.live.link.player;

import X.C0UJC;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MultiPlayerScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiPlayerScene[] $VALUES;
    public static final MultiPlayerScene IN_ROOM;
    public static final MultiPlayerScene PREVIEW_FEED_FULL_SCREEN;
    public static final MultiPlayerScene UNKNOWN;

    public static EnumEntries<MultiPlayerScene> getEntries() {
        return $ENTRIES;
    }

    public static MultiPlayerScene[] values() {
        return (MultiPlayerScene[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = C0UJC.LIZ[ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "UNKNOWN";
            }
            return "PREVIEW_FEED_FULL_SCREEN";
        }
        return "IN_ROOM";
    }

    static {
        MultiPlayerScene multiPlayerScene = new MultiPlayerScene("IN_ROOM", 0);
        IN_ROOM = multiPlayerScene;
        MultiPlayerScene multiPlayerScene2 = new MultiPlayerScene("PREVIEW_FEED_FULL_SCREEN", 1);
        PREVIEW_FEED_FULL_SCREEN = multiPlayerScene2;
        MultiPlayerScene multiPlayerScene3 = new MultiPlayerScene("UNKNOWN", 2);
        UNKNOWN = multiPlayerScene3;
        MultiPlayerScene[] multiPlayerSceneArr = {multiPlayerScene, multiPlayerScene2, multiPlayerScene3};
        $VALUES = multiPlayerSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiPlayerSceneArr);
    }

    public static MultiPlayerScene valueOf(String str) {
        return (MultiPlayerScene) Enum.valueOf(MultiPlayerScene.class, str);
    }

    public MultiPlayerScene(String str, int i) {
    }
}
