package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* renamed from: X.0Zt5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C918000Zt5 extends SSettingKey<C937350aOI> {
    public static final C918000Zt5 LIZ;

    static {
        C918000Zt5 c918000Zt5 = new C918000Zt5();
        LIZ = c918000Zt5;
        c918000Zt5.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public C918000Zt5() {
        super("live_vboost_opt", "vboost性能加速优化", new C937350aOI(), new C937350aOI());
    }
}
