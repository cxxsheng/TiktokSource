package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.17rI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21201717rI extends SSettingKey<Integer> {
    public static final C21201717rI LIZ = new C21201717rI();

    public C21201717rI() {
        super("live_stream_bitrate_adapt", "直播推流码率自适应", -1, 2, "-1:服务端下发值", "0:BITRATE_ADAPT_STRATEGY_NORMAL", "1:BITRATE_ADAPT_STRATEGY_SENSITIVE", "2:BITRATE_ADAPT_STRATEGY_MORE_SENSITIVE");
    }
}
