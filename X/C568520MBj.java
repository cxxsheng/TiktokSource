package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MBj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568520MBj {
    public static final List<String> LIZ = new ArrayList();

    static {
        new ArrayList();
        new Formatter(new StringBuilder(), Locale.getDefault());
        int i = 1;
        while (true) {
            List<String> list = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Filter_0");
            sb.append(i);
            ((ArrayList) list).add(StringBuilderCache.release(sb));
            while (true) {
                i++;
                if (i < 20) {
                    if (i >= 10) {
                        List<String> list2 = LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Filter_");
                        sb2.append(i);
                        ((ArrayList) list2).add(StringBuilderCache.release(sb2));
                    }
                } else {
                    return;
                }
            }
        }
    }

    public static boolean LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (!file.exists() || file.length() <= 0) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.ba.ut.FileUtil", "safclo", "java/io/IOException", ProfileManager.VERSION);
            }
        }
    }

    public static boolean LIZJ(File file, byte[] data) throws Throwable {
        FileOutputStream fileOutputStream;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(file, "file");
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            fileOutputStream.write(data);
            fileOutputStream.flush();
            LIZIZ(fileOutputStream);
            return true;
        } catch (IOException e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.ba.ut.FileUtil", "wrtfi", "java/io/IOException", ProfileManager.VERSION);
            LIZIZ(fileOutputStream2);
            return false;
        } catch (Throwable th2) {
            th = th2;
            LIZIZ(fileOutputStream);
            throw th;
        }
    }
}
