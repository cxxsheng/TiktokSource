package X;

import android.view.Display;
import android.view.WindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1BVd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2210101BVd {
    public static WindowManager LIZ;

    public static WindowManager LIZJ() {
        if (LIZ == null) {
            LIZ = (WindowManager) AppContextManager.INSTANCE.getApplicationContext().getSystemService("window");
        }
        return LIZ;
    }

    public static int LIZ() {
        Display defaultDisplay;
        try {
            WindowManager windowManagerLIZJ = LIZJ();
            if (windowManagerLIZJ != null && (defaultDisplay = windowManagerLIZJ.getDefaultDisplay()) != null) {
                int height = defaultDisplay.getHeight();
                if (height > 0) {
                    return height;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.uti.hom14", "gscrhebwiman", "java/lang/Throwable", ProfileManager.VERSION);
            C790970Utg.LIZIZ.LIZIZ("HomeScreenUtil", "getScreenHeightByWindowManager catch error", th);
        }
        return UIUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static int LIZIZ() {
        Display defaultDisplay;
        try {
            WindowManager windowManagerLIZJ = LIZJ();
            if (windowManagerLIZJ != null && (defaultDisplay = windowManagerLIZJ.getDefaultDisplay()) != null) {
                int width = defaultDisplay.getWidth();
                if (width > 0) {
                    return width;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.uti.hom14", "gscrwid1bwiman", "java/lang/Throwable", ProfileManager.VERSION);
            C790970Utg.LIZIZ.LIZIZ("HomeScreenUtil", "getScreenWidthByWindowManager catch error", th);
        }
        return UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
    }
}
