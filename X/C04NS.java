package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.04NS, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04NS extends SSettingKey<Boolean> {
    public static final C04NS LIZ = new C04NS();

    /* JADX WARN: Illegal instructions before constructor call */
    public C04NS() {
        Boolean bool = Boolean.TRUE;
        super("live_pk_live_play_bg_remove", "PK直播播放页面背景移除", bool, bool, "true:移除", "false:不移除");
    }
}
