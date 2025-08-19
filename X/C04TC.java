package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.04TC, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04TC extends SSettingKey<Boolean> {
    public static final C04TC LIZ = new C04TC();

    /* JADX WARN: Illegal instructions before constructor call */
    public C04TC() {
        Boolean bool = Boolean.FALSE;
        super("live_detail_enable_multi_player", "混滑场景多播放器", bool, bool, "true:支持多播放器", "false:不支持多播放器");
    }
}
