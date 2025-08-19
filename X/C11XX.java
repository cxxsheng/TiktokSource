package X;

import android.content.Context;
import android.provider.Settings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11XX, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11XX {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context) {
        boolean zCanDrawOverlays = false;
        if (context == null) {
            return false;
        }
        try {
            zCanDrawOverlays = Settings.canDrawOverlays(context);
            return zCanDrawOverlays;
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.pip.ut.ofl", "haove1pe", "java/lang/RuntimeException", ProfileManager.VERSION);
            return zCanDrawOverlays;
        }
    }
}
