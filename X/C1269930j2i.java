package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.constants.CommonConstants;
import okhttp3.Interceptor;

/* renamed from: X.0j2i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269930j2i implements Interceptor {
    public static final String LIZ;
    public static String LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(CommonConstants.LIZIZ);
        sb.append("/aweme/v2/feed/");
        LIZ = StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final okhttp3.Response intercept(okhttp3.Interceptor.Chain r10) {
        /*
            r9 = this;
            long r7 = java.lang.System.currentTimeMillis()
            okhttp3.Request r4 = r10.request()
            okhttp3.HttpUrl r0 = r4.url()
            java.lang.String r6 = r0.toString()
            java.lang.String r5 = X.C1269930j2i.LIZ
            boolean r0 = r6.contains(r5)
            if (r0 == 0) goto L6f
            java.lang.String r0 = X.C1269930j2i.LIZIZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L62
            java.lang.String r0 = X.C1269930j2i.LIZIZ
            java.lang.String r1 = r6.replaceFirst(r5, r0)
        L26:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L3d
            boolean r0 = android.text.TextUtils.equals(r6, r1)
            if (r0 != 0) goto L3d
            okhttp3.Request$Builder r0 = r4.newBuilder()
            r0.url(r1)
            okhttp3.Request r4 = r0.build()
        L3d:
            long r2 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r7
            boolean r0 = X.C1269880j2d.LIZJ(r4)
            if (r0 == 0) goto L55
            boolean r0 = r6.equals(r5)
            if (r0 == 0) goto L5a
            X.0imc r1 = X.C997103oM.LIZ
            java.lang.String r0 = "url_dispatch_interceptor_duration_pre_conn"
            r1.LJ(r2, r0)
        L55:
            okhttp3.Response r0 = r10.proceed(r4)
            return r0
        L5a:
            X.0imc r1 = X.C997103oM.LIZ
            java.lang.String r0 = "url_dispatch_interceptor_duration"
            r1.LJ(r2, r0)
            goto L55
        L62:
            boolean r0 = r6.equals(r5)
            if (r0 == 0) goto L6f
            java.lang.String r1 = X.C1A3M.LIZ(r6)
            X.C1269930j2i.LIZIZ = r1
            goto L26
        L6f:
            java.lang.String r1 = X.C1A3M.LIZ(r6)
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1269930j2i.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
