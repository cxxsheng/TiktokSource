package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.017U, reason: invalid class name */
/* loaded from: classes.dex */
public final class C017U {
    public static final boolean LIZ(String str) {
        boolean zContains = false;
        if (str != null && str.length() != 0) {
            try {
                String[] strArr = (String[]) SettingsManager.getInstance().getValueSafely("activity_show_photo_live_tab", String[].class, null);
                if (strArr != null) {
                    zContains = ArraysKt___ArraysKt.contains(strArr, str);
                    return zContains;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.act.act63", "s", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return zContains;
    }
}
