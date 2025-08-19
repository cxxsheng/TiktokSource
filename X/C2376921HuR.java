package X;

import com.android.dx.io.instructions.InstructionCodec;

/* renamed from: X.1HuR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376921HuR extends C1I8N {
    public final int[] LJ;
    public final int[] LJFF;

    @Override // X.C1I8N
    public final int LJIIJ() {
        return 0;
    }

    public C2376921HuR(InstructionCodec instructionCodec, int i, int[] iArr, int[] iArr2) {
        super(instructionCodec, i, 0, 0, 0L);
        if (iArr.length == iArr2.length) {
            this.LJ = iArr;
            this.LJFF = iArr2;
            return;
        }
        throw new IllegalArgumentException("keys/targets length mismatch");
    }
}
