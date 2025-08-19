package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.06BI, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06BI extends SSettingKey<Boolean> {
    public static final C06BI LIZ = new C06BI();

    /* JADX WARN: Illegal instructions before constructor call */
    public C06BI() {
        Boolean bool = Boolean.TRUE;
        super("live_broadcast_enable_toolbar_dot_message", "直播黄点支持消息下发", bool, bool, false);
    }
}
