package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* renamed from: X.0jg6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294350jg6 {
    public static final Charset LIZ = Charset.forName("US-ASCII");
    public static final char[] LIZIZ;
    public static final char[] LIZJ;

    static {
        Charset.forName("UTF-8");
        LIZIZ = new char[64];
        LIZJ = "0123456789abcdef".toCharArray();
    }

    public static void LIZ(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    LIZ(file2);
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
