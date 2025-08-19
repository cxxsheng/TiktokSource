package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* renamed from: X.0AoB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277960AoB extends SSettingKey<C277970AoC> {
    public static final C277960AoB LIZ;

    static {
        C277960AoB c277960AoB = new C277960AoB();
        LIZ = c277960AoB;
        c277960AoB.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public C277960AoB() {
        super("live_widget_priority_config", "widget优先级配置", new C277970AoC(), new C277970AoC());
    }
}
