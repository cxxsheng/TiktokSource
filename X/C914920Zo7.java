package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* renamed from: X.0Zo7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914920Zo7 extends SSettingKey<C915040ZoJ> {
    public static final C914920Zo7 LIZ;

    static {
        C914920Zo7 c914920Zo7 = new C914920Zo7();
        LIZ = c914920Zo7;
        c914920Zo7.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public C914920Zo7() {
        super("live_eris_setting", "直播eris监控的设置", new C915040ZoJ(), new C915040ZoJ(), true);
    }
}
