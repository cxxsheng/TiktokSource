package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.model.LiveBackgroundOptConfig;

/* renamed from: X.0ZLV, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZLV extends SSettingKey<LiveBackgroundOptConfig> {
    public static final C0ZLV LIZ = new C0ZLV();

    public C0ZLV() {
        super("live_background_switch", "直播间退后台优化", new LiveBackgroundOptConfig(), new LiveBackgroundOptConfig(), false);
    }
}
