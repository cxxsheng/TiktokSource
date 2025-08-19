package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0meM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1408590meM extends SSettingKey<Boolean> {
    public static final C1408590meM LIZ = new C1408590meM();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1408590meM() {
        Boolean bool = Boolean.TRUE;
        super("live_announce_add_calendar_multi_add_opt_enable", "添加预告日历时，按照 appointment_id 作为 key，端上兜底开关", bool, bool);
    }
}
