package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* renamed from: X.06e5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1697806e5 extends SSettingKey<C1697706e4> {
    public static final C1697806e5 LIZ;

    static {
        C1697806e5 c1697806e5 = new C1697806e5();
        LIZ = c1697806e5;
        c1697806e5.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public C1697806e5() {
        super("live_light_feedback_config_v2", "满意度轻交互V2配置", new C1697706e4(), new C1697706e4());
    }
}
