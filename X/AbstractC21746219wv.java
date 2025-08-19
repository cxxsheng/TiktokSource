package X;

import com.GlobalProxyLancet;
import java.io.File;

/* renamed from: X.19wv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC21746219wv extends AbstractC21746619wz {
    public final File a;
    public final long b;
    public final boolean c;

    @Override // X.AbstractC21746619wz
    public final long LIZIZ() {
        return this.b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        File file;
        if (this.c && (file = this.a) != null && file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public AbstractC21746219wv(File file, boolean z) {
        this.a = file;
        this.b = file.length();
        this.c = z;
    }
}
