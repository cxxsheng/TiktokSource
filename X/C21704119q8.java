package X;

import android.util.Log;
import com.bytedance.lynx.webview.internal.LogExCallback;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.Thread;

/* renamed from: X.19q8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21704119q8 implements Thread.UncaughtExceptionHandler {
    public static void LIZ(String... strArr) {
        String strLJ = LJ(strArr);
        if (!C21704219q9.LIZIZ()) {
            C21704219q9.LIZ(2, strLJ);
        }
    }

    public static void LIZJ(Throwable th) {
        LIZLLL(Log.getStackTraceString(th));
    }

    public static void LIZIZ(String... strArr) {
        String strLJ = LJ(strArr);
        if (C21704219q9.LIZIZ()) {
            LogExCallback logExCallback = C21704219q9.LIZIZ;
            if (logExCallback != null) {
                logExCallback.onLogExe("LYNX_TT_WEBVIEW", strLJ);
                return;
            }
            return;
        }
        C21704219q9.LIZ(4, strLJ);
    }

    public static void LIZLLL(String... strArr) {
        String strLJ = LJ(strArr);
        if (C21704219q9.LIZIZ()) {
            LogExCallback logExCallback = C21704219q9.LIZIZ;
            if (logExCallback != null) {
                logExCallback.onLogExi("LYNX_TT_WEBVIEW", strLJ);
                return;
            }
            return;
        }
        C21704219q9.LIZ(3, strLJ);
    }

    public static String LJ(String... strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(" ");
            sb.append(StringBuilderCache.release(sb2));
        }
        return sb.toString();
    }
}
