package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* renamed from: X.0Ao5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277900Ao5 extends SSettingKey<C277840Anz> {
    public static final C277900Ao5 LIZ;

    static {
        C277900Ao5 c277900Ao5 = new C277900Ao5();
        LIZ = c277900Ao5;
        c277900Ao5.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public C277900Ao5() {
        super("live_follow_empty_recommend_guide_config", "关注页直播内流刷空时引导看推荐直播", new C277840Anz(), new C277840Anz());
    }
}
