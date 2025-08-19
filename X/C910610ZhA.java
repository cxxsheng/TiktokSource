package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.model.DynamicDSRConfig;

/* renamed from: X.0ZhA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910610ZhA extends SSettingKey<DynamicDSRConfig> {
    public static final C910610ZhA LIZ = new C910610ZhA();

    public C910610ZhA() {
        super("dynamic_dsr_config", "动态控制超分是否生效", new DynamicDSRConfig(), new DynamicDSRConfig());
    }
}
