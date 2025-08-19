package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0HL2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HL2 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(File file) throws IOException {
        BufferedReader bufferedReader = null;
        if (!file.exists()) {
            return null;
        }
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
            try {
                StringBuilder sb = new StringBuilder();
                new Ref.ObjectRef();
                while (true) {
                    String line = bufferedReader2.readLine();
                    if (line != null) {
                        sb.append(line);
                        sb.append('\n');
                    } else {
                        String string = sb.toString();
                        C0HL3.LIZ(bufferedReader2);
                        return string;
                    }
                }
            } catch (Throwable th) {
                th = th;
                bufferedReader = bufferedReader2;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.ut.FileUtils", "readTextFromFile", "java/lang/Throwable", ProfileManager.VERSION);
                    Logger.LIZJ.LIZ(th);
                    return "";
                } finally {
                    C0HL3.LIZ(bufferedReader);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void LIZIZ(File file, String str) throws IOException {
        BufferedWriter bufferedWriter;
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        try {
            try {
                if (!file.exists()) {
                    file.getParentFile().mkdirs();
                    if (!file.createNewFile()) {
                        return;
                    }
                }
                bufferedWriter = new BufferedWriter(new FileWriter(file));
                try {
                    bufferedWriter.write(str, 0, str.length());
                    bufferedWriter.flush();
                    bufferedWriter.close();
                    Logger logger = Logger.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("writeTextToFile, outputFile: ");
                    sb.append(file);
                    logger.i("FileUtils", StringBuilderCache.release(sb));
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.ut.FileUtils", "writeTextToFile", "java/lang/Throwable", ProfileManager.VERSION);
                        Logger.LIZJ.LIZ(th);
                    } finally {
                        C0HL3.LIZ(bufferedWriter);
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.route_monitor.ut.FileUtils", "createFileIfNotExists", "java/lang/Throwable", ProfileManager.VERSION);
                Logger logger2 = Logger.LIZJ;
                String message = th2.getMessage();
                if (message != null) {
                    str2 = message;
                }
                logger2.e("FileUtils", str2, th2);
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter = null;
        }
    }
}
