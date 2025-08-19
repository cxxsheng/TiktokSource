package X;

import android.app.AppOpsManager;
import android.content.Context;

/* renamed from: X.0HKI, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HKI {
    public static String LIZLLL(String str) {
        return AppOpsManager.permissionToOp(str);
    }

    public static <T> T LIZ(Context context, Class<T> cls) {
        return (T) context.getSystemService(cls);
    }

    public static int LIZIZ(AppOpsManager appOpsManager, String str, String str2) {
        return appOpsManager.noteProxyOp(str, str2);
    }

    public static int LIZJ(AppOpsManager appOpsManager, String str, String str2) {
        return appOpsManager.noteProxyOpNoThrow(str, str2);
    }
}
