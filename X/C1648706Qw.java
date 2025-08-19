package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.06Qw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1648706Qw extends SSettingKey<Boolean> {
    public static final C1648706Qw LIZ = new C1648706Qw();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1648706Qw() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_cast_first_frame_observe", "投屏一级入口对视频首帧进行监听", bool, bool, true);
    }
}
