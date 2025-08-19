package X;

import android.content.Context;
import android.graphics.Point;
import android.view.WindowManager;

/* renamed from: X.0BSH, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BSH {
    public static int LIZ(Context context) {
        WindowManager windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
        if (windowManager == null) {
            return -1;
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getRealSize(point);
        return point.y;
    }

    public static int LIZIZ(Context context) {
        WindowManager windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
        if (windowManager == null) {
            return -1;
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getRealSize(point);
        return point.x;
    }
}
