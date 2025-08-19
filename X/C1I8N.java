package X;

import com.android.dex.DexException;
import com.android.dx.io.instructions.InstructionCodec;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1I8N, reason: invalid class name */
/* loaded from: classes49.dex */
public abstract class C1I8N {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;

    public int LIZ() {
        return 0;
    }

    public int LIZJ() {
        return 0;
    }

    public int LJ() {
        return 0;
    }

    public int LJFF() {
        return 0;
    }

    public int LJI() {
        return 0;
    }

    public abstract int LJIIJ();

    public short LJIIIZ() {
        throw new IllegalStateException(getClass().toString());
    }

    public final short LIZIZ() {
        int iLIZ = LIZ();
        if (((-65536) & iLIZ) == 0) {
            return (short) iLIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Register A out of range: ");
        sb.append(C2374501HqX.LJFF(iLIZ));
        throw new DexException(StringBuilderCache.release(sb));
    }

    public final short LIZLLL() {
        int iLIZJ = LIZJ();
        if (((-65536) & iLIZJ) == 0) {
            return (short) iLIZJ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Register B out of range: ");
        sb.append(C2374501HqX.LJFF(iLIZJ));
        throw new DexException(StringBuilderCache.release(sb));
    }

    public final int LJII() {
        long j = this.LIZLLL;
        if (j == ((byte) j)) {
            return ((int) j) & 255;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Literal out of range: ");
        sb.append(C2374501HqX.LJFF(this.LIZLLL));
        throw new DexException(StringBuilderCache.release(sb));
    }

    public final short LJIIIIZZ() {
        long j = this.LIZLLL;
        if (j == ((short) j)) {
            return (short) j;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Literal out of range: ");
        sb.append(C2374501HqX.LJFF(this.LIZLLL));
        throw new DexException(StringBuilderCache.release(sb));
    }

    public final short LJIIJJI(int i) {
        int i2 = this.LIZJ - i;
        short s = (short) i2;
        if (i2 == s) {
            return s;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Target out of range: ");
        sb.append(C2374501HqX.LIZ(i2));
        throw new DexException(StringBuilderCache.release(sb));
    }

    public C1I8N(InstructionCodec instructionCodec, int i, int i2, int i3, long j) {
        if (instructionCodec != null) {
            if (C2373471Hos.LIZ(i)) {
                this.LIZ = i;
                this.LIZIZ = i2;
                this.LIZJ = i3;
                this.LIZLLL = j;
                return;
            }
            throw new IllegalArgumentException("invalid opcode");
        }
        throw new NullPointerException("format == null");
    }
}
