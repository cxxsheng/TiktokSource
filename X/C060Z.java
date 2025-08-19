package X;

import com.bytedance.android.live.core.setting.SettingKey;

/* renamed from: X.060Z, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C060Z extends SettingKey<Double> {
    public static final C060Z LIZ = new C060Z();

    /* JADX WARN: Illegal instructions before constructor call */
    public C060Z() {
        Double dValueOf = Double.valueOf(-1.0d);
        super("live_scrollable_angle", "直播内流滑动角度调整", dValueOf, dValueOf);
    }
}
