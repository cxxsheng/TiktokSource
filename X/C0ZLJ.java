package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0ZLJ, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZLJ extends SSettingKey<Boolean> {
    public static final C0ZLJ LIZ = new C0ZLJ();

    /* JADX WARN: Illegal instructions before constructor call */
    public C0ZLJ() {
        Boolean bool = Boolean.TRUE;
        super("live_enter_audio_room_first_frame_event_fallback", "语音场景进房首帧未上报兜底开关", bool, bool);
    }
}
