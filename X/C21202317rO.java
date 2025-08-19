package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.performance.LiveDegradeThresholdSetting;

/* renamed from: X.17rO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21202317rO extends SSettingKey<LiveDegradeThresholdSetting> {
    public static final C21202317rO LIZ = new C21202317rO();

    public C21202317rO() {
        super("live_degrade_threshold_setting", "性能降级阈值配置", new LiveDegradeThresholdSetting(), new LiveDegradeThresholdSetting());
    }
}
