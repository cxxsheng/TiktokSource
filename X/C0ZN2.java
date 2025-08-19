package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* renamed from: X.0ZN2, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZN2 extends SSettingKey<C903000ZNv> {
    public static final C0ZN2 LIZ;

    static {
        C0ZN2 c0zn2 = new C0ZN2();
        LIZ = c0zn2;
        c0zn2.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public C0ZN2() {
        super("live_half_screen_background_opt", "半屏流背景图优化", new C903000ZNv(), new C903000ZNv());
    }
}
