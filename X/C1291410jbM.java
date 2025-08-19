package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.parser.StreamParser;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0jbM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1291410jbM extends InputStream {
    public InputStream a;
    public int b;
    public int c;
    public int e;
    public int f;
    public boolean g;
    public int i;
    public int j;
    public boolean k;
    public int l;
    public byte[] d = new byte[4096];
    public byte[] h = new byte[10240];

    public final void LIZ() throws IOException {
        if (!this.k) {
        } else {
            throw new IOException("stream is closed");
        }
    }

    @Override // java.io.InputStream
    public final synchronized int available() {
        LIZ();
        int i = this.f - this.e;
        if (i > 0) {
            return i;
        }
        int iLJ = LJ(false);
        if (iLJ < 0) {
            return 0;
        }
        return iLJ;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.k) {
            return;
        }
        InputStream inputStream = this.a;
        if (inputStream != null) {
            try {
                StreamParser.safeClose(inputStream);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.netx.chu.chu1", "clound3", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            this.a = null;
            this.k = true;
            return;
        }
        this.k = true;
        return;
    }

    @Override // java.io.InputStream
    public final synchronized int read() {
        LIZ();
        if (this.e >= this.f && LJ(true) <= 0) {
            return -1;
        }
        byte[] bArr = this.d;
        int i = this.e;
        this.e = i + 1;
        return bArr[i] & 255;
    }

    public final int LJFF() throws IOException {
        int i;
        if (this.l == 5) {
            return -1;
        }
        if (this.e >= this.f) {
            this.f = 0;
            this.e = 0;
        }
        while (this.l != 5) {
            LIZIZ(32);
            try {
                if (!this.g) {
                    System.currentTimeMillis();
                    InputStream inputStream = this.a;
                    byte[] bArr = this.h;
                    int i2 = this.j;
                    i = inputStream.read(bArr, i2, bArr.length - i2);
                    System.currentTimeMillis();
                } else {
                    i = this.j - this.i;
                }
                if (i >= 0) {
                    if (!this.g) {
                        this.j += i;
                    }
                    this.g = LIZLLL(true);
                    int i3 = this.f;
                    if (i3 > 0 && this.l != 2) {
                        return i3 - this.e;
                    }
                } else {
                    throw new IOException("Premature EOF");
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.netx.chu.chu1", "reaahbchu", "java/io/IOException", ProfileManager.VERSION);
                throw e;
            }
        }
        return -1;
    }

    public C1291410jbM(InputStream inputStream) {
        this.a = inputStream;
    }

    public final void LIZIZ(int i) {
        int i2 = this.j;
        int i3 = i2 + i;
        byte[] bArr = this.h;
        if (i3 > bArr.length) {
            int i4 = this.i;
            int i5 = i2 - i4;
            int i6 = i + i5;
            if (i6 > bArr.length) {
                byte[] bArr2 = new byte[i6];
                if (i5 > 0) {
                    System.arraycopy(bArr, i4, bArr2, 0, i5);
                }
                this.h = bArr2;
            } else if (i5 > 0) {
                System.arraycopy(bArr, i4, bArr, 0, i5);
            }
            this.j = i5;
            this.i = 0;
        }
    }

    public final int LJ(boolean z) throws IOException, NumberFormatException {
        if (this.l == 5) {
            return -1;
        }
        if (this.e >= this.f) {
            this.f = 0;
            this.e = 0;
        }
        if (!z) {
            int iAvailable = this.a.available();
            if (iAvailable > 0) {
                LIZIZ(iAvailable);
                try {
                    int i = this.a.read(this.h, this.j, iAvailable);
                    if (i < 0) {
                        return -1;
                    }
                    this.j += i;
                    LIZLLL(false);
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.fr.bas.netx.chu.chu1", "reaahnonblo", "java/io/IOException", ProfileManager.VERSION);
                    throw e;
                }
            }
            return this.f - this.e;
        }
        while (this.l != 5) {
            LIZIZ(32);
            try {
                InputStream inputStream = this.a;
                byte[] bArr = this.h;
                int i2 = this.j;
                int i3 = inputStream.read(bArr, i2, bArr.length - i2);
                if (i3 >= 0) {
                    this.j += i3;
                    LIZLLL(false);
                    int i4 = this.f;
                    if (i4 > 0) {
                        return i4 - this.e;
                    }
                } else {
                    throw new IOException("Premature EOF");
                }
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.bas.netx.chu.chu1", "reaahblo", "java/io/IOException", ProfileManager.VERSION);
                throw e2;
            }
        }
        return -1;
    }

    public final boolean LIZLLL(boolean z) throws IOException, NumberFormatException {
        int i;
        while (true) {
            int i2 = this.l;
            if (i2 == 5) {
                return false;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            int i3 = this.i;
                            while (true) {
                                i = this.j;
                                if (i3 >= i || this.h[i3] == 10) {
                                    break;
                                }
                                i3++;
                            }
                            if (i3 >= i) {
                                return false;
                            }
                            if (i3 == this.i) {
                                this.l = 5;
                                InputStream inputStream = this.a;
                                if (inputStream != null) {
                                    try {
                                        StreamParser.safeClose(inputStream);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.fr.bas.netx.chu.chu1", "clound3", "java/lang/Throwable", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                    }
                                    this.a = null;
                                }
                                return false;
                            }
                            this.i = i3 + 1;
                        } else {
                            continue;
                        }
                    } else {
                        int i4 = this.i;
                        if (i4 >= this.j) {
                            return false;
                        }
                        if (this.h[i4] == 10) {
                            this.i = i4 + 1;
                            this.l = 1;
                            if (z) {
                                return true;
                            }
                        } else {
                            throw new IOException("missing LF");
                        }
                    }
                } else {
                    int i5 = this.i;
                    int i6 = this.j;
                    if (i5 >= i6) {
                        return false;
                    }
                    int iMin = Math.min(this.b - this.c, i6 - i5);
                    byte[] bArr = this.d;
                    int length = bArr.length;
                    int i7 = this.f;
                    if (length < i7 + iMin) {
                        int i8 = this.e;
                        int i9 = i7 - i8;
                        int i10 = i9 + iMin;
                        if (bArr.length < i10) {
                            byte[] bArr2 = new byte[i10];
                            System.arraycopy(bArr, i8, bArr2, 0, i9);
                            this.d = bArr2;
                        } else {
                            System.arraycopy(bArr, i8, bArr, 0, i9);
                        }
                        this.e = 0;
                        this.f = i9;
                    }
                    System.arraycopy(this.h, this.i, this.d, this.f, iMin);
                    this.i += iMin;
                    this.f += iMin;
                    int i11 = this.c + iMin;
                    this.c = i11;
                    if (this.b - i11 > 0) {
                        return false;
                    }
                    this.l = 3;
                }
            } else {
                int i12 = this.i;
                do {
                    int i13 = this.j;
                    if (i12 < i13 && this.h[i12] != 10) {
                        i12++;
                    } else {
                        if (i12 >= i13) {
                            return false;
                        }
                        byte[] bArr3 = this.h;
                        int i14 = this.i;
                        String str = new String(bArr3, i14, (i12 - i14) + 1, "US-ASCII");
                        int i15 = 0;
                        while (i15 < str.length() && Character.digit(str.charAt(i15), 10) != -1) {
                            i15++;
                        }
                        try {
                            int i16 = Integer.parseInt(str.substring(0, i15), 10);
                            this.b = i16;
                            this.i = i12 + 1;
                            this.c = 0;
                            if (i16 > 0) {
                                this.l = 2;
                                byte[] bArr4 = this.d;
                                if (bArr4.length < i16) {
                                    int i17 = this.f;
                                    int i18 = this.e;
                                    int i19 = i17 - i18;
                                    byte[] bArr5 = new byte[i16 + i19];
                                    if (i19 > 0) {
                                        System.arraycopy(bArr4, i18, bArr5, 0, i19);
                                    }
                                    this.d = bArr5;
                                    this.e = 0;
                                    this.f = i19;
                                }
                            } else {
                                this.l = 4;
                            }
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.b.fr.bas.netx.chu.chu1", "prra", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            throw new IOException("Bogus chunk size");
                        }
                    }
                } while (i12 - this.i < 2050);
                throw new IOException("Chunk header too long");
            }
        }
    }

    public final int LIZJ(int i, int i2, byte[] bArr) throws IOException {
        int i3 = this.b - this.c;
        if (i3 < i2) {
            i2 = i3;
        }
        if (i2 > 0) {
            try {
                int i4 = this.a.read(bArr, i, i2);
                if (i4 > 0) {
                    int i5 = this.c + i4;
                    this.c = i5;
                    if (i5 >= this.b) {
                        this.l = 3;
                    }
                    return i4;
                }
                throw new IOException("Premature EOF");
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.netx.chu.chu1", "fas1rea", "java/io/IOException", ProfileManager.VERSION);
                throw e;
            }
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        LIZ();
        if (i >= 0 && i <= bArr.length && i2 >= 0 && (i3 = i + i2) <= bArr.length && i3 >= 0) {
            if (i2 == 0) {
                return 0;
            }
            int iLJ = this.f - this.e;
            if (iLJ <= 0) {
                if (this.l == 2) {
                    return LIZJ(i, i2, bArr);
                }
                iLJ = LJ(true);
                if (iLJ < 0) {
                    return -1;
                }
            }
            if (iLJ < i2) {
                i2 = iLJ;
            }
            System.arraycopy(this.d, this.e, bArr, i, i2);
            this.e += i2;
            return i2;
        }
        throw new IndexOutOfBoundsException();
    }
}
