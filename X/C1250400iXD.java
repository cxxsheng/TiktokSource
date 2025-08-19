package X;

import java.nio.ByteBuffer;

/* renamed from: X.0iXD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250400iXD extends C1296300jjF {
    public int LIZJ;

    public C1250400iXD() {
        super((ByteBuffer) null, 1);
    }

    @Override // X.C1296300jjF
    public final void LIZLLL(boolean z) {
        this.LIZJ++;
    }

    @Override // X.C1296300jjF
    public final void LJ(byte b) {
        this.LIZJ++;
    }

    @Override // X.C1296300jjF
    public final void LJI(int i) {
        this.LIZJ += 4;
    }

    @Override // X.C1296300jjF
    public final void LJIIIIZZ(long j) {
        this.LIZJ += 8;
    }

    @Override // X.C1296300jjF
    public final void LJFF(byte[] bArr) {
        this.LIZJ += bArr.length + 2;
    }

    @Override // X.C1296300jjF
    public final void LJII(int[] iArr) {
        this.LIZJ += (iArr.length * 4) + 2;
    }

    @Override // X.C1296300jjF
    public final void LJIIIZ(String str) {
        this.LIZJ += str.length() + 2;
    }

    @Override // X.C1296300jjF
    public final void LJIIJ(String[] strArr) {
        int i = this.LIZJ;
        int length = 0;
        for (String str : strArr) {
            length += str.length() + 2;
        }
        this.LIZJ = i + 2 + length;
    }
}
