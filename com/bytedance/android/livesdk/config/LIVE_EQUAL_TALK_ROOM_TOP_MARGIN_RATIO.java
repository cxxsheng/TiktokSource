package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO extends SSettingKey<Float> {
    public static final LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO INSTANCE = new LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO() {
        Float fValueOf = Float.valueOf(0.2019f);
        super("live_equal_talk_room_top_margin_ratio", "平权九宫格上边距的合流比例", fValueOf, fValueOf);
    }
}
