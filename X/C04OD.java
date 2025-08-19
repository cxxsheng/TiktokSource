package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.04OD, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04OD extends SSettingKey<Boolean> {
    public static final C04OD LIZ = new C04OD();

    /* JADX WARN: Illegal instructions before constructor call */
    public C04OD() {
        Boolean bool = Boolean.FALSE;
        super("live_enable_float_window_new_room_set", "直播小窗是否采用非单例Room获取方式", bool, bool);
    }
}
