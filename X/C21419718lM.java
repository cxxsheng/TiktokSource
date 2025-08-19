package X;

import android.content.Context;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18lM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21419718lM {
    public static C21419818lN LIZ;
    public static InterfaceC21419918lO LIZIZ;
    public static int LIZJ;

    public static int LIZ(Context context) {
        try {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            if (defaultDisplay != null) {
                return defaultDisplay.getRotation();
            }
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.bub.uti.scr50", "gscrrot", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("ScreenOrientationUtil", e.toString());
            EnsureManager.ensureNotReachHere(e, "ScreenOrientationUtil");
            return 0;
        }
    }
}
