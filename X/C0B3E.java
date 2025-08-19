package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* renamed from: X.0B3E, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B3E extends SSettingKey<C0B3H> {
    public static final C0B3E LIZ;

    static {
        C0B3E c0b3e = new C0B3E();
        LIZ = c0b3e;
        c0b3e.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public C0B3E() {
        super("live_enable_open_topic", "直播支持话题AB", new C0B3H(), new C0B3H());
    }
}
