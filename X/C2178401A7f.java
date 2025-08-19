package X;

import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;

/* renamed from: X.1A7f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178401A7f {
    public final Request LIZ;
    public final Response LIZIZ;

    public C2178401A7f(Request request, Response response) {
        this.LIZ = request;
        this.LIZIZ = response;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r4.cacheControl().isPrivate() == false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.squareup.okhttp.Request r3, com.squareup.okhttp.Response r4) {
        /*
            int r1 = r4.code()
            r0 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r1 == r0) goto L58
            r0 = 410(0x19a, float:5.75E-43)
            if (r1 == r0) goto L58
            r0 = 414(0x19e, float:5.8E-43)
            if (r1 == r0) goto L58
            r0 = 501(0x1f5, float:7.02E-43)
            if (r1 == r0) goto L58
            r0 = 203(0xcb, float:2.84E-43)
            if (r1 == r0) goto L58
            r0 = 204(0xcc, float:2.86E-43)
            if (r1 == r0) goto L58
            r0 = 307(0x133, float:4.3E-43)
            if (r1 == r0) goto L31
            r0 = 308(0x134, float:4.32E-43)
            if (r1 == r0) goto L58
            r0 = 404(0x194, float:5.66E-43)
            if (r1 == r0) goto L58
            r0 = 405(0x195, float:5.68E-43)
            if (r1 == r0) goto L58
            switch(r1) {
                case 300: goto L58;
                case 301: goto L58;
                case 302: goto L31;
                default: goto L30;
            }
        L30:
            return r2
        L31:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r4.header(r0)
            if (r0 != 0) goto L58
            com.squareup.okhttp.CacheControl r0 = r4.cacheControl()
            int r1 = r0.maxAgeSeconds()
            r0 = -1
            if (r1 != r0) goto L58
            com.squareup.okhttp.CacheControl r0 = r4.cacheControl()
            boolean r0 = r0.isPublic()
            if (r0 != 0) goto L58
            com.squareup.okhttp.CacheControl r0 = r4.cacheControl()
            boolean r0 = r0.isPrivate()
            if (r0 == 0) goto L30
        L58:
            com.squareup.okhttp.CacheControl r0 = r4.cacheControl()
            boolean r0 = r0.noStore()
            if (r0 != 0) goto L6d
            com.squareup.okhttp.CacheControl r0 = r3.cacheControl()
            boolean r0 = r0.noStore()
            if (r0 != 0) goto L6d
            r2 = 1
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2178401A7f.LIZ(com.squareup.okhttp.Request, com.squareup.okhttp.Response):boolean");
    }
}
