package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.04LM, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04LM extends SSettingKey<Integer> {
    public static final C04LM LIZ = new C04LM();

    public C04LM() {
        super("live_inner_feed_hot_refresh_stay_time", "单个直播间停留时长触发热更新", 180, 180);
    }
}
