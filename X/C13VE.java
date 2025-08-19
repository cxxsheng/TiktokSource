package X;

import com.ss.android.ugc.aweme.video.preload.VideoCachePreloader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import org.json.JSONObject;

/* renamed from: X.13VE, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13VE {
    public static C13V8 LIZ;
    public static boolean LIZIZ;

    public static String LIZLLL(Throwable th) {
        if (th == null) {
            return "";
        }
        Throwable cause = th;
        while (!(cause instanceof UnknownHostException)) {
            cause = cause.getCause();
            if (cause == null) {
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                th.printStackTrace(printWriter);
                printWriter.flush();
                return stringWriter.toString();
            }
        }
        return "UnknownHostException";
    }

    public static void LIZ(String str, String str2) {
        LIZIZ(str, str2, null);
    }

    public static void LIZIZ(String str, String str2, String str3) {
        C13V8 c13v8 = LIZ;
        if (c13v8 != null && LIZIZ) {
            C20059413Tx.LIZIZ().isDebug();
            ((C13V3) c13v8).LIZ.getClass();
            JSONObject jSONObjectLJIIZILJ = VideoCachePreloader.LJIIZILJ(str, str2, str3);
            if (jSONObjectLJIIZILJ != null) {
                C20059413Tx.LIZ().d("VideoCache", jSONObjectLJIIZILJ);
            }
        }
    }

    public static void LIZJ(String str, String str2, String str3) {
        C13V8 c13v8 = LIZ;
        if (c13v8 != null && LIZIZ) {
            C20059413Tx.LIZIZ().isDebug();
            ((C13V3) c13v8).LIZ.getClass();
            JSONObject jSONObjectLJIIZILJ = VideoCachePreloader.LJIIZILJ(str, str2, str3);
            if (jSONObjectLJIIZILJ != null) {
                C20059413Tx.LIZ().e("VideoCache", jSONObjectLJIIZILJ);
            }
        }
    }

    public static void LJ(String str, String str2, String str3) {
        C13V8 c13v8 = LIZ;
        if (c13v8 != null && LIZIZ) {
            C20059413Tx.LIZIZ().isDebug();
            ((C13V3) c13v8).LIZ.getClass();
            JSONObject jSONObjectLJIIZILJ = VideoCachePreloader.LJIIZILJ(str, str2, str3);
            if (jSONObjectLJIIZILJ != null) {
                C20059413Tx.LIZ().i("VideoCache", jSONObjectLJIIZILJ);
            }
        }
    }

    public static void LJFF(String str, String str2, String str3) {
        C13V8 c13v8 = LIZ;
        if (c13v8 != null && LIZIZ) {
            C20059413Tx.LIZIZ().isDebug();
            ((C13V3) c13v8).LIZ.getClass();
            JSONObject jSONObjectLJIIZILJ = VideoCachePreloader.LJIIZILJ(str, str2, str3);
            if (jSONObjectLJIIZILJ != null) {
                C20059413Tx.LIZ().w("VideoCache", jSONObjectLJIIZILJ);
            }
        }
    }
}
