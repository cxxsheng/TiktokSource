package X;

import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0iYx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251480iYx {
    public static boolean LIZ(Application application) {
        try {
            if ((application.getApplicationInfo().flags & 2) == 0) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.morpheus.mir.uti.AppStateUtils", "isapkinde", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
