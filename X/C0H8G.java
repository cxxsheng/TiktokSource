package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* renamed from: X.0H8G, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H8G {
    public static String LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return LIZ(new File(str));
    }

    public static String LIZ(File file) throws IOException {
        String line;
        try {
            if (file.exists() && file.canRead()) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                    try {
                        line = bufferedReader.readLine();
                        try {
                            bufferedReader.close();
                            return line;
                        } catch (IOException e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.b.ja.exp2.met5.ut.FileUtils", "readLineFromFile", "java/io/IOException", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("read file=");
                            sb.append(file);
                            sb.append(" failed! error=");
                            sb.append(e.getMessage());
                            C1261240ioh.LIZIZ(StringBuilderCache.release(sb), new Object[0]);
                            return line;
                        }
                    } finally {
                        th = th;
                    }
                } catch (IOException e2) {
                    e = e2;
                    line = null;
                }
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ja.exp2.met5.ut.FileUtils", "readLineFromFile", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("read file=");
            sb2.append(file);
            sb2.append(" failed! error=");
            sb2.append(e3.getMessage());
            C1261240ioh.LIZIZ(StringBuilderCache.release(sb2), new Object[0]);
        }
        return null;
    }
}
