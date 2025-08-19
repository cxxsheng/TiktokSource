package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.model.LiveAPiRetryConfig;

/* renamed from: X.0AqO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279330AqO extends SSettingKey<LiveAPiRetryConfig> {
    public static final C279330AqO LIZ = new C279330AqO();

    public C279330AqO() {
        super("live_api_retry_config", "直播接口重试", new LiveAPiRetryConfig(), new LiveAPiRetryConfig());
    }
}
