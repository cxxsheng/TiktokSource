package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0HGG, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HGG {
    public static boolean LIZIZ(String str, String str2) throws Throwable {
        boolean zLIZ = false;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                zLIZ = LIZ(new FileInputStream(str), str2);
                return zLIZ;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.fil2", "cop", "java/io/IOException", ProfileManager.VERSION);
            }
        }
        return zLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.InputStream] */
    public static boolean LIZ(InputStream inputStream, String str) throws Throwable {
        ?? fileOutputStream;
        boolean z = false;
        if (inputStream == 0) {
            return false;
        }
        ?? r6 = 0;
        r6 = 0;
        try {
            try {
                fileOutputStream = new FileOutputStream(str);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            r6 = new byte[8192];
            while (true) {
                int i = inputStream.read(r6);
                if (i == -1) {
                    break;
                }
                fileOutputStream.write(r6, 0, i);
            }
            fileOutputStream.flush();
            try {
                inputStream.close();
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.fil2", "cop", "java/io/IOException", ProfileManager.VERSION);
            }
            try {
                fileOutputStream.close();
            } catch (IOException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ut.fil2", "cop", "java/io/IOException", ProfileManager.VERSION);
            }
            z = true;
        } catch (IOException e4) {
            e = e4;
            r6 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.fil2", "cop", "java/io/IOException", ProfileManager.VERSION);
            try {
                inputStream.close();
            } catch (IOException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ut.fil2", "cop", "java/io/IOException", ProfileManager.VERSION);
            }
            if (r6 != 0) {
                try {
                    r6.close();
                    return false;
                } catch (IOException e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.ut.fil2", "cop", "java/io/IOException", ProfileManager.VERSION);
                    return false;
                }
            }
            return z;
        } catch (Throwable th2) {
            th = th2;
            r6 = fileOutputStream;
            try {
                inputStream.close();
            } catch (IOException e7) {
                CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.ut.fil2", "cop", "java/io/IOException", ProfileManager.VERSION);
            }
            if (r6 != 0) {
                try {
                    r6.close();
                    throw th;
                } catch (IOException e8) {
                    CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.ut.fil2", "cop", "java/io/IOException", ProfileManager.VERSION);
                    throw th;
                }
            }
            throw th;
        }
        return z;
    }

    public static boolean LIZJ(Context context, String str, String str2) throws Throwable {
        boolean zLIZ = false;
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                zLIZ = LIZ(context.getAssets().open(str), str2);
                return zLIZ;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.fil2", "copass1fi", "java/io/IOException", ProfileManager.VERSION);
            }
        }
        return zLIZ;
    }
}
