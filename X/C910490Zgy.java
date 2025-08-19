package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* renamed from: X.0Zgy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910490Zgy extends SSettingKey<Boolean> {
    public static final C910490Zgy LIZ;

    static {
        C910490Zgy c910490Zgy = new C910490Zgy();
        LIZ = c910490Zgy;
        c910490Zgy.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C910490Zgy() {
        Boolean bool = Boolean.FALSE;
        super("enable_multi_player", "是否开启多播放器", bool, bool);
    }
}
