package X;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.format.Formatter;

/* renamed from: X.0jEq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277450jEq {
    public static String LIZ(Context context) {
        return Formatter.formatFileSize(context, ((ActivityManager) context.getSystemService("activity")).getProcessMemoryInfo(new int[]{Process.myPid()})[0].getTotalPrivateDirty() * 1024);
    }

    public static String LIZIZ(Context context) {
        int memoryClass;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if ((context.getApplicationInfo().flags & 1048576) != 0) {
            memoryClass = activityManager.getLargeMemoryClass();
        } else {
            memoryClass = activityManager.getMemoryClass();
        }
        return Formatter.formatFileSize(context, memoryClass * 1024 * 1024);
    }
}
