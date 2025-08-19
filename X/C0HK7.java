package X;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* renamed from: X.0HK7, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HK7 {
    public static int LIZ;
    public static int LIZIZ;

    public static int LIZ(Context context) {
        int i = LIZIZ;
        if (i != 0) {
            return i;
        }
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

    public static int LIZIZ(Context context) {
        int i = LIZ;
        if (i != 0) {
            return i;
        }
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
        return LIZ;
    }
}
