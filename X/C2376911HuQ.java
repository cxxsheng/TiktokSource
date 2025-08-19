package X;

import com.android.dx.io.instructions.InstructionCodec;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HuQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376911HuQ extends C1I8N {
    public final int LJ;
    public final int[] LJFF;

    @Override // X.C1I8N
    public final short LJIIIZ() {
        return (short) this.LJ;
    }

    @Override // X.C1I8N
    public final int LJIIJ() {
        return this.LJFF.length;
    }

    @Override // X.C1I8N
    public final int LJ() {
        int[] iArr = this.LJFF;
        if (iArr.length <= 0) {
            return 0;
        }
        return iArr[0];
    }

    @Override // X.C1I8N
    public final int LJFF() {
        int[] iArr = this.LJFF;
        if (iArr.length > 1) {
            return iArr[1];
        }
        return 0;
    }

    @Override // X.C1I8N
    public final int LJI() {
        int[] iArr = this.LJFF;
        if (iArr.length > 2) {
            return iArr[2];
        }
        return 0;
    }

    public C2376911HuQ(InstructionCodec instructionCodec, int i, int i2, int i3, int[] iArr) {
        super(instructionCodec, i, i2, 0, 0L);
        if (i3 == ((short) i3)) {
            this.LJ = i3;
            this.LJFF = iArr;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("protoIndex doesn't fit in a short: ");
            sb.append(i3);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
