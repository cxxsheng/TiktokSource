package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes.dex */
public final class LIVE_COMMON_TALKROOM_SUPPORT_SEI_VERLIST extends SSettingKey<Integer[]> {
    public static final LIVE_COMMON_TALKROOM_SUPPORT_SEI_VERLIST INSTANCE = new LIVE_COMMON_TALKROOM_SUPPORT_SEI_VERLIST();

    public LIVE_COMMON_TALKROOM_SUPPORT_SEI_VERLIST() {
        super("live_common_talkroom_support_sei_verlist", new Integer[]{5, 6, 7, 8, 9, 10, 11, 12, 13, 15, 16, 17}, "不走通用麦位，走特定业务Widget的SEI ver");
    }
}
