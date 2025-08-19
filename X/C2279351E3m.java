package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E3m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279351E3m {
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
        if (this.LIZLLL >= iRemaining) {
            byteBuffer.get(this.LJ, this.LIZJ, iRemaining);
            byteBuffer.position(0);
            this.LIZJ += iRemaining;
            this.LIZLLL -= iRemaining;
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed to buffer ");
        sb.append(iRemaining);
        sb.append(" bytes. curSize=");
        sb.append(this.LIZJ);
        sb.append(" remaining=");
        sb.append(this.LIZLLL);
        C1950207dh.LIZ(StringBuilderCache.release(sb));
        return false;
    }

    public C2279351E3m(int i, long j) {
        this.LIZ = j;
        this.LIZLLL = i;
        this.LJ = new byte[i];
    }
}
