package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.075P, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C075P extends SSettingKey<Boolean> {
    public static final C075P LIZ = new C075P();

    /* JADX WARN: Illegal instructions before constructor call */
    public C075P() {
        Boolean bool = Boolean.FALSE;
        super("live_cast_screen_log_fetch_url_enable", "是否上报投屏fetchUrl埋点", bool, bool);
    }
}
