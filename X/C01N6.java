package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("native_mall_leave_timeout")
/* renamed from: X.01N6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01N6 {
    public static Long LIZ;

    public static long LIZ() {
        if (LIZ == null) {
            LIZ = Long.valueOf(SettingsManager.getInstance().getLongValue("native_mall_leave_timeout", Long.MAX_VALUE));
        }
        Long l = LIZ;
        if (l == null) {
            return Long.MAX_VALUE;
        }
        return l.longValue();
    }
}
