package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* renamed from: X.0Ao6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277910Ao6 extends SSettingKey<Boolean> {
    public static final C277910Ao6 LIZ;

    static {
        C277910Ao6 c277910Ao6 = new C277910Ao6();
        LIZ = c277910Ao6;
        c277910Ao6.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public C277910Ao6() {
        super("live_rts_preload_setting", "RTS信令预加载", Boolean.FALSE, Boolean.TRUE, "true:使用预加载", "false:不使用预加载");
    }
}
