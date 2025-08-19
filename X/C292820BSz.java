package X;

import android.content.res.Resources;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0BSz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292820BSz {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(FragmentActivity fragmentActivity) {
        Object systemService;
        DisplayMetrics displayMetrics;
        WindowManager windowManager;
        if (fragmentActivity == null) {
            return 0;
        }
        try {
            systemService = fragmentActivity.getSystemService("window");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.ut.scr55", "inscrsi", "java/lang/Exception", ProfileManager.VERSION);
        }
        if ((systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            return point.y;
        }
        Resources resources = fragmentActivity.getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            return displayMetrics.heightPixels;
        }
        return 0;
    }
}
