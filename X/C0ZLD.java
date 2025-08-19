package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0ZLD, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZLD extends SSettingKey<Boolean> {
    public static final C0ZLD LIZ = new C0ZLD();

    /* JADX WARN: Illegal instructions before constructor call */
    public C0ZLD() {
        Boolean bool = Boolean.TRUE;
        super("paused_live_forbid_auto_play", "暂停状态的直播切后台/前台不自动拉流", bool, bool);
    }
}
