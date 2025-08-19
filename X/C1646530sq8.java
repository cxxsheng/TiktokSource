package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* renamed from: X.0sq8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1646530sq8 extends SSettingKey<C07C1> {
    public static final C1646530sq8 LIZ;

    static {
        C1646530sq8 c1646530sq8 = new C1646530sq8();
        LIZ = c1646530sq8;
        c1646530sq8.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public C1646530sq8() {
        super("live_landscape_opt_config", "横屏体验框架优化配置", new C07C1(), new C07C1());
    }
}
