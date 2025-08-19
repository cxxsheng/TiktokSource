package X;

import java.io.Closeable;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: X.19wz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC21746619wz implements Closeable {
    public abstract ByteBuffer LIZ();

    public abstract long LIZIZ();

    public abstract InputStream LIZLLL(long j, long j2);

    public final synchronized InputStream LIZJ() {
        return LIZLLL(0L, LIZIZ());
    }

    public C21746419wx LJ(long j, long j2) {
        return new C21746419wx(this, j, Math.min(j2, LIZIZ()));
    }
}
