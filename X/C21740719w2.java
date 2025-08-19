package X;

import java.io.FilterOutputStream;
import java.io.IOException;

/* renamed from: X.19w2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21740719w2 extends FilterOutputStream {
    public long a;

    public C21740719w2(C21714619rp c21714619rp) {
        super(c21714619rp);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        this.a++;
        ((FilterOutputStream) this).out.write(i);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        this.a += bArr.length;
        ((FilterOutputStream) this).out.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        this.a += i2;
        ((FilterOutputStream) this).out.write(bArr, i, i2);
    }
}
