package X;

/* renamed from: X.12XH, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12XH extends C12XL {
    public final int LIZIZ;
    public final byte[] LIZJ;
    public int LIZLLL;

    @Override // X.InterfaceC2334201GIl
    public final void LIZ() {
        this.LIZLLL = this.LIZIZ;
    }

    @Override // X.InterfaceC2334201GIl
    public final InterfaceC2334201GIl LIZJ() {
        return new C12XH(this);
    }

    @Override // X.InterfaceC2334201GIl
    public final boolean LIZLLL() {
        if (this.LIZJ.length - this.LIZLLL > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2334201GIl
    public final byte readByte() {
        byte[] bArr = this.LIZJ;
        int i = this.LIZLLL;
        this.LIZLLL = i + 1;
        return bArr[i];
    }

    @Override // X.InterfaceC2334201GIl
    public final void LIZIZ(long j) {
        this.LIZLLL = (int) (this.LIZLLL + j);
    }

    @Override // X.InterfaceC2334201GIl
    public final void skip(long j) {
        this.LIZLLL = (int) (this.LIZLLL + j);
    }

    public C12XH(C12XH c12xh) {
        int i = c12xh.LIZLLL;
        this.LIZIZ = i;
        this.LIZJ = c12xh.LIZJ;
        this.LIZLLL = i;
    }

    public C12XH(byte[] bArr) {
        this.LIZIZ = -1;
        this.LIZJ = bArr;
    }

    @Override // X.InterfaceC2334201GIl
    public final byte[] readByteArray(long j) {
        int i = (int) j;
        byte[] bArr = new byte[i];
        System.arraycopy(this.LIZJ, this.LIZLLL, bArr, 0, i);
        this.LIZLLL += i;
        return bArr;
    }

    @Override // X.InterfaceC2334201GIl
    public final String readUtf8(long j) {
        String str = new String(this.LIZJ, this.LIZLLL, (int) j, C12XL.LIZ);
        this.LIZLLL = (int) (this.LIZLLL + j);
        return str;
    }
}
