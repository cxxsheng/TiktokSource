package com.bytedance.android.livesdk.gift.platform.business.jsbridge.methods;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class AIWishGiftRoomScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIWishGiftRoomScene[] $VALUES;
    public static final AIWishGiftRoomScene Audio;
    public static final AIWishGiftRoomScene External;
    public static final AIWishGiftRoomScene Media;
    public static final AIWishGiftRoomScene ScreenShot;
    public static final AIWishGiftRoomScene Unknown;
    public static final AIWishGiftRoomScene Video;
    public final Number value;

    public static EnumEntries<AIWishGiftRoomScene> getEntries() {
        return $ENTRIES;
    }

    public final Number getValue() {
        return this.value;
    }

    public static AIWishGiftRoomScene[] values() {
        return (AIWishGiftRoomScene[]) $VALUES.clone();
    }

    static {
        AIWishGiftRoomScene aIWishGiftRoomScene = new AIWishGiftRoomScene("Unknown", 0, -1);
        Unknown = aIWishGiftRoomScene;
        AIWishGiftRoomScene aIWishGiftRoomScene2 = new AIWishGiftRoomScene("Video", 1, 0);
        Video = aIWishGiftRoomScene2;
        AIWishGiftRoomScene aIWishGiftRoomScene3 = new AIWishGiftRoomScene("Audio", 2, 1);
        Audio = aIWishGiftRoomScene3;
        AIWishGiftRoomScene aIWishGiftRoomScene4 = new AIWishGiftRoomScene("External", 3, 2);
        External = aIWishGiftRoomScene4;
        AIWishGiftRoomScene aIWishGiftRoomScene5 = new AIWishGiftRoomScene("ScreenShot", 4, 3);
        ScreenShot = aIWishGiftRoomScene5;
        AIWishGiftRoomScene aIWishGiftRoomScene6 = new AIWishGiftRoomScene("Media", 5, 5);
        Media = aIWishGiftRoomScene6;
        AIWishGiftRoomScene[] aIWishGiftRoomSceneArr = {aIWishGiftRoomScene, aIWishGiftRoomScene2, aIWishGiftRoomScene3, aIWishGiftRoomScene4, aIWishGiftRoomScene5, aIWishGiftRoomScene6};
        $VALUES = aIWishGiftRoomSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIWishGiftRoomSceneArr);
    }

    public static AIWishGiftRoomScene valueOf(String str) {
        return (AIWishGiftRoomScene) Enum.valueOf(AIWishGiftRoomScene.class, str);
    }

    public AIWishGiftRoomScene(String str, int i, Number number) {
        this.value = number;
    }
}
