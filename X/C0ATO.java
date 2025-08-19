package X;

import com.bytedance.android.live.core.setting.SettingKey;

/* renamed from: X.0ATO, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ATO extends SettingKey<Boolean> {
    public static final C0ATO LIZ = new C0ATO();

    /* JADX WARN: Illegal instructions before constructor call */
    public C0ATO() {
        Boolean bool = Boolean.TRUE;
        super("live_announcement_room_intro_in_audience", "看播侧进入直播间是否展示预告介绍的端上兜底开关", bool, bool);
    }
}
