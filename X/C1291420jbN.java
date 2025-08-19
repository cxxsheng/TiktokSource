package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0jbN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1291420jbN extends InputStream {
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

    public final void LIZ() {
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
                LJI(inputStream);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.req1.chu1", "clound3", "java/lang/Throwable", ProfileManager.VERSION);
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
                    InputStream inputStream = this.a;
                    byte[] bArr = this.h;
                    int i2 = this.j;
                    i = inputStream.read(bArr, i2, bArr.length - i2);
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
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.req1.chu1", "reaahbchu", "java/io/IOException", ProfileManager.VERSION);
                throw e;
            }
        }
        return -1;
    }

    public C1291420jbN(InputStream inputStream) {
        this.a = inputStream;
    }

    public static void LJI(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.req1.chu1", "safclo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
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
                    CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.req1.chu1", "reaahnonblo", "java/io/IOException", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e2, "c.b.lo.dit.com.req1.chu1", "reaahblo", "java/io/IOException", ProfileManager.VERSION);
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
                            int i4 = this.i;
                            if (i3 != i4) {
                                if (this.h[i3 - 1] == 13) {
                                    if (i3 == i4 + 1) {
                                        this.l = 5;
                                        InputStream inputStream = this.a;
                                        if (inputStream != null) {
                                            try {
                                                LJI(inputStream);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.req1.chu1", "clound3", "java/lang/Throwable", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                            }
                                            this.a = null;
                                        }
                                        return false;
                                    }
                                    this.i = i3 + 1;
                                } else {
                                    throw new IOException("LF should be proceeded by CR");
                                }
                            } else {
                                throw new IOException("LF should be proceeded by CR");
                            }
                        } else {
                            continue;
                        }
                    } else {
                        int i5 = this.i;
                        int i6 = i5 + 1;
                        if (i6 >= this.j) {
                            return false;
                        }
                        byte[] bArr = this.h;
                        if (bArr[i5] == 13) {
                            if (bArr[i6] == 10) {
                                this.i = i5 + 2;
                                this.l = 1;
                                if (z) {
                                    return true;
                                }
                            } else {
                                throw new IOException("missing LF");
                            }
                        } else {
                            throw new IOException("missing CR");
                        }
                    }
                } else {
                    int i7 = this.i;
                    int i8 = this.j;
                    if (i7 >= i8) {
                        return false;
                    }
                    int iMin = Math.min(this.b - this.c, i8 - i7);
                    byte[] bArr2 = this.d;
                    int length = bArr2.length;
                    int i9 = this.f;
                    if (length < i9 + iMin) {
                        int i10 = this.e;
                        int i11 = i9 - i10;
                        int i12 = i11 + iMin;
                        if (bArr2.length < i12) {
                            byte[] bArr3 = new byte[i12];
                            System.arraycopy(bArr2, i10, bArr3, 0, i11);
                            this.d = bArr3;
                        } else {
                            System.arraycopy(bArr2, i10, bArr2, 0, i11);
                        }
                        this.e = 0;
                        this.f = i11;
                    }
                    System.arraycopy(this.h, this.i, this.d, this.f, iMin);
                    this.i += iMin;
                    this.f += iMin;
                    int i13 = this.c + iMin;
                    this.c = i13;
                    if (this.b - i13 > 0) {
                        return false;
                    }
                    this.l = 3;
                }
            } else {
                int i14 = this.i;
                do {
                    int i15 = this.j;
                    if (i14 < i15 && this.h[i14] != 10) {
                        i14++;
                    } else {
                        if (i14 >= i15) {
                            return false;
                        }
                        byte[] bArr4 = this.h;
                        int i16 = this.i;
                        String str = new String(bArr4, i16, (i14 - i16) + 1, "US-ASCII");
                        int i17 = 0;
                        while (i17 < str.length() && Character.digit(str.charAt(i17), 16) != -1) {
                            i17++;
                        }
                        try {
                            int i18 = Integer.parseInt(str.substring(0, i17), 16);
                            this.b = i18;
                            this.i = i14 + 1;
                            this.c = 0;
                            if (i18 > 0) {
                                this.l = 2;
                                byte[] bArr5 = this.d;
                                if (bArr5.length < i18) {
                                    int i19 = this.f;
                                    int i20 = this.e;
                                    int i21 = i19 - i20;
                                    byte[] bArr6 = new byte[i18 + i21];
                                    if (i21 > 0) {
                                        System.arraycopy(bArr5, i20, bArr6, 0, i21);
                                    }
                                    this.d = bArr6;
                                    this.e = 0;
                                    this.f = i21;
                                }
                            } else {
                                this.l = 4;
                            }
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.req1.chu1", "prra", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            throw new IOException("Bogus chunk size");
                        }
                    }
                } while (i14 - this.i < 2050);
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
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.req1.chu1", "fas1rea", "java/io/IOException", ProfileManager.VERSION);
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
