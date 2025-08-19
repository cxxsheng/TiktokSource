package com.alipay.android.phone.mrpc.core;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.URL;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.client.CookieStore;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.AbstractHttpEntity;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.BasicCookieStore;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public final class q implements Callable<u> {
    public static final HttpRequestRetryHandler e = new ad();
    public l a;
    public Context b;
    public o c;
    public String d;
    public HttpUriRequest f;
    public CookieManager i;
    public AbstractHttpEntity j;
    public HttpHost k;
    public URL l;
    public String q;
    public HttpContext g = new BasicHttpContext();
    public CookieStore h = new BasicCookieStore();

    /* renamed from: m, reason: collision with root package name */
    public int f5136m = 0;
    public boolean n = false;
    public boolean o = false;
    public String p = null;

    public q(l lVar, o oVar) {
        this.a = lVar;
        this.b = lVar.a;
        this.c = oVar;
    }

    public static long a(String[] strArr) {
        String str;
        for (int i = 0; i < strArr.length; i++) {
            if ("max-age".equalsIgnoreCase(strArr[i]) && (str = strArr[i + 1]) != null) {
                try {
                    return Long.parseLong(str);
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        return 0L;
    }

    public static HttpUrlHeader a(HttpResponse httpResponse) {
        HttpUrlHeader httpUrlHeader = new HttpUrlHeader();
        for (Header header : httpResponse.getAllHeaders()) {
            httpUrlHeader.setHead(header.getName(), header.getValue());
        }
        return httpUrlHeader;
    }

    private u a(HttpResponse httpResponse, int i, String str) throws IOException {
        String str2;
        ThreadMethodProxy.currentThread().getId();
        HttpEntity entity = httpResponse.getEntity();
        String str3 = null;
        if (entity == null) {
            httpResponse.getStatusLine().getStatusCode();
            return null;
        }
        if (httpResponse.getStatusLine().getStatusCode() != 200) {
            return null;
        }
        ThreadMethodProxy.currentThread().getId();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            a(entity, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            this.o = false;
            this.a.c(System.currentTimeMillis() - jCurrentTimeMillis);
            this.a.a(byteArray.length);
            p pVar = new p(a(httpResponse), i, str, byteArray);
            long jB = b(httpResponse);
            Header contentType = httpResponse.getEntity().getContentType();
            if (contentType != null) {
                HashMap<String, String> mapA = a(contentType.getValue());
                str3 = mapA.get("charset");
                str2 = mapA.get("Content-Type");
            } else {
                str2 = null;
            }
            pVar.b(str2);
            pVar.a(str3);
            pVar.a(System.currentTimeMillis());
            pVar.b(jB);
            try {
                byteArrayOutputStream.close();
                return pVar;
            } catch (IOException e2) {
                throw new RuntimeException("ArrayOutputStream close error!", e2.getCause());
            }
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
                throw th;
            } catch (IOException e3) {
                throw new RuntimeException("ArrayOutputStream close error!", e3.getCause());
            }
        }
    }

    public static HashMap<String, String> a(String str) {
        HashMap<String, String> map = new HashMap<>();
        for (String str2 : str.split(";")) {
            String[] strArrSplit = str2.indexOf(61) == -1 ? new String[]{"Content-Type", str2} : str2.split("=");
            map.put(strArrSplit[0], strArrSplit[1]);
        }
        return map;
    }

    private void a(HttpEntity httpEntity, OutputStream outputStream) throws IllegalStateException, IOException {
        InputStream inputStreamA = b.a(httpEntity);
        httpEntity.getContentLength();
        try {
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int i = inputStreamA.read(bArr);
                    if (i == -1 || this.c.h()) {
                        break;
                    }
                    outputStream.write(bArr, 0, i);
                    this.c.f();
                }
                outputStream.flush();
            } catch (Exception e2) {
                e2.getCause();
                throw new IOException(O.C("HttpWorker Request Error!", e2.getLocalizedMessage()));
            }
        } finally {
            r.a(inputStreamA);
        }
    }

    public static long b(HttpResponse httpResponse) {
        Header firstHeader = httpResponse.getFirstHeader("Cache-Control");
        if (firstHeader != null) {
            String[] strArrSplit = firstHeader.getValue().split("=");
            if (strArrSplit.length >= 2) {
                try {
                    return a(strArrSplit);
                } catch (NumberFormatException unused) {
                }
            }
        }
        Header firstHeader2 = httpResponse.getFirstHeader("Expires");
        if (firstHeader2 != null) {
            return b.b(firstHeader2.getValue()) - System.currentTimeMillis();
        }
        return 0L;
    }

    private URI b() {
        String strA = this.c.a();
        String str = this.d;
        if (str != null) {
            strA = str;
        } else if (strA == null) {
            throw new RuntimeException("url should not be null");
        }
        return new URI(strA);
    }

    private HttpUriRequest c() {
        HttpUriRequest httpUriRequest = this.f;
        if (httpUriRequest != null) {
            return httpUriRequest;
        }
        if (this.j == null) {
            byte[] bArrB = this.c.b();
            String strB = this.c.b("gzip");
            if (bArrB != null) {
                if (TextUtils.equals(strB, "true")) {
                    this.j = b.a(bArrB);
                } else {
                    this.j = new ByteArrayEntity(bArrB);
                }
                this.j.setContentType(this.c.c());
            }
        }
        AbstractHttpEntity abstractHttpEntity = this.j;
        if (abstractHttpEntity != null) {
            HttpPost httpPost = new HttpPost(b());
            httpPost.setEntity(abstractHttpEntity);
            this.f = httpPost;
        } else {
            this.f = new HttpGet(b());
        }
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0227: INVOKE (r0 I:com.alipay.android.phone.mrpc.core.q) DIRECT call: com.alipay.android.phone.mrpc.core.q.e():void A[MD:():void (m)], block:B:86:0x0227 */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0237: INVOKE (r0 I:com.alipay.android.phone.mrpc.core.q) DIRECT call: com.alipay.android.phone.mrpc.core.q.e():void A[MD:():void (m)], block:B:92:0x0237 */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0265: INVOKE (r0 I:com.alipay.android.phone.mrpc.core.q) DIRECT call: com.alipay.android.phone.mrpc.core.q.e():void A[MD:():void (m)], block:B:100:0x0265 */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0285: INVOKE (r0 I:com.alipay.android.phone.mrpc.core.q) DIRECT call: com.alipay.android.phone.mrpc.core.q.e():void A[MD:():void (m)], block:B:106:0x0285 */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x02a7: INVOKE (r0 I:com.alipay.android.phone.mrpc.core.q) DIRECT call: com.alipay.android.phone.mrpc.core.q.e():void A[MD:():void (m)], block:B:112:0x02a7 */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x02c6: INVOKE (r0 I:com.alipay.android.phone.mrpc.core.q) DIRECT call: com.alipay.android.phone.mrpc.core.q.e():void A[MD:():void (m)], block:B:118:0x02c6 */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x02e7: INVOKE (r0 I:com.alipay.android.phone.mrpc.core.q) DIRECT call: com.alipay.android.phone.mrpc.core.q.e():void A[MD:():void (m)], block:B:124:0x02e7 */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0308: INVOKE (r0 I:com.alipay.android.phone.mrpc.core.q) DIRECT call: com.alipay.android.phone.mrpc.core.q.e():void A[MD:():void (m)], block:B:130:0x0308 */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0328: INVOKE (r0 I:com.alipay.android.phone.mrpc.core.q) DIRECT call: com.alipay.android.phone.mrpc.core.q.e():void A[MD:():void (m)], block:B:136:0x0328 */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0348: INVOKE (r0 I:com.alipay.android.phone.mrpc.core.q) DIRECT call: com.alipay.android.phone.mrpc.core.q.e():void A[MD:():void (m)], block:B:142:0x0348 */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0368: INVOKE (r0 I:com.alipay.android.phone.mrpc.core.q) DIRECT call: com.alipay.android.phone.mrpc.core.q.e():void A[MD:():void (m)], block:B:148:0x0368 */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0388: INVOKE (r0 I:com.alipay.android.phone.mrpc.core.q) DIRECT call: com.alipay.android.phone.mrpc.core.q.e():void A[MD:():void (m)], block:B:154:0x0388 */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x03b5: INVOKE (r0 I:com.alipay.android.phone.mrpc.core.q) DIRECT call: com.alipay.android.phone.mrpc.core.q.e():void A[MD:():void (m)], block:B:163:0x03b5 */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01a2  */
    @Override // java.util.concurrent.Callable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.alipay.android.phone.mrpc.core.u call() throws com.alipay.android.phone.mrpc.core.HttpException, java.lang.UnsupportedOperationException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 970
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.android.phone.mrpc.core.q.call():com.alipay.android.phone.mrpc.core.u");
    }

    private void e() throws UnsupportedOperationException {
        HttpUriRequest httpUriRequest = this.f;
        if (httpUriRequest != null) {
            httpUriRequest.abort();
        }
    }

    private String f() {
        if (!TextUtils.isEmpty(this.q)) {
            return this.q;
        }
        String strB = this.c.b("operationType");
        this.q = strB;
        return strB;
    }

    private int g() {
        URL urlH = h();
        return urlH.getPort() == -1 ? urlH.getDefaultPort() : urlH.getPort();
    }

    private URL h() {
        URL url = this.l;
        if (url != null) {
            return url;
        }
        URL url2 = new URL(this.c.a());
        this.l = url2;
        return url2;
    }

    private CookieManager i() {
        CookieManager cookieManager = this.i;
        if (cookieManager != null) {
            return cookieManager;
        }
        CookieManager cookieManager2 = CookieManager.getInstance();
        this.i = cookieManager2;
        return cookieManager2;
    }

    public final o a() {
        return this.c;
    }
}
