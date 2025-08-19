package X;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* renamed from: X.0BV7, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BV7 {
    public static int LIZ;
    public static int LIZIZ;

    public static int LIZ(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            Point point = new Point();
            windowManager.getDefaultDisplay().getSize(point);
            LIZ = point.x;
            LIZIZ = point.y;
        }
        if (LIZ == 0 || LIZIZ == 0) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            LIZ = displayMetrics.widthPixels;
            LIZIZ = displayMetrics.heightPixels;
        }
        return LIZIZ;
    }
}
