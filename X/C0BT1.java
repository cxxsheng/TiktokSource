package X;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;

/* renamed from: X.0BT1, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BT1 {
    public static int LIZ() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            if (defaultDisplay == null) {
                return applicationContext.getResources().getDisplayMetrics().widthPixels;
            }
            Point point = new Point();
            defaultDisplay.getSize(point);
            return point.x;
        }
        return applicationContext.getResources().getDisplayMetrics().widthPixels;
    }
}
