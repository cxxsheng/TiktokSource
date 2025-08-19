package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0CO0, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CO0 extends SSettingKey<Boolean> {
    public static final C0CO0 LIZ = new C0CO0();

    /* JADX WARN: Illegal instructions before constructor call */
    public C0CO0() {
        Boolean bool = Boolean.TRUE;
        super("live_pk_guest_stop_forward_opt_enable", "是否支持PK嘉宾侧停止转推逻辑兜底", bool, bool);
    }
}
