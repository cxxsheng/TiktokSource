package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0BnK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302910BnK extends SSettingKey<Boolean> {
    public static final C302910BnK LIZ = new C302910BnK();

    /* JADX WARN: Illegal instructions before constructor call */
    public C302910BnK() {
        Boolean bool = Boolean.TRUE;
        super("live_widget_callback_leak_fix", "widgetCallback内存泄漏修改", bool, bool);
    }
}
