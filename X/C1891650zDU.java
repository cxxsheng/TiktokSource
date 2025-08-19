package X;

import com.bytedance.android.xferrari.network.XQCall;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.mime.TypedInput;

/* renamed from: X.0zDU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1891650zDU implements XQCall<C1827040xXH> {
    public final Call<TypedInput> LIZ;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x00a3, TryCatch #0 {Exception -> 0x00a3, blocks: (B:2:0x0000, B:4:0x000d, B:11:0x0025, B:13:0x0029, B:21:0x006e, B:23:0x0079, B:24:0x007d, B:26:0x0084, B:27:0x0089, B:14:0x0030, B:16:0x0036, B:17:0x0044, B:18:0x0051, B:20:0x0057, B:28:0x008e, B:30:0x009f, B:5:0x0014, B:7:0x001a), top: B:42:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057 A[Catch: Exception -> 0x00a3, LOOP:1: B:18:0x0051->B:20:0x0057, LOOP_END, TryCatch #0 {Exception -> 0x00a3, blocks: (B:2:0x0000, B:4:0x000d, B:11:0x0025, B:13:0x0029, B:21:0x006e, B:23:0x0079, B:24:0x007d, B:26:0x0084, B:27:0x0089, B:14:0x0030, B:16:0x0036, B:17:0x0044, B:18:0x0051, B:20:0x0057, B:28:0x008e, B:30:0x009f, B:5:0x0014, B:7:0x001a), top: B:42:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f A[Catch: Exception -> 0x00a3, TryCatch #0 {Exception -> 0x00a3, blocks: (B:2:0x0000, B:4:0x000d, B:11:0x0025, B:13:0x0029, B:21:0x006e, B:23:0x0079, B:24:0x007d, B:26:0x0084, B:27:0x0089, B:14:0x0030, B:16:0x0036, B:17:0x0044, B:18:0x0051, B:20:0x0057, B:28:0x008e, B:30:0x009f, B:5:0x0014, B:7:0x001a), top: B:42:0x0000 }] */
    @Override // com.bytedance.android.xferrari.network.XQCall
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1827040xXH execute() throws java.lang.Exception {
        /*
            r8 = this;
            com.bytedance.retrofit2.Call<com.bytedance.retrofit2.mime.TypedInput> r0 = r8.LIZ     // Catch: java.lang.Exception -> La3
            com.bytedance.retrofit2.SsResponse r7 = r0.execute()     // Catch: java.lang.Exception -> La3
            java.lang.Object r0 = r7.body()     // Catch: java.lang.Exception -> La3
            r6 = 0
            if (r0 == 0) goto L14
            java.lang.Object r5 = r7.body()     // Catch: java.lang.Exception -> La3
            com.bytedance.retrofit2.mime.TypedInput r5 = (com.bytedance.retrofit2.mime.TypedInput) r5     // Catch: java.lang.Exception -> La3
            goto L20
        L14:
            com.bytedance.retrofit2.mime.TypedInput r0 = r7.errorBody()     // Catch: java.lang.Exception -> La3
            if (r0 == 0) goto L23
            java.lang.Object r5 = r7.body()     // Catch: java.lang.Exception -> La3
            com.bytedance.retrofit2.mime.TypedInput r5 = (com.bytedance.retrofit2.mime.TypedInput) r5     // Catch: java.lang.Exception -> La3
        L20:
            if (r5 == 0) goto L30
            goto L25
        L23:
            r5 = r6
            goto L30
        L25:
            boolean r0 = r5 instanceof com.bytedance.retrofit2.mime.TypedByteArray     // Catch: java.lang.Exception -> La3
            if (r0 == 0) goto L6e
            r0 = r5
            com.bytedance.retrofit2.mime.TypedByteArray r0 = (com.bytedance.retrofit2.mime.TypedByteArray) r0     // Catch: java.lang.Exception -> La3
            byte[] r6 = r0.getBytes()     // Catch: java.lang.Exception -> La3
        L30:
            com.bytedance.retrofit2.client.Response r0 = r7.raw()     // Catch: java.lang.Exception -> La3
            if (r0 == 0) goto L44
            com.bytedance.retrofit2.client.Response r0 = r7.raw()     // Catch: java.lang.Exception -> La3
            r0.getReason()     // Catch: java.lang.Exception -> La3
            com.bytedance.retrofit2.client.Response r0 = r7.raw()     // Catch: java.lang.Exception -> La3
            r0.getUrl()     // Catch: java.lang.Exception -> La3
        L44:
            java.util.List r0 = r7.headers()     // Catch: java.lang.Exception -> La3
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Exception -> La3
            r4.<init>()     // Catch: java.lang.Exception -> La3
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Exception -> La3
        L51:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Exception -> La3
            if (r0 == 0) goto L8e
            java.lang.Object r0 = r3.next()     // Catch: java.lang.Exception -> La3
            com.bytedance.retrofit2.client.Header r0 = (com.bytedance.retrofit2.client.Header) r0     // Catch: java.lang.Exception -> La3
            com.bytedance.android.xferrari.network.XQNameValuePair r2 = new com.bytedance.android.xferrari.network.XQNameValuePair     // Catch: java.lang.Exception -> La3
            java.lang.String r1 = r0.getName()     // Catch: java.lang.Exception -> La3
            java.lang.String r0 = r0.getValue()     // Catch: java.lang.Exception -> La3
            r2.<init>(r1, r0)     // Catch: java.lang.Exception -> La3
            r4.add(r2)     // Catch: java.lang.Exception -> La3
            goto L51
        L6e:
            java.io.InputStream r4 = r5.in()     // Catch: java.lang.Exception -> La3
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Exception -> La3
            r3.<init>()     // Catch: java.lang.Exception -> La3
            if (r4 == 0) goto L89
            r0 = 4096(0x1000, float:5.74E-42)
            byte[] r2 = new byte[r0]     // Catch: java.lang.Exception -> La3
        L7d:
            int r1 = r4.read(r2)     // Catch: java.lang.Exception -> La3
            r0 = -1
            if (r1 == r0) goto L89
            r0 = 0
            r3.write(r2, r0, r1)     // Catch: java.lang.Exception -> La3
            goto L7d
        L89:
            byte[] r6 = r3.toByteArray()     // Catch: java.lang.Exception -> La3
            goto L30
        L8e:
            X.0xXH r1 = new X.0xXH     // Catch: java.lang.Exception -> La3
            r1.<init>()     // Catch: java.lang.Exception -> La3
            int r0 = r7.code()     // Catch: java.lang.Exception -> La3
            r1.LIZ = r0     // Catch: java.lang.Exception -> La3
            r1.LIZIZ = r4     // Catch: java.lang.Exception -> La3
            r1.LIZJ = r6     // Catch: java.lang.Exception -> La3
            if (r5 == 0) goto La2
            r5.mimeType()     // Catch: java.lang.Exception -> La3
        La2:
            return r1
        La3:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.x.im.n.xqh"
            java.lang.String r2 = "exe"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            boolean r0 = r4 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
            if (r0 != 0) goto Lc1
            boolean r0 = r4 instanceof java.io.IOException
            if (r0 == 0) goto Lbb
            throw r4
        Lbb:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r4)
            throw r0
        Lc1:
            com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r4 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r4
            com.bytedance.android.xferrari.network.XQNetworkException r3 = new com.bytedance.android.xferrari.network.XQNetworkException
            int r2 = r4.getStatusCode()
            int r1 = r4.getCronetInternalErrorCode()
            java.lang.String r0 = r4.getMessage()
            r3.<init>(r2, r1, r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1891650zDU.execute():java.lang.Object");
    }

    public C1891650zDU(Call<TypedInput> call) {
        this.LIZ = call;
    }
}
