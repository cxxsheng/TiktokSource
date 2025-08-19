package X;

import android.app.AppOpsManager;
import android.content.Context;

/* renamed from: X.0HKL, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HKL {
    public static String LIZIZ(Context context) {
        return context.getOpPackageName();
    }

    public static AppOpsManager LIZJ(Context context) {
        return (AppOpsManager) context.getSystemService(AppOpsManager.class);
    }

    public static int LIZ(AppOpsManager appOpsManager, String str, int i, String str2) {
        if (appOpsManager == null) {
            return 1;
        }
        return appOpsManager.checkOpNoThrow(str, i, str2);
    }
}
