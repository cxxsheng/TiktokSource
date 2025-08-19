package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* renamed from: X.0Zo6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914910Zo6 extends SettingKey<Boolean> {
    public static final C914910Zo6 LIZ;

    static {
        C914910Zo6 c914910Zo6 = new C914910Zo6();
        LIZ = c914910Zo6;
        c914910Zo6.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C914910Zo6() {
        Boolean bool = Boolean.FALSE;
        super("live_follow_cover_pre_pullstream", "关注天窗首次滑动预拉流优化", bool, bool, "true:使用预拉流", "false:不使用预拉流");
    }
}
