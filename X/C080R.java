package X;

import com.bytedance.android.live.core.setting.SettingKey;

/* renamed from: X.080R, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C080R extends SettingKey<Boolean> {
    public static final C080R LIZ = new C080R();

    /* JADX WARN: Illegal instructions before constructor call */
    public C080R() {
        Boolean bool = Boolean.TRUE;
        super("live_player_stall_counter_enable", "stall 计数开关", bool, bool);
    }
}
