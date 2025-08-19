package X;

import java.io.Closeable;
import java.io.File;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.io.FileSystem;

/* renamed from: X.1DUu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2260971DUu implements InterfaceC2232001CHj, Closeable {
    public final DiskLruCache a;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        DiskLruCache diskLruCache = this.a;
        if (diskLruCache != null) {
            diskLruCache.close();
        }
    }

    public C2260971DUu(File file, long j) {
        this.a = DiskLruCache.create(FileSystem.SYSTEM, file, 1, 2, j);
    }
}
