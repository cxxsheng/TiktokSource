package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.vs.BusinessInformationConfig;

/* renamed from: X.07OK, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07OK extends SettingKey<BusinessInformationConfig> {
    public static final C07OK LIZ = new C07OK();

    public C07OK() {
        super("live_business_information_config", "是否允许展示商业化信息", new BusinessInformationConfig(), new BusinessInformationConfig());
    }
}
