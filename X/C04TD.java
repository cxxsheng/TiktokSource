package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.04TD, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04TD extends SSettingKey<Boolean> {
    public static final C04TD LIZ = new C04TD();

    /* JADX WARN: Illegal instructions before constructor call */
    public C04TD() {
        Boolean bool = Boolean.FALSE;
        super("live_detail_pre_enter_room", "混滑场景预请求", bool, bool, "true:使用预请求", "false:不使用预请求");
    }
}
