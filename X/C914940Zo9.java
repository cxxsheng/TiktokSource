package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.interactivity.DiggOptConfig;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* renamed from: X.0Zo9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914940Zo9 extends SSettingKey<DiggOptConfig> {
    public static final C914940Zo9 LIZ;

    static {
        C914940Zo9 c914940Zo9 = new C914940Zo9();
        LIZ = c914940Zo9;
        c914940Zo9.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public C914940Zo9() {
        super("live_digg_anim_opt_config", "点赞动画优化开关", new DiggOptConfig(), new DiggOptConfig());
    }
}
