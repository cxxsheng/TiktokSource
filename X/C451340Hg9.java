package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* renamed from: X.0Hg9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451340Hg9 implements InterfaceC451330Hg8 {
    @Override // X.InterfaceC451330Hg8
    public final Bitmap downloadImage(C451280Hg3 c451280Hg3) {
        try {
            return LIZIZ(c451280Hg3);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.img.UrlConnectionDownloader", "dowim", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static Bitmap LIZIZ(C451280Hg3 c451280Hg3) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(c451280Hg3.LIZ.toString()));
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(20000);
        httpURLConnection.setUseCaches(true);
        int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
        if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode < 300) {
            InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
            if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream == null) {
                return null;
            }
            try {
                if (httpURLConnection.getHeaderFieldInt("Content-Length", -1) != 0) {
                    return LIZ(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream, c451280Hg3);
                }
                IOUtils.close(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                throw new IOException("Received response with 0 content-length header.");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.img.UrlConnectionDownloader", "huntImage", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            } finally {
                IOUtils.close(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
            }
        }
        httpURLConnection.disconnect();
        throw new IOException(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode + " " + httpURLConnection.getResponseMessage());
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0HgA, java.io.InputStream] */
    public static Bitmap LIZ(final InputStream inputStream, C451280Hg3 c451280Hg3) throws IOException {
        boolean z;
        ?? r6 = new InputStream(inputStream) { // from class: X.0HgA
            public final InputStream a;
            public long b;
            public long c;
            public long d;
            public long e = -1;

            @Override // java.io.InputStream
            public final int available() {
                return this.a.available();
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                this.a.close();
            }

            @Override // java.io.InputStream
            public final boolean markSupported() {
                return this.a.markSupported();
            }

            @Override // java.io.InputStream
            public final void reset() {
                LIZ(this.e);
            }

            @Override // java.io.InputStream
            public final int read() throws IOException {
                int i = this.a.read();
                if (i != -1) {
                    this.b++;
                }
                return i;
            }

            @Override // java.io.InputStream
            public final void mark(int i) {
                this.e = LIZIZ(i);
            }

            @Override // java.io.InputStream
            public final int read(byte[] bArr) {
                int i = this.a.read(bArr);
                if (i != -1) {
                    this.b += i;
                }
                return i;
            }

            @Override // java.io.InputStream
            public final long skip(long j) throws IOException {
                long jSkip = this.a.skip(j);
                this.b += jSkip;
                return jSkip;
            }

            {
                this.a = inputStream.markSupported() ? inputStream : new BufferedInputStream(inputStream, 4096);
            }

            public final void LIZ(long j) {
                if (this.b <= this.d && j >= this.c) {
                    this.a.reset();
                    LIZJ(this.c, j);
                    this.b = j;
                    return;
                }
                throw new IOException("Cannot reset");
            }

            public final long LIZIZ(int i) {
                long j = this.b;
                long j2 = i + j;
                long j3 = this.d;
                if (j3 < j2) {
                    try {
                        if (this.c < j && j <= j3) {
                            this.a.reset();
                            this.a.mark((int) (j2 - this.c));
                            LIZJ(this.c, this.b);
                        } else {
                            this.c = j;
                            this.a.mark((int) (j2 - j));
                        }
                        this.d = j2;
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.pus.img.MarkableInputStream", "setLimit", "java/io/IOException", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unable to mark: ");
                        sb.append(e);
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                }
                return this.b;
            }

            public final void LIZJ(long j, long j2) throws IOException {
                while (j < j2) {
                    long jSkip = this.a.skip(j2 - j);
                    if (jSkip == 0) {
                        if (read() != -1) {
                            jSkip = 1;
                        } else {
                            return;
                        }
                    }
                    j += jSkip;
                }
            }

            @Override // java.io.InputStream
            public final int read(byte[] bArr, int i, int i2) throws IOException {
                int i3 = this.a.read(bArr, i, i2);
                if (i3 != -1) {
                    this.b += i3;
                }
                return i3;
            }
        };
        long jLIZIZ = r6.LIZIZ(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        c451280Hg3.getClass();
        byte[] bArr = new byte[12];
        if (r6.read(bArr, 0, 12) == 12 && "RIFF".equals(new String(bArr, 0, 4, "US-ASCII")) && "WEBP".equals(new String(bArr, 8, 4, "US-ASCII"))) {
            z = true;
        } else {
            z = false;
        }
        r6.LIZ(jLIZIZ);
        if (z) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[4096];
            while (true) {
                int i = r6.read(bArr2);
                if (-1 != i) {
                    byteArrayOutputStream.write(bArr2, 0, i);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(byteArray, 0, byteArray.length, null);
                }
            }
        } else {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(r6, null, null);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream != null) {
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
            }
            throw new IOException("Failed to decode stream.");
        }
    }
}
