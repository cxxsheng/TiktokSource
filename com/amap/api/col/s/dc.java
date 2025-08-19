package com.amap.api.col.s;

import O.O;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.col.s.cz;
import com.amap.api.col.s.df;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.constant.MessageConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.SoftReference;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSession;
import org.apache.http.conn.ConnectTimeoutException;

/* loaded from: classes41.dex */
public final class dc {
    public static SoftReference<SSLContext> k;

    /* renamed from: t, reason: collision with root package name */
    public static SoftReference<dd> f5158t;
    public boolean a;
    public SSLContext b;
    public Proxy c;
    public volatile boolean d;
    public long f;
    public String g;
    public cz.a h;
    public d i;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f5159m;
    public String n;
    public boolean o;
    public boolean p;
    public long e = -1;
    public String j = "";
    public String q = "";
    public String r = "";
    public String s = "";
    public f u = new f();

    public static void a() {
    }

    public static URLConnection com_amap_api_col_s_dc_833740324_java_net_URL_openConnection(URL url, Proxy proxy) {
        if (HeliosOptimize.shouldSkip(8400103, url)) {
            return url.openConnection(proxy);
        }
        Object[] objArr = {proxy};
        if (HeliosOptimize.shouldSkip(8400103, url, objArr)) {
            return url.openConnection(proxy);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/net/Proxy;)Ljava/net/URLConnection;");
        extraInfo.setHashTokenValue(833740324);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400103, "java/net/URL", "openConnection", url, objArr, "java.net.URLConnection", extraInfo);
        return resultPreInvoke.isIntercept() ? (URLConnection) resultPreInvoke.getReturnValue() : url.openConnection(proxy);
    }

    public static class e implements HostnameVerifier {
        public String a;
        public String b;

        public e() {
        }

        public final String a() {
            return this.b;
        }

        public /* synthetic */ e(byte b) {
            this();
        }

        public final void b(String str) {
            this.b = str;
        }

        public final void a(String str) {
            String[] strArrSplit;
            if (!TextUtils.isEmpty(this.a) && str.contains(Constants.COLON_SEPARATOR) && (strArrSplit = str.split(Constants.COLON_SEPARATOR)) != null && strArrSplit.length > 0) {
                this.a = strArrSplit[0];
            } else {
                this.a = str;
            }
        }

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
            if (!TextUtils.isEmpty(this.a)) {
                return this.a.equals(str);
            }
            if (!TextUtils.isEmpty(this.b)) {
                return defaultHostnameVerifier.verify(this.b, sSLSession);
            }
            return defaultHostnameVerifier.verify(str, sSLSession);
        }
    }

    public static String a(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        HashMap<String, String> map2 = cz.e;
        if (map2 == null) {
            if (map != null) {
            }
            return str;
        }
        if (map != null) {
            map.putAll(map2);
        } else {
            map = map2;
        }
        if (map.size() > 0) {
            int iIndexOf = str.indexOf("?");
            if (iIndexOf >= 0) {
                HashMap map3 = new HashMap();
                String strSubstring = str.substring(iIndexOf);
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    if (!strSubstring.matches(O.C(".*[\\?\\&]", URLEncoder.encode(key), "=.*"))) {
                        map3.put(key, value);
                    }
                }
                map = map3;
            }
            if (map.size() == 0) {
                return str;
            }
            String strA = a(map);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            if (iIndexOf >= 0) {
                if (!str.endsWith("?") && !str.endsWith("&")) {
                    stringBuffer.append("&");
                }
            } else {
                stringBuffer.append("?");
            }
            if (strA != null) {
                stringBuffer.append(strA);
            }
            return stringBuffer.toString();
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x01e4 A[EXC_TOP_SPLITTER, PHI: r1 r2 r5 r8 r14
      0x01e4: PHI (r1v2 'th' java.lang.Throwable) = (r1v4 'th' java.lang.Throwable), (r1v11 'th' java.lang.Throwable) binds: [B:120:0x01e2, B:82:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x01e4: PHI (r2v3 java.io.PushbackInputStream) = (r2v6 java.io.PushbackInputStream), (r2v17 java.io.PushbackInputStream) binds: [B:120:0x01e2, B:82:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x01e4: PHI (r5v1 java.io.ByteArrayOutputStream) = (r5v2 java.io.ByteArrayOutputStream), (r5v4 java.io.ByteArrayOutputStream) binds: [B:120:0x01e2, B:82:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x01e4: PHI (r8v3 java.io.FilterInputStream) = (r8v6 java.io.FilterInputStream), (r8v12 java.io.FilterInputStream) binds: [B:120:0x01e2, B:82:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x01e4: PHI (r14v3 java.io.InputStream) = (r14v6 java.io.InputStream), (r14v12 java.io.InputStream) binds: [B:120:0x01e2, B:82:0x014e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0202 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0 A[PHI: r15
      0x00a0: PHI (r15v2 java.lang.String) = (r15v0 java.lang.String), (r15v4 java.lang.String), (r15v4 java.lang.String) binds: [B:4:0x001b, B:141:0x00a0, B:12:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5 A[Catch: IOException -> 0x01a9, SocketTimeoutException -> 0x01d7, ConnectTimeoutException -> 0x01dc, all -> 0x020b, TRY_ENTER, TRY_LEAVE, TryCatch #18 {SocketTimeoutException -> 0x01d7, ConnectTimeoutException -> 0x01dc, IOException -> 0x01a9, all -> 0x020b, blocks: (B:3:0x0007, B:5:0x001d, B:7:0x0027, B:9:0x002d, B:10:0x0034, B:41:0x00a5, B:98:0x016c, B:99:0x01a8), top: B:143:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x016c A[Catch: IOException -> 0x01a9, SocketTimeoutException -> 0x01d7, ConnectTimeoutException -> 0x01dc, all -> 0x020b, TRY_ENTER, TryCatch #18 {SocketTimeoutException -> 0x01d7, ConnectTimeoutException -> 0x01dc, IOException -> 0x01a9, all -> 0x020b, blocks: (B:3:0x0007, B:5:0x001d, B:7:0x0027, B:9:0x002d, B:10:0x0034, B:41:0x00a5, B:98:0x016c, B:99:0x01a8), top: B:143:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.amap.api.col.s.dg a(com.amap.api.col.s.dc.b r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.s.dc.a(com.amap.api.col.s.dc$b):com.amap.api.col.s.dg");
    }

    public static int a(Exception exc) {
        if (exc instanceof SSLHandshakeException) {
            return MessageConstant.MessageType.MESSAGE_FIND_PHONE;
        }
        if (exc instanceof SSLKeyException) {
            return MessageConstant.MessageType.MESSAGE_LAUNCH_ALARM;
        }
        if (exc instanceof SSLProtocolException) {
            return MessageConstant.MessageType.MESSAGE_DATA;
        }
        if (exc instanceof SSLPeerUnverifiedException) {
            return 4104;
        }
        if (exc instanceof ConnectException) {
            return 6101;
        }
        if (exc instanceof SocketException) {
            return 6102;
        }
        if (exc instanceof ConnectTimeoutException) {
            return 2101;
        }
        return exc instanceof SocketTimeoutException ? 2102 : 0;
    }

    public static class a implements Cloneable, Comparable {
        public int a;
        public String b;
        public String c;
        public String d;
        public String e;
        public int f;
        public int g;
        public int h;
        public long i;
        public volatile AtomicInteger j = new AtomicInteger(1);

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a clone() {
            try {
                return (a) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }

        public final String b() {
            String strRelease;
            String strRelease2;
            String strRelease3;
            String strRelease4;
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.f);
                sb.append("#");
                String strRelease5 = StringBuilderCache.release(sb);
                if (!TextUtils.isEmpty(this.e)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease5);
                    sb2.append(this.e);
                    sb2.append("#");
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease5);
                    sb3.append("-#");
                    strRelease = StringBuilderCache.release(sb3);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease);
                sb4.append(this.h);
                sb4.append("#");
                String strRelease6 = StringBuilderCache.release(sb4);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease6);
                sb5.append(this.j);
                sb5.append("#");
                String strRelease7 = StringBuilderCache.release(sb5);
                if (!TextUtils.isEmpty(this.b)) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(strRelease7);
                    sb6.append(this.b);
                    sb6.append("#");
                    strRelease2 = StringBuilderCache.release(sb6);
                } else {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(strRelease7);
                    sb7.append("-#");
                    strRelease2 = StringBuilderCache.release(sb7);
                }
                if (this.f == 1) {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(strRelease2);
                    sb8.append(this.d);
                    sb8.append("#");
                    strRelease3 = StringBuilderCache.release(sb8);
                } else {
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append(strRelease2);
                    sb9.append("-#");
                    strRelease3 = StringBuilderCache.release(sb9);
                }
                if (this.f == 1) {
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(strRelease3);
                    sb10.append(this.i);
                    sb10.append("#");
                    strRelease4 = StringBuilderCache.release(sb10);
                } else {
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append(strRelease3);
                    sb11.append("-#");
                    strRelease4 = StringBuilderCache.release(sb11);
                }
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append(strRelease4);
                sb12.append(this.c);
                sb12.append("#");
                String strRelease8 = StringBuilderCache.release(sb12);
                StringBuilder sb13 = StringBuilderCache.get();
                sb13.append(strRelease8);
                sb13.append(this.g);
                String strB = bp.b(cv.a(StringBuilderCache.release(sb13).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                dc.a();
                return strB;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.a - ((a) obj).a;
        }

        public a(c cVar) {
            this.b = cVar.c;
            this.c = cVar.e;
            this.e = cVar.d;
            this.f = cVar.f5160m;
            this.g = cVar.n;
            this.h = cVar.b.a();
            this.d = cVar.a;
            this.i = cVar.f;
            if (this.f == 10) {
                this.a = 0;
            }
        }
    }

    public static class c implements Cloneable {
        public long f;
        public long g;
        public long h;
        public long i;
        public long j;

        /* renamed from: m, reason: collision with root package name */
        public int f5160m;
        public int n;
        public String a = "";
        public df.b b = df.b.FIRST_NONDEGRADE;
        public String c = "";
        public String d = "";
        public String e = "";
        public String k = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        public String l = Constants.ACCEPT_TIME_SEPARATOR_SERVER;

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c clone() {
            try {
                return (c) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }

        public final String b() {
            String strRelease;
            String strRelease2;
            if (TextUtils.isEmpty(this.c)) {
                strRelease = "-#";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.c);
                sb.append("#");
                strRelease = StringBuilderCache.release(sb);
            }
            if (!TextUtils.isEmpty(this.d)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(this.d);
                sb2.append("#");
                strRelease2 = StringBuilderCache.release(sb2);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("-#");
                strRelease2 = StringBuilderCache.release(sb3);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease2);
            sb4.append(this.b.a());
            sb4.append("#");
            String strRelease3 = StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease3);
            sb5.append(this.h);
            sb5.append("#");
            String strRelease4 = StringBuilderCache.release(sb5);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strRelease4);
            sb6.append(this.j);
            sb6.append("#");
            String strRelease5 = StringBuilderCache.release(sb6);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(strRelease5);
            sb7.append(this.f);
            String strB = bp.b(cv.a(StringBuilderCache.release(sb7).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
            dc.a();
            return strB;
        }

        public final String toString() {
            return "RequestInfo{csid='" + this.a + "', degradeType=" + this.b + ", serverIp='" + this.c + "', path='" + this.d + "', hostname='" + this.e + "', totalTime=" + this.f + ", DNSTime=" + this.g + ", connectionTime=" + this.h + ", writeTime=" + this.i + ", readTime=" + this.j + ", serverTime='" + this.k + "', datasize='" + this.l + "', errorcode=" + this.f5160m + ", errorcodeSub=" + this.n + '}';
        }
    }

    public class f {
        public long a;
        public long b;
        public c c = new c();
        public a d;
        public c e;
        public String f;
        public URL g;

        public final void a() {
            this.c.h = SystemClock.elapsedRealtime() - this.b;
        }

        public final void b() {
            this.c.i = SystemClock.elapsedRealtime() - this.b;
        }

        public final void c() {
            this.c.j = SystemClock.elapsedRealtime() - this.b;
        }

        public final void d() {
            c cVarClone = this.c.clone();
            if (this.c.f > bl.e) {
                cVarClone.f5160m = 1;
            }
            bl.a(cVarClone);
        }

        public final void b(int i) {
            this.c.n = i;
        }

        public f() {
        }

        public final void a(long j) {
            this.c.l = new DecimalFormat("0.00").format(j / 1024.0f);
        }

        public final void a(int i) {
            "----errorcode-----".concat(String.valueOf(i));
            dc.a();
            try {
                this.c.f = SystemClock.elapsedRealtime() - this.a;
                c cVar = this.c;
                cVar.f5160m = i;
                if (cVar.b.e()) {
                    bl.a(false, this.c.e);
                }
                boolean zA = dc.this.a(this.c.e);
                if (zA) {
                    if (dc.this.p && !TextUtils.isEmpty(dc.this.n) && this.c.b.b()) {
                        bl.c();
                    }
                    if (this.c.b.c()) {
                        bl.a(this.c.b.c(), this.c.e);
                    }
                    bl.c(this.e);
                    bl.a(false, this.d);
                    bl.b(this.c);
                }
                bl.a(this.g.toString(), this.c.b.c(), true, zA);
                this.c.toString();
                dc.a();
            } catch (Throwable unused) {
            }
        }

        public final void a(dg dgVar) {
            c cVarClone;
            try {
                this.c.f = SystemClock.elapsedRealtime() - this.a;
                if (dgVar != null) {
                    dgVar.f = this.c.b.c();
                }
                if (this.c.b.b()) {
                    c cVar = this.c;
                    if (cVar.f > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        bl.a(false, cVar.e);
                    }
                }
                if (this.c.b.d()) {
                    bl.a(false, this.f);
                }
                boolean zA = dc.this.a(this.c.e);
                if (zA) {
                    bl.c(this.c);
                    bl.a(true, this.d);
                    c cVar2 = this.c;
                    if (cVar2.f > bl.e && (cVarClone = cVar2.clone()) != null) {
                        cVarClone.f5160m = 1;
                        bl.b(cVarClone);
                        cVarClone.toString();
                        dc.a();
                    }
                }
                bl.a(this.g.toString(), this.c.b.c(), false, zA);
                this.c.toString();
                dc.a();
            } catch (Throwable unused) {
            }
        }

        public final void a(df dfVar, URL url) {
            this.g = url;
            this.c.d = url.getPath();
            this.c.e = url.getHost();
            if (!TextUtils.isEmpty(dc.this.n) && dfVar.t().b()) {
                c cVar = this.c;
                cVar.c = cVar.e.replace("[", "").replace("]", "");
                this.c.e = dc.this.n;
            }
            if (dfVar.t().b()) {
                dfVar.d(this.c.e);
            }
            if (dfVar.t().d()) {
                this.f = dfVar.w();
            }
        }
    }

    public static class d {
        public Vector<e> a;
        public volatile e b;

        public d() {
            this.a = new Vector<>();
            this.b = new e((byte) 0);
        }

        public /* synthetic */ d(byte b) {
            this();
        }

        public final e a(String str) {
            if (TextUtils.isEmpty(str)) {
                return this.b;
            }
            byte b = 0;
            for (int i = 0; i < this.a.size(); i++) {
                e eVar = this.a.get(i);
                if (eVar != null && eVar.a().equals(str)) {
                    return eVar;
                }
            }
            e eVar2 = new e(b);
            eVar2.b(str);
            this.a.add(eVar2);
            return eVar2;
        }
    }

    public dc() {
        bl.d();
        try {
            this.g = UUID.randomUUID().toString().replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "").toLowerCase();
        } catch (Throwable th) {
            ci.a(th, "ht", "ic");
        }
    }

    private dd b() {
        dd ddVar;
        try {
            SoftReference<dd> softReference = f5158t;
            if (softReference == null || softReference.get() == null) {
                f5158t = new SoftReference<>(new dd(bl.c, this.b));
            }
            if (k == null || (ddVar = f5158t.get()) == null) {
                return new dd(bl.c, this.b);
            }
            return ddVar;
        } catch (Throwable th) {
            cl.c(th, "ht", "gsf");
            return null;
        }
    }

    public static class b {
        public HttpURLConnection a;
        public int b = this.b;
        public int b = this.b;

        public b(HttpURLConnection httpURLConnection) {
            this.a = httpURLConnection;
        }
    }

    public static boolean b(String str) {
        if (!str.contains("rest") && !str.contains("apilocate")) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str) {
        if (!this.l) {
            if ((TextUtils.isEmpty(this.n) || (!this.n.contains("rest") && !this.n.contains("apilocate"))) && !b(str)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static String b(Map<String, List<String>> map) {
        try {
            List<String> list = map.get("sc");
            if (list != null && list.size() > 0) {
                String str = list.get(0);
                if (!TextUtils.isEmpty(str)) {
                    if (str.contains("#")) {
                        String[] strArrSplit = str.split("#");
                        if (strArrSplit.length > 1) {
                            return strArrSplit[0];
                        }
                    } else {
                        return str;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    public static String a(Map<String, String> map) {
        if (map != null) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (value == null) {
                    value = "";
                }
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append(URLEncoder.encode(key));
                sb.append("=");
                sb.append(URLEncoder.encode(value));
            }
            return sb.toString();
        }
        return null;
    }

    private void c(df dfVar) {
        String strK;
        this.i = new d((byte) 0);
        this.p = dfVar.x();
        this.c = dfVar.n();
        this.h = dfVar.s();
        this.l = dfVar.p();
        this.j = dfVar.y();
        this.a = bq.a().b(dfVar.r());
        if (dfVar.t().b()) {
            strK = dfVar.l();
        } else {
            strK = dfVar.k();
        }
        this.f5159m = strK;
        this.f5159m = db.a(strK, this.j);
        this.n = dfVar.i();
        if ("loc".equals(this.j)) {
            String strK2 = dfVar.k();
            String strL = dfVar.l();
            if (!TextUtils.isEmpty(strK2)) {
                try {
                    this.r = new URL(strK2).getHost();
                } catch (Exception unused) {
                }
            }
            if (!TextUtils.isEmpty(strL)) {
                try {
                    if (!TextUtils.isEmpty(this.n)) {
                        this.q = this.n;
                    } else {
                        this.q = new URL(strL).getHost();
                    }
                } catch (Exception unused2) {
                }
            }
        }
    }

    public final dg a(df dfVar) {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            c(dfVar);
                                            String strA = a(this.f5159m, dfVar.e());
                                            this.f5159m = strA;
                                            dg dgVarB = db.b(strA, this.j);
                                            if (dgVarB != null) {
                                                this.u.d();
                                                return dgVarB;
                                            }
                                            b bVarA = a(dfVar, false);
                                            httpURLConnection = bVarA.a;
                                            this.u.b = SystemClock.elapsedRealtime();
                                            httpURLConnection.connect();
                                            this.u.a();
                                            dg dgVarA = a(bVarA);
                                            this.u.a(dgVarA);
                                            try {
                                                httpURLConnection.disconnect();
                                            } catch (Throwable th) {
                                                ci.a(th, "ht", "mgr");
                                            }
                                            this.u.d();
                                            return dgVarA;
                                        } catch (SocketException e2) {
                                            this.u.b(a(e2));
                                            this.u.a(6);
                                            throw new bj("socket 连接异常 - SocketException");
                                        }
                                    } catch (MalformedURLException unused) {
                                        this.u.a(8);
                                        throw new bj("url异常 - MalformedURLException");
                                    }
                                } catch (bj e3) {
                                    if (!e3.i() && e3.g() != 10) {
                                        this.u.a(e3.f());
                                    }
                                    throw e3;
                                }
                            } catch (IOException unused2) {
                                this.u.a(7);
                                throw new bj("IO 操作异常 - IOException");
                            }
                        } catch (Throwable th2) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                            this.u.a(9);
                            throw new bj("未知的错误");
                        }
                    } catch (SocketTimeoutException e4) {
                        this.u.b(a(e4));
                        this.u.a(2);
                        throw new bj("socket 连接超时 - SocketTimeoutException");
                    } catch (ConnectTimeoutException e5) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                        this.u.b(a(e5));
                        this.u.a(2);
                        throw new bj("IO 操作异常 - IOException");
                    }
                } catch (ConnectException e6) {
                    this.u.b(a(e6));
                    this.u.a(6);
                    throw new bj("http连接失败 - ConnectionException");
                } catch (UnknownHostException unused3) {
                    this.u.a(9);
                    throw new bj("未知主机 - UnKnowHostException");
                }
            } catch (InterruptedIOException unused4) {
                this.u.b(7101);
                this.u.a(7);
                throw new bj("未知的错误");
            } catch (SSLException e7) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
                this.u.b(a(e7));
                this.u.a(4);
                throw new bj("IO 操作异常 - IOException");
            }
        } catch (Throwable th3) {
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable th4) {
                    ci.a(th4, "ht", "mgr");
                }
            }
            this.u.d();
            throw th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005f A[Catch: all -> 0x00af, bj -> 0x00b1, IOException -> 0x00b3, SocketTimeoutException -> 0x00b5, SocketException -> 0x00b7, UnknownHostException -> 0x00b9, MalformedURLException -> 0x00bc, ConnectTimeoutException -> 0x00bf, ConnectException -> 0x00c2, SSLException -> 0x00c5, InterruptedIOException -> 0x0104, PHI: r12
      0x005f: PHI (r12v3 byte[]) = (r12v1 byte[]), (r12v0 byte[]) binds: [B:22:0x005d, B:12:0x003d] A[DONT_GENERATE, DONT_INLINE], TryCatch #21 {InterruptedIOException -> 0x0104, blocks: (B:3:0x000c, B:8:0x0020, B:9:0x0026, B:11:0x003c, B:23:0x005f, B:28:0x0076, B:41:0x0090, B:42:0x0093, B:32:0x007d, B:39:0x008a, B:40:0x008f, B:38:0x0087, B:43:0x0098, B:13:0x003f, B:18:0x004c, B:19:0x004f, B:21:0x0059), top: B:115:0x000c, outer: #12 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.amap.api.col.s.dg b(com.amap.api.col.s.df r14) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.s.dc.b(com.amap.api.col.s.df):com.amap.api.col.s.dg");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        if (com.bytedance.common.profilesdk.ProfileManager.VERSION.equals(r3[1]) != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean a(java.util.Map<java.lang.String, java.util.List<java.lang.String>> r7, boolean r8) {
        /*
            r6 = this;
            java.lang.String r3 = "#"
            java.lang.String r5 = "lct"
            r0 = 0
            java.lang.String r1 = "sc"
            java.lang.Object r2 = r7.get(r1)     // Catch: java.lang.Throwable -> L6c
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L6c
            r4 = 1
            if (r2 == 0) goto L6a
            int r1 = r2.size()     // Catch: java.lang.Throwable -> L6c
            if (r1 <= 0) goto L6a
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L6c
            boolean r1 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L6c
            if (r1 != 0) goto L6a
            boolean r1 = r2.contains(r3)     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L39
            java.lang.String[] r3 = r2.split(r3)     // Catch: java.lang.Throwable -> L6c
            int r1 = r3.length     // Catch: java.lang.Throwable -> L6c
            if (r1 <= r4) goto L6a
            java.lang.String r2 = "1"
            r1 = r3[r4]     // Catch: java.lang.Throwable -> L6c
            boolean r1 = r2.equals(r1)     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L6a
        L39:
            if (r8 == 0) goto L6b
            boolean r1 = r7.containsKey(r5)     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L6c
            java.lang.Object r2 = r7.get(r5)     // Catch: java.lang.Throwable -> L6c
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L6c
            if (r2 == 0) goto L6c
            int r1 = r2.size()     // Catch: java.lang.Throwable -> L6c
            if (r1 <= 0) goto L6c
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L6c
            boolean r1 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L6c
            if (r1 != 0) goto L6c
            java.lang.Long r1 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L6c
            long r2 = r1.longValue()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r1 = r6.j     // Catch: java.lang.Throwable -> L6c
            boolean r0 = com.amap.api.col.s.bl.a(r1, r2)     // Catch: java.lang.Throwable -> L6c
            return r0
        L6a:
            return r0
        L6b:
            r0 = 1
        L6c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.s.dc.a(java.util.Map, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012d A[Catch: all -> 0x0191, TryCatch #0 {all -> 0x0191, blocks: (B:39:0x00c1, B:42:0x00d9, B:44:0x00dc, B:46:0x00e0, B:48:0x00e6, B:52:0x00ef, B:64:0x0110, B:66:0x0113, B:68:0x0119, B:69:0x0127, B:71:0x012d, B:73:0x013b, B:74:0x013f, B:76:0x0161, B:78:0x0182, B:79:0x0185, B:80:0x018c, B:57:0x00f9, B:59:0x00fc, B:61:0x0102, B:62:0x010b), top: B:129:0x00c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0161 A[Catch: all -> 0x0191, TryCatch #0 {all -> 0x0191, blocks: (B:39:0x00c1, B:42:0x00d9, B:44:0x00dc, B:46:0x00e0, B:48:0x00e6, B:52:0x00ef, B:64:0x0110, B:66:0x0113, B:68:0x0119, B:69:0x0127, B:71:0x012d, B:73:0x013b, B:74:0x013f, B:76:0x0161, B:78:0x0182, B:79:0x0185, B:80:0x018c, B:57:0x00f9, B:59:0x00fc, B:61:0x0102, B:62:0x010b), top: B:129:0x00c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.amap.api.col.s.dc.b a(com.amap.api.col.s.df r14, boolean r15) throws org.json.JSONException, java.net.ProtocolException {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.s.dc.a(com.amap.api.col.s.df, boolean):com.amap.api.col.s.dc$b");
    }

    private void a(Map<String, String> map, HttpURLConnection httpURLConnection) {
        String strB;
        c cVarF;
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, str, map.get(str));
                }
            } catch (Throwable th) {
                ci.a(th, "ht", "adh");
                return;
            }
        }
        HashMap<String, String> map2 = cz.d;
        if (map2 != null) {
            for (String str2 : map2.keySet()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, str2, cz.d.get(str2));
            }
        }
        if (!this.f5159m.contains("/v3/iasdkauth") && !TextUtils.isEmpty(this.j) && bl.a(this.j)) {
            this.o = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "lct", String.valueOf(bl.c(this.j)));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "csid", this.g);
        if (a(this.u.c.e)) {
            f fVar = this.u;
            if (TextUtils.isEmpty(fVar.c.c)) {
                strB = "";
            } else {
                strB = bp.b(cv.a(fVar.c.c.getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
            }
            if (!TextUtils.isEmpty(strB)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "sip", strB);
            }
            if (bl.j && (cVarF = bl.f()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "nls", cVarF.b());
                this.u.e = cVarF;
            }
            a aVarE = bl.e();
            if (aVarE != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "nlf", aVarE.b());
                this.u.d = aVarE;
            }
        }
    }
}
