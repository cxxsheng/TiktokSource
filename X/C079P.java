package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.079P, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C079P extends SSettingKey<Boolean> {
    public static final C079P LIZ = new C079P();

    /* JADX WARN: Illegal instructions before constructor call */
    public C079P() {
        Boolean bool = Boolean.TRUE;
        super("live_landscape_log_enable", "横屏日志监控开关", bool, bool);
    }
}
