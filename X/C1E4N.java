package X;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E4N, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E4N {
    public final long LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final byte[] LJ;

    public final boolean LIZ(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
        if (this.LIZIZ) {
            return false;
        }
        byteBuffer.position(0);
        int iRemaining = byteBuffer.remaining();
        if (this.LIZLLL < iRemaining) {
            return false;
        }
        byteBuffer.get(this.LJ, this.LIZJ, iRemaining);
        byteBuffer.position(0);
        this.LIZJ += iRemaining;
        this.LIZLLL -= iRemaining;
        return true;
    }

    public C1E4N(int i, long j) {
        this.LIZ = j;
        this.LIZLLL = i;
        this.LJ = new byte[i];
    }
}
