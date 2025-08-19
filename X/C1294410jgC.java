package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* renamed from: X.0jgC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294410jgC {
    public static final Charset LIZ = Charset.forName("US-ASCII");
    public static final Charset LIZIZ = Charset.forName("UTF-8");

    public static void LIZ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.netx.ca.dis4.lru.uti4", "cloqui1", "java/lang/RuntimeException", ProfileManager.VERSION);
                throw e;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.bas.netx.ca.dis4.lru.uti4", "cloqui1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZIZ(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    LIZIZ(file2);
                }
                if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failed to delete file: ");
                    sb.append(file2);
                    throw new IOException(StringBuilderCache.release(sb));
                }
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("not a readable directory: ");
        sb2.append(file);
        throw new IOException(StringBuilderCache.release(sb2));
    }
}
