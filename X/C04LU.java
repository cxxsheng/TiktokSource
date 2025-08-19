package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.04LU, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04LU extends SSettingKey<Boolean> {
    public static final C04LU LIZ = new C04LU();

    /* JADX WARN: Illegal instructions before constructor call */
    public C04LU() {
        Boolean bool = Boolean.FALSE;
        super("live_interaction_fragment_hide_event_bind_fix", "解决直播退房时，因为声明周期问题，交互层隐藏不执行问题", bool, bool, true);
    }
}
