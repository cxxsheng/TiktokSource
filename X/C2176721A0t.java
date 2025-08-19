package X;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.GlobalProxyLancet;
import com.byted.cast.proxy.Config;
import com.byted.cast.proxy.ILogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.danikula.videocache.InterruptedProxyCacheException;
import com.danikula.videocache.ProxyCacheException;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import org.json.JSONException;

/* renamed from: X.1A0t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2176721A0t {
    public final InterfaceC2176781A0z LIZ;
    public C11HO LIZIZ;
    public HttpURLConnection LIZJ;
    public InputStream LIZLLL;
    public final Config LJ;
    public boolean LJFF;
    public ILogger LJI;

    public final synchronized long LIZJ() {
        if (this.LIZIZ.LIZIZ == -2147483648L) {
            LIZIZ();
        }
        return this.LIZIZ.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HttpUrlSource{sourceInfo='");
        sb.append(this.LIZIZ);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        HttpURLConnection httpURLConnection = this.LIZJ;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error closing connection correctly. Should happen only on Android L. Until good solution is not know, just ignore this issue : ");
                sb.append(e);
                String strRelease = StringBuilderCache.release(sb);
                ILogger iLogger = this.LJI;
                if (iLogger != null) {
                    iLogger.onError("HttpUrlSource", strRelease);
                }
            } catch (IllegalArgumentException e2) {
                e = e2;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            } catch (NullPointerException e3) {
                e = e3;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    public final void LIZIZ() throws Throwable {
        HttpURLConnection httpURLConnectionLJ;
        long j;
        String contentType;
        ILogger iLogger;
        ILogger iLogger2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Read content info from ");
        sb.append(this.LIZIZ.LIZ);
        String strRelease = StringBuilderCache.release(sb);
        if (this.LJFF && (iLogger2 = this.LJI) != null) {
            iLogger2.onDebug("HttpUrlSource", strRelease);
        }
        InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
        try {
            try {
                httpURLConnectionLJ = LJ(10000, 0L);
                try {
                    String headerField = httpURLConnectionLJ.getHeaderField("Content-Length");
                    if (headerField == null) {
                        j = -1;
                    } else {
                        j = Long.parseLong(headerField);
                    }
                    contentType = httpURLConnectionLJ.getContentType();
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnectionLJ);
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e2) {
            e = e2;
            httpURLConnectionLJ = null;
        } catch (Throwable th2) {
            throw th2;
        }
        try {
            this.LIZIZ = new C11HO(this.LIZIZ.LIZ, j, contentType);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Source info fetched: ");
            sb2.append(this.LIZIZ);
            String strRelease2 = StringBuilderCache.release(sb2);
            if (this.LJFF && (iLogger = this.LJI) != null) {
                iLogger.onDebug("HttpUrlSource", strRelease2);
            }
            if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                try {
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                } catch (IOException unused) {
                }
            }
        } catch (IOException e3) {
            e = e3;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Error fetching info from ");
            sb3.append(this.LIZIZ.LIZ);
            sb3.append(", IOException: ");
            sb3.append(e);
            String strRelease3 = StringBuilderCache.release(sb3);
            ILogger iLogger3 = this.LJI;
            if (iLogger3 != null) {
                iLogger3.onError("HttpUrlSource", strRelease3);
            }
            if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                try {
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                } catch (IOException unused2) {
                }
            }
            if (httpURLConnectionLJ == null) {
                return;
            }
            httpURLConnectionLJ.disconnect();
        } catch (Throwable th3) {
            th = th3;
            if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                try {
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                } catch (IOException unused3) {
                }
            }
            if (httpURLConnectionLJ != null) {
                httpURLConnectionLJ.disconnect();
                throw th;
            }
            throw th;
        }
        httpURLConnectionLJ.disconnect();
    }

    public C2176721A0t(C2176721A0t c2176721A0t) {
        this.LJFF = true;
        this.LIZIZ = c2176721A0t.LIZIZ;
        this.LIZ = c2176721A0t.LIZ;
        Config config = c2176721A0t.LJ;
        this.LJ = config;
        if (config != null) {
            this.LJFF = config.isEnableDebug();
            this.LJI = config.getLogger();
        }
    }

    public final void LIZLLL(long j) throws ProxyCacheException {
        try {
            this.LIZJ = LJ(15000, j);
            this.LIZLLL = new BufferedInputStream(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(this.LIZJ), 8192);
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error opening connection for ");
            sb.append(this.LIZIZ.LIZ);
            sb.append(" with offset ");
            sb.append(j);
            sb.append(", IOException: ");
            sb.append(e);
            String strRelease = StringBuilderCache.release(sb);
            ILogger iLogger = this.LJI;
            if (iLogger != null) {
                iLogger.onError("HttpUrlSource", strRelease);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Error opening connection for ");
            sb2.append(this.LIZIZ.LIZ);
            sb2.append(" with offset ");
            sb2.append(j);
            throw new ProxyCacheException(StringBuilderCache.release(sb2), e);
        }
    }

    public final int LJFF(byte[] bArr) throws ProxyCacheException {
        InputStream inputStream = this.LIZLLL;
        if (inputStream != null) {
            try {
                return inputStream.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Reading source ");
                sb.append(this.LIZIZ.LIZ);
                sb.append(" is interrupted");
                throw new InterruptedProxyCacheException(StringBuilderCache.release(sb), e);
            } catch (IOException e2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Error reading data from ");
                sb2.append(this.LIZIZ.LIZ);
                throw new ProxyCacheException(StringBuilderCache.release(sb2), e2);
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Error reading data from ");
        sb3.append(this.LIZIZ.LIZ);
        sb3.append(": connection is absent!");
        throw new ProxyCacheException(StringBuilderCache.release(sb3));
    }

    public final HttpURLConnection LJ(int i, long j) throws JSONException, ProxyCacheException {
        String strRelease;
        HttpURLConnection httpURLConnection;
        ILogger iLogger;
        String headerField = this.LIZIZ.LIZ;
        int i2 = 0;
        do {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Open connection ");
            if (j > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" with offset ");
                sb2.append(j);
                strRelease = StringBuilderCache.release(sb2);
            } else {
                strRelease = "";
            }
            sb.append(strRelease);
            sb.append(" to ");
            sb.append(headerField);
            String strRelease2 = StringBuilderCache.release(sb);
            if (this.LJFF && (iLogger = this.LJI) != null) {
                iLogger.onDebug("HttpUrlSource", strRelease2);
            }
            httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(headerField));
            for (Map.Entry entry : this.LIZ.LIZ().entrySet()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, (String) entry.getKey(), (String) entry.getValue());
            }
            if (j > 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("bytes=");
                sb3.append(j);
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Range", StringBuilderCache.release(sb3));
            }
            if (i > 0) {
                httpURLConnection.setConnectTimeout(i);
                httpURLConnection.setReadTimeout(i);
            }
            int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
            if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode != 301 && iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode != 302 && iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode != 303) {
                break;
            }
            headerField = httpURLConnection.getHeaderField("Location");
            i2++;
            httpURLConnection.disconnect();
            if (i2 > 5) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Too many redirects: ");
                sb4.append(i2);
                throw new ProxyCacheException(StringBuilderCache.release(sb4));
            }
        } while (1 != 0);
        return httpURLConnection;
    }

    public C2176721A0t(String str, InterfaceC2176781A0z interfaceC2176781A0z, Config config) {
        String mimeTypeFromExtension;
        this.LJFF = true;
        interfaceC2176781A0z.getClass();
        this.LIZ = interfaceC2176781A0z;
        C11HO c11ho = this.LIZIZ;
        if (c11ho == null) {
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
            if (TextUtils.isEmpty(fileExtensionFromUrl)) {
                mimeTypeFromExtension = null;
            } else {
                mimeTypeFromExtension = singleton.getMimeTypeFromExtension(fileExtensionFromUrl);
            }
            c11ho = new C11HO(str, -2147483648L, mimeTypeFromExtension);
        }
        this.LIZIZ = c11ho;
        this.LJ = config;
        if (config != null) {
            this.LJFF = config.isEnableDebug();
            this.LJI = config.getLogger();
        }
    }
}
