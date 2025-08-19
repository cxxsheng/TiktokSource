package com.bytedance.android.live.recharge.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SendGiftNoBalanceScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SendGiftNoBalanceScene[] $VALUES;
    public static final SendGiftNoBalanceScene FANS_CLUB_LIGHT_BOARD;
    public final String sceneName = "fansclub_panel_light_board";

    public static EnumEntries<SendGiftNoBalanceScene> getEntries() {
        return $ENTRIES;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public static SendGiftNoBalanceScene[] values() {
        return (SendGiftNoBalanceScene[]) $VALUES.clone();
    }

    static {
        SendGiftNoBalanceScene sendGiftNoBalanceScene = new SendGiftNoBalanceScene();
        FANS_CLUB_LIGHT_BOARD = sendGiftNoBalanceScene;
        SendGiftNoBalanceScene[] sendGiftNoBalanceSceneArr = {sendGiftNoBalanceScene};
        $VALUES = sendGiftNoBalanceSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sendGiftNoBalanceSceneArr);
    }

    public static SendGiftNoBalanceScene valueOf(String str) {
        return (SendGiftNoBalanceScene) Enum.valueOf(SendGiftNoBalanceScene.class, str);
    }
}
