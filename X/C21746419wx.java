package X;

import java.io.File;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: X.19wx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21746419wx extends AbstractC21746619wz {
    public final AbstractC21746619wz a;
    public final long b;
    public final long c;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // X.AbstractC21746619wz
    public final long LIZIZ() {
        return this.c - this.b;
    }

    @Override // X.AbstractC21746619wz
    public final ByteBuffer LIZ() {
        AbstractC21746619wz abstractC21746619wz = this.a;
        if (abstractC21746619wz instanceof C21746319ww) {
            File file = ((AbstractC21746219wv) abstractC21746619wz).a;
            long j = this.b;
            return C21744719wg.LIZJ(file, j, this.c - j);
        }
        ByteBuffer byteBufferLIZ = abstractC21746619wz.LIZ();
        if (byteBufferLIZ != null) {
            long j2 = this.c;
            if (j2 < 2147483647L && this.b < 2147483647L) {
                byteBufferLIZ.limit((int) j2);
                byteBufferLIZ.position((int) this.b);
                return byteBufferLIZ.slice();
            }
            return null;
        }
        return null;
    }

    public final long LJFF(long j) {
        if (j < 0) {
            return 0L;
        }
        return Math.min(j, this.a.LIZIZ());
    }

    @Override // X.AbstractC21746619wz
    public final InputStream LIZLLL(long j, long j2) {
        long jLJFF = LJFF(this.b + j);
        return this.a.LIZLLL(jLJFF, LJFF(j2 + jLJFF) - jLJFF);
    }

    @Override // X.AbstractC21746619wz
    public final C21746419wx LJ(long j, long j2) {
        long jLJFF = LJFF(this.b + j);
        return new C21746419wx(this.a, jLJFF, LJFF(j2 + jLJFF) - jLJFF);
    }

    public C21746419wx(AbstractC21746619wz abstractC21746619wz, long j, long j2) {
        this.a = abstractC21746619wz;
        long jLJFF = LJFF(j);
        this.b = jLJFF;
        this.c = LJFF(jLJFF + j2);
    }
}
