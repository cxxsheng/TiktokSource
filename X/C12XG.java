package X;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.12XG, reason: invalid class name */
/* loaded from: classes35.dex */
public class C12XG<T extends InputStream> extends C12XL {
    public final byte[] LIZIZ = new byte[256];
    public final T LIZJ;
    public final int LIZLLL;
    public int LJ;

    @Override // X.InterfaceC2334201GIl
    public void LIZ() {
        throw new UnsupportedOperationException("reread not supported");
    }

    @Override // X.InterfaceC2334201GIl
    public InterfaceC2334201GIl LIZJ() {
        throw new UnsupportedOperationException("buffered not supported");
    }

    @Override // X.InterfaceC2334201GIl
    public final boolean LIZLLL() {
        if (this.LIZLLL - this.LJ > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2334201GIl
    public final byte readByte() {
        this.LJ++;
        return (byte) this.LIZJ.read();
    }

    @Override // X.InterfaceC2334201GIl
    public final void LIZIZ(long j) throws IOException {
        this.LJ = (int) (this.LJ + j);
        this.LIZJ.skip(j);
    }

    @Override // X.InterfaceC2334201GIl
    public final byte[] readByteArray(long j) throws IOException {
        this.LJ = (int) (this.LJ + j);
        byte[] bArr = new byte[(int) j];
        this.LIZJ.read(bArr);
        return bArr;
    }

    @Override // X.InterfaceC2334201GIl
    public final void skip(long j) throws IOException {
        this.LJ = (int) (this.LJ + j);
        this.LIZJ.skip(j);
    }

    @Override // X.InterfaceC2334201GIl
    public final String readUtf8(long j) throws IOException {
        byte[] bArr;
        this.LJ = (int) (this.LJ + j);
        int i = (int) j;
        if (j > 256) {
            bArr = new byte[i];
            this.LIZJ.read(bArr, 0, i);
        } else {
            this.LIZJ.read(this.LIZIZ, 0, i);
            bArr = this.LIZIZ;
        }
        return new String(bArr, 0, i, C12XL.LIZ);
    }

    public C12XG(T t2, int i, int i2) {
        this.LIZJ = t2;
        this.LJ = i;
        this.LIZLLL = i2;
    }
}
