package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* renamed from: X.06e6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1697906e6 extends SSettingKey<Boolean> {
    public static final C1697906e6 LIZ;

    static {
        C1697906e6 c1697906e6 = new C1697906e6();
        LIZ = c1697906e6;
        c1697906e6.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1697906e6() {
        Boolean bool = Boolean.FALSE;
        super("live_cold_start_widget_load_opt", "冷启widget加载优化", bool, bool);
    }
}
