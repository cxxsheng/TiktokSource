package X;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lzB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383060lzB extends FilterOutputStream {
    public final Cipher a;
    public final byte[] b;
    public boolean c;

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        ((FilterOutputStream) this).out.flush();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.c) {
            return;
        }
        this.c = true;
        ((FilterOutputStream) this).out.flush();
        ((FilterOutputStream) this).out.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] b) throws BadPaddingException, IllegalBlockSizeException, IOException {
        Intrinsics.checkNotNullParameter(b, "b");
        write(b, 0, b.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws BadPaddingException, IllegalBlockSizeException, IOException {
        byte[] bArr = this.b;
        bArr[0] = (byte) i;
        byte[] bArrDoFinal = this.a.doFinal(bArr, 0, 1);
        if (bArrDoFinal != null) {
            OutputStream out = ((FilterOutputStream) this).out;
            Intrinsics.checkNotNullExpressionValue(out, "out");
            C1383070lzC.LIZJ(out, bArrDoFinal.length);
            ((FilterOutputStream) this).out.write(bArrDoFinal);
            flush();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1383060lzB(OutputStream os, Cipher cipher) {
        super(os);
        Intrinsics.checkNotNullParameter(os, "os");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.a = cipher;
        this.b = new byte[1];
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] b, int i, int i2) throws BadPaddingException, IllegalBlockSizeException, IOException {
        Intrinsics.checkNotNullParameter(b, "b");
        byte[] bArrDoFinal = this.a.doFinal(b, i, i2);
        if (bArrDoFinal != null) {
            OutputStream out = ((FilterOutputStream) this).out;
            Intrinsics.checkNotNullExpressionValue(out, "out");
            C1383070lzC.LIZJ(out, bArrDoFinal.length);
            ((FilterOutputStream) this).out.write(bArrDoFinal);
            flush();
        }
    }
}
