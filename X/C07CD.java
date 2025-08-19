package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.07CD, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07CD extends SSettingKey<Boolean> {
    public static final C07CD LIZ = new C07CD();

    /* JADX WARN: Illegal instructions before constructor call */
    public C07CD() {
        Boolean bool = Boolean.FALSE;
        super("live_toolbar_permission_check_enable", "toolbar组件挂载校验开关", bool, bool, true);
    }
}
