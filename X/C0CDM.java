package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0CDM, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CDM extends SSettingKey<Boolean> {
    public static final C0CDM LIZ = new C0CDM();

    /* JADX WARN: Illegal instructions before constructor call */
    public C0CDM() {
        Boolean bool = Boolean.TRUE;
        super("live_real_time_chorus_concert_first_frame_notify", "实时合唱演唱会首帧渲染回调", bool, bool);
    }
}
