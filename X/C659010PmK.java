package X;

import com.bytedance.android.livesdk.config.BusinessDegradeStrategyConfig;
import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0PmK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659010PmK extends SSettingKey<BusinessDegradeStrategyConfig> {
    public static final C659010PmK LIZ = new C659010PmK();

    public C659010PmK() {
        super("live_interactive_degarde_config", "连麦功能性能降级", new BusinessDegradeStrategyConfig(), new BusinessDegradeStrategyConfig());
    }
}
