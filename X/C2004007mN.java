package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("follow_red_point_mob")
/* renamed from: X.07mN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2004007mN {
    public static final boolean LIZ;

    static {
        C1988707ju c1988707ju = new C1988707ju(true, false);
        C1988707ju c1988707ju2 = (C1988707ju) SettingsManager.getInstance().getValueSafely("follow_red_point_mob", C1988707ju.class, c1988707ju);
        if (c1988707ju2 != null) {
            c1988707ju = c1988707ju2;
        }
        LIZ = c1988707ju.LIZ();
    }
}
