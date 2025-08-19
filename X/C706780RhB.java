package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;

/* renamed from: X.0RhB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C706780RhB {
    public static int LIZ;

    public static int LIZIZ(Context context) {
        int dimensionPixelSize;
        int i = LIZ;
        if (i != 0) {
            return i;
        }
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            dimensionPixelSize = 0;
        }
        LIZ = dimensionPixelSize;
        return dimensionPixelSize;
    }

    public static int LIZ(Context context) {
        WindowManager windowManager;
        if (context == null) {
            return 0;
        }
        if (context instanceof Activity) {
            windowManager = ((Activity) context).getWindowManager();
        } else {
            windowManager = (WindowManager) context.getSystemService("window");
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (defaultDisplay == null) {
            return 0;
        }
        Point point = new Point();
        defaultDisplay.getSize(point);
        return point.y;
    }
}
