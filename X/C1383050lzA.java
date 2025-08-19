package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lzA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383050lzA extends FilterInputStream {
    public final InputStream a;
    public final Cipher b;
    public byte[] c;
    public boolean d;
    public byte[] e;
    public int f;
    public int g;
    public boolean h;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        return this.g - this.f;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.h) {
            return;
        }
        this.h = true;
        this.a.close();
        this.f = 0;
        this.g = 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws BadPaddingException, IllegalBlockSizeException, IOException, ShortBufferException {
        int iLIZ;
        if (this.f >= this.g) {
            do {
                iLIZ = LIZ();
            } while (iLIZ == 0);
            if (iLIZ == -1) {
                return -1;
            }
        }
        byte[] bArr = this.e;
        int i = this.f;
        this.f = i + 1;
        return bArr[i] & 255;
    }

    public final int LIZ() throws BadPaddingException, IllegalBlockSizeException, IOException, ShortBufferException {
        if (this.d) {
            return -1;
        }
        this.g = 0;
        this.f = 0;
        try {
            int iLIZIZ = C1383070lzC.LIZIZ(this.a);
            if (this.c.length < iLIZIZ) {
                this.c = new byte[iLIZIZ];
            }
            C1383070lzC.LIZ(this.a, this.c, 0, iLIZIZ);
            if (this.e.length < iLIZIZ) {
                this.e = new byte[iLIZIZ];
            }
            int iDoFinal = this.b.doFinal(this.c, 0, iLIZIZ, this.e);
            this.g = iDoFinal;
            return iDoFinal;
        } catch (EOFException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.uti.dra61", "gmord", "java/io/EOFException", ProfileManager.VERSION);
            this.d = true;
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] b) {
        Intrinsics.checkNotNullParameter(b, "b");
        return read(b, 0, b.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) {
        int i = this.g;
        int i2 = this.f;
        long j2 = i - i2;
        if (j > j2) {
            j = j2;
        }
        if (j < 0) {
            return 0L;
        }
        this.f = i2 + ((int) j);
        return j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1383050lzA(InputStream ins, Cipher cipher) {
        super(ins);
        Intrinsics.checkNotNullParameter(ins, "ins");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.a = ins;
        this.b = cipher;
        this.c = new byte[8192];
        this.e = new byte[8192];
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] b, int i, int i2) throws BadPaddingException, IllegalBlockSizeException, IOException, ShortBufferException {
        int iLIZ;
        Intrinsics.checkNotNullParameter(b, "b");
        if (this.f >= this.g) {
            do {
                iLIZ = LIZ();
            } while (iLIZ == 0);
            if (iLIZ == -1) {
                return -1;
            }
        }
        if (i2 <= 0) {
            return 0;
        }
        int i3 = this.g;
        int i4 = this.f;
        int i5 = i3 - i4;
        if (i2 >= i5) {
            i2 = i5;
        }
        System.arraycopy(this.e, i4, b, i, i2);
        this.f += i2;
        return i2;
    }
}
