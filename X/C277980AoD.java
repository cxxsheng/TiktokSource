package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* renamed from: X.0AoD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277980AoD extends SSettingKey<Long> {
    public static final C277980AoD LIZ;

    static {
        C277980AoD c277980AoD = new C277980AoD();
        LIZ = c277980AoD;
        c277980AoD.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public C277980AoD() {
        super("live_setting_applog_key_event_mask", "拉流端播放器日志使用applog上报事件名", 0L, 0L);
    }
}
