package com.bytedance.android.livesdk.config;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class LIVE_INTERACT_GIFT_SCORE_LIMITS extends SSettingKey<InteractGiftScoreLimitConfig> {
    public static final LIVE_INTERACT_GIFT_SCORE_LIMITS INSTANCE = new LIVE_INTERACT_GIFT_SCORE_LIMITS();

    public LIVE_INTERACT_GIFT_SCORE_LIMITS() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(8);
        arrayList.add(12);
        arrayList.add(5);
        arrayList.add(16);
        arrayList.add(9);
        InteractGiftScoreLimitConfig interactGiftScoreLimitConfig = new InteractGiftScoreLimitConfig(arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        arrayList2.add(12);
        arrayList2.add(5);
        arrayList2.add(16);
        arrayList2.add(9);
        super("live_interact_gift_score_limits", "飞麦大礼物场景机型评分限制", interactGiftScoreLimitConfig, new InteractGiftScoreLimitConfig(arrayList2));
    }
}
