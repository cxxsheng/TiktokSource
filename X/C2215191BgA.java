package X;

import android.app.Application;
import android.os.Build;
import java.util.IllegalFormatException;

/* renamed from: X.1BgA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215191BgA {
    public static void LIZ(String str) {
        String processName;
        if (Build.VERSION.SDK_INT < 28 || (processName = Application.getProcessName()) == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(processName.substring(processName.lastIndexOf(".") + 1));
        sb.append("_");
    }

    public static void LIZIZ(String str, String str2, Object... objArr) {
        try {
            String.format(str2, objArr);
            LIZ(str);
        } catch (IllegalFormatException unused) {
        }
    }

    public static void LIZJ(String str, String str2, Object... objArr) {
        try {
            String.format(str2, objArr);
            LIZ(str);
        } catch (IllegalFormatException unused) {
        }
    }
}
