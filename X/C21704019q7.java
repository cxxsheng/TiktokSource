package X;

import android.util.Log;
import com.bytedance.lynx.webview.internal.LogExCallback;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.19q7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21704019q7 {
    public static String LIZ;
    public static LogExCallback LIZIZ;
    public static boolean LIZJ;
    public static final ConcurrentLinkedQueue<String> LIZLLL = new ConcurrentLinkedQueue<>();

    public static void LIZ(String str) {
        if (LIZJ) {
            LIZIZ.onLogExd(LIZ, str);
        } else {
            LIZLLL.add(str);
        }
    }

    public static void LIZIZ(String str) {
        if (LIZJ) {
            LIZIZ.onLogExe(LIZ, str);
        } else {
            LIZLLL.add(str);
        }
    }

    public static void LIZLLL(String str) {
        if (LIZJ) {
            LIZIZ.onLogExi(LIZ, str);
        } else {
            LIZLLL.add(str);
        }
    }

    public static void LIZJ(String str, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(' ');
        sb.append(Log.getStackTraceString(th));
        LIZIZ(StringBuilderCache.release(sb));
    }
}
