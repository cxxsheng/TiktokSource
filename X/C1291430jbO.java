package X;

import com.GlobalProxyLancet;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.android.chunkstreamprediction.network.Logger;
import com.bytedance.android.chunkstreamprediction.network.PrematureEOFException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.parser.StreamParser;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jbO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1291430jbO extends InputStream {
    public InputStream a;
    public int d;
    public int e;
    public int g;
    public int h;
    public boolean i;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3134m;
    public int n;
    public int o;
    public Logger b = new C1291440jbP();
    public final ChunkReadingReport c = new ChunkReadingReport();
    public byte[] f = new byte[4096];
    public byte[] j = new byte[10240];

    public final void LIZ() throws IOException {
        if (!this.f3134m) {
        } else {
            throw new IOException("stream is closed");
        }
    }

    @Override // java.io.InputStream
    public final synchronized int available() {
        LIZ();
        int i = this.h - this.g;
        if (i > 0) {
            return i;
        }
        int i2 = 0;
        int iLJ = LJ(false);
        if (iLJ >= 0) {
            i2 = iLJ;
        }
        return i2;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f3134m) {
            return;
        }
        InputStream inputStream = this.a;
        if (inputStream != null) {
            try {
                StreamParser.safeClose(inputStream);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.chunkstreamprediction.n.chu1", "clound3", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            this.a = null;
            this.f3134m = true;
            return;
        }
        this.f3134m = true;
        return;
    }

    @Override // java.io.InputStream
    public final synchronized int read() {
        LIZ();
        if (this.g >= this.h && LJ(true) <= 0) {
            return -1;
        }
        byte[] bArr = this.f;
        int i = this.g;
        this.g = i + 1;
        return bArr[i] & 255;
    }

    public final int LJFF() throws IOException {
        int i;
        if (this.n == 5) {
            return -1;
        }
        if (this.g >= this.h) {
            this.h = 0;
            this.g = 0;
        }
        while (this.n != 5) {
            LIZIZ(32);
            try {
                if (!this.i) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    InputStream inputStream = this.a;
                    Intrinsics.checkNotNull(inputStream);
                    byte[] bArr = this.j;
                    int i2 = this.l;
                    i = inputStream.read(bArr, i2, bArr.length - i2);
                    this.o += (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                } else {
                    i = this.l - this.k;
                }
                if (i >= 0) {
                    if (!this.i) {
                        this.l += i;
                    }
                    this.i = LIZLLL(true);
                    int i3 = this.h;
                    if (i3 > 0 && this.n != 2) {
                        return i3 - this.g;
                    }
                } else {
                    HashMap map = new HashMap();
                    map.put("rawDataIsSufficient", String.valueOf(this.i));
                    map.put("chunkSize", String.valueOf(this.d));
                    map.put("rawCount", String.valueOf(this.l));
                    map.put("rawPos", String.valueOf(this.k));
                    map.put("state", String.valueOf(this.n));
                    map.put("totalRawDataReadingCost", String.valueOf(this.o));
                    throw new PrematureEOFException("Premature EOF", map);
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.chunkstreamprediction.n.chu1", "reaahbchu", "java/io/IOException", ProfileManager.VERSION);
                throw e;
            }
        }
        return -1;
    }

    public C1291430jbO(InputStream inputStream) {
        this.a = inputStream;
    }

    public final void LIZIZ(int i) {
        int i2 = this.l;
        int i3 = i2 + i;
        byte[] bArr = this.j;
        if (i3 > bArr.length) {
            int i4 = this.k;
            int i5 = i2 - i4;
            int i6 = i + i5;
            if (i6 > bArr.length) {
                byte[] bArr2 = new byte[i6];
                if (i5 > 0) {
                    System.arraycopy(bArr, i4, bArr2, 0, i5);
                }
                this.j = bArr2;
            } else if (i5 > 0) {
                System.arraycopy(bArr, i4, bArr, 0, i5);
            }
            this.l = i5;
            this.k = 0;
        }
    }

    public final int LJ(boolean z) throws IOException, NumberFormatException {
        int i;
        int i2;
        if (this.n == 5) {
            return -1;
        }
        if (this.g >= this.h) {
            this.h = 0;
            this.g = 0;
        }
        if (!z) {
            InputStream inputStream = this.a;
            Intrinsics.checkNotNull(inputStream);
            int iAvailable = inputStream.available();
            if (iAvailable > 0) {
                LIZIZ(iAvailable);
                try {
                    InputStream inputStream2 = this.a;
                    Intrinsics.checkNotNull(inputStream2);
                    int i3 = inputStream2.read(this.j, this.l, iAvailable);
                    if (i3 >= 0) {
                        this.l += i3;
                        LIZLLL(false);
                    }
                    return -1;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.chunkstreamprediction.n.chu1", "reaahnonblo", "java/io/IOException", ProfileManager.VERSION);
                    throw e;
                }
            }
            i = this.h;
            i2 = this.g;
            return i - i2;
        }
        while (this.n != 5) {
            LIZIZ(32);
            try {
                InputStream inputStream3 = this.a;
                Intrinsics.checkNotNull(inputStream3);
                byte[] bArr = this.j;
                int i4 = this.l;
                int i5 = inputStream3.read(bArr, i4, bArr.length - i4);
                if (i5 >= 0) {
                    this.l += i5;
                    LIZLLL(false);
                    i = this.h;
                    if (i > 0) {
                        i2 = this.g;
                        return i - i2;
                    }
                } else {
                    throw new IOException("Premature EOF");
                }
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.chunkstreamprediction.n.chu1", "reaahblo", "java/io/IOException", ProfileManager.VERSION);
                throw e2;
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x018e, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(boolean r13) throws java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1291430jbO.LIZLLL(boolean):boolean");
    }

    public final int LIZJ(int i, int i2, byte[] bArr) throws IOException {
        int i3 = this.d - this.e;
        if (i3 < i2) {
            i2 = i3;
        }
        if (i2 > 0) {
            try {
                InputStream inputStream = this.a;
                Intrinsics.checkNotNull(inputStream);
                int i4 = inputStream.read(bArr, i, i2);
                if (i4 > 0) {
                    int i5 = this.e + i4;
                    this.e = i5;
                    if (i5 >= this.d) {
                        this.n = 3;
                    }
                    return i4;
                }
                throw new IOException("Premature EOF");
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.chunkstreamprediction.n.chu1", "fas1rea", "java/io/IOException", ProfileManager.VERSION);
                throw e;
            }
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final synchronized int read(byte[] b, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(b, "b");
        LIZ();
        if (i >= 0 && i <= b.length && i2 >= 0 && (i3 = i + i2) <= b.length && i3 >= 0) {
            if (i2 == 0) {
                return 0;
            }
            int iLJ = this.h - this.g;
            if (iLJ <= 0) {
                if (this.n == 2) {
                    return LIZJ(i, i2, b);
                }
                iLJ = LJ(true);
                if (iLJ < 0) {
                    return -1;
                }
            }
            if (iLJ < i2) {
                i2 = iLJ;
            }
            System.arraycopy(this.f, this.g, b, i, i2);
            this.g += i2;
            return i2;
        }
        throw new IndexOutOfBoundsException();
    }
}
