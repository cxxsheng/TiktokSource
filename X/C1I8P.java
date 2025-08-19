package X;

import com.android.dx.io.instructions.InstructionCodec;

/* renamed from: X.1I8P, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I8P extends C1I8N {
    public final int LJ;
    public final int LJFF;

    @Override // X.C1I8N
    public final int LJIIJ() {
        return 2;
    }

    @Override // X.C1I8N
    public final int LIZ() {
        return this.LJ;
    }

    @Override // X.C1I8N
    public final int LIZJ() {
        return this.LJFF;
    }

    public C1I8P(InstructionCodec instructionCodec, int i, int i2, int i3, long j, int i4, int i5) {
        super(instructionCodec, i, i2, i3, j);
        this.LJ = i4;
        this.LJFF = i5;
    }
}
