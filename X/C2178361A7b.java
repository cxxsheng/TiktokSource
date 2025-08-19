package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;

/* renamed from: X.1A7b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C2178361A7b implements InterfaceC2178591A7y {
    public final void LIZ(File file) throws IOException {
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file) && file.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed to delete ");
            sb.append(file);
            throw new IOException(StringBuilderCache.release(sb));
        }
    }

    public final void LIZIZ(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    LIZIZ(file2);
                }
                if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failed to delete ");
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

    public final void LIZJ(File file, File file2) throws IOException {
        LIZ(file2);
        if (file.renameTo(file2)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed to rename ");
        sb.append(file);
        sb.append(" to ");
        sb.append(file2);
        throw new IOException(StringBuilderCache.release(sb));
    }
}
