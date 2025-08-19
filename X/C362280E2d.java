package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0E2d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C362280E2d {
    public static final /* synthetic */ int LIZ = 0;

    public static C362290E2e LIZ(Context context) {
        int i;
        int i2;
        WindowManager windowManager;
        DisplayMetrics displayMetrics;
        int i3 = 0;
        try {
            Object systemService = context.getSystemService("window");
            if (!(systemService instanceof WindowManager)) {
                systemService = null;
            }
            windowManager = (WindowManager) systemService;
        } catch (Exception e) {
            e = e;
            i = 0;
        }
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            if (defaultDisplay != null) {
                defaultDisplay.getRealSize(point);
            }
            int i4 = point.x;
            if (i4 > 0 && (i2 = point.y) > 0) {
                i3 = i4;
            }
            return new C362290E2e(i3, i2);
        }
        Resources resources = context.getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            i = displayMetrics.widthPixels;
            try {
                i3 = displayMetrics.heightPixels;
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.a.e.y.com.ut.YataScreenUtils", "gscrsi", "java/lang/Exception", ProfileManager.VERSION);
                YaTaLog.INSTANCE.getClass();
                YaTaLog.LJ("YataScreenUtils", "getScreenSize crash", e);
                i2 = i3;
                i3 = i;
                return new C362290E2e(i3, i2);
            }
            i2 = i3;
            i3 = i;
            return new C362290E2e(i3, i2);
        }
        i2 = 0;
        return new C362290E2e(i3, i2);
    }
}
