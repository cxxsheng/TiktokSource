package X;

import com.bytedance.android.live.core.setting.SettingKey;

/* renamed from: X.081K, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C081K extends SettingKey<Boolean> {
    public static final C081K LIZ = new C081K();

    /* JADX WARN: Illegal instructions before constructor call */
    public C081K() {
        Boolean bool = Boolean.TRUE;
        super("live_exp_degrade_log", "是否上报体验框架中的降级TEA 埋点", bool, bool);
    }
}
