package com.bytedance.android.livesdk.config;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class LIVE_MULTI_INTERACT_GIFT_EMOJI_SETTINGS extends SSettingKey<InteractGiftEmojiConfig> {
    public static final LIVE_MULTI_INTERACT_GIFT_EMOJI_SETTINGS INSTANCE = new LIVE_MULTI_INTERACT_GIFT_EMOJI_SETTINGS();

    public LIVE_MULTI_INTERACT_GIFT_EMOJI_SETTINGS() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(8);
        arrayList.add(12);
        arrayList.add(5);
        arrayList.add(16);
        arrayList.add(9);
        InteractGiftEmojiConfig interactGiftEmojiConfig = new InteractGiftEmojiConfig(arrayList, 200L);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        arrayList2.add(12);
        arrayList2.add(5);
        arrayList2.add(16);
        arrayList2.add(9);
        super("live_interact_gift_emoji_settings", "飞麦礼物间隔时长以及场景支持", interactGiftEmojiConfig, new InteractGiftEmojiConfig(arrayList2, 200L));
    }
}
