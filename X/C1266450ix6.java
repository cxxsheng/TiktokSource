package X;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.0ix6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1266450ix6 extends FilterOutputStream {
    public long a;

    public C1266450ix6(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        this.a++;
        ((FilterOutputStream) this).out.write(i);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        this.a += i2;
        ((FilterOutputStream) this).out.write(bArr, i, i2);
    }
}
