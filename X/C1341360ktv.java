package X;

import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ktv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1341360ktv {
    public static final String LIZIZ(Throwable th) {
        Throwable cause;
        if ((th instanceof ExecutionException) && (cause = th.getCause()) != null) {
            th = cause;
        }
        if (th instanceof ApiServerException) {
            return ((ApiServerException) th).getErrorMsg();
        }
        return String.valueOf(th);
    }

    public static final String LIZJ(Throwable th) {
        if (th == null) {
            return "unknow";
        }
        while (th.getCause() != null) {
            th = th.getCause();
            Intrinsics.checkNotNull(th);
        }
        String simpleName = th.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Integer LIZ(java.lang.Throwable r3) {
        /*
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.base.api.exceptions.ApiException
            r2 = 0
            if (r0 == 0) goto L47
            r0 = r3
            com.ss.android.ugc.aweme.base.api.exceptions.ApiException r0 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r0
            int r0 = r0.getErrorCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L10:
            if (r0 != 0) goto L67
        L12:
            if (r3 == 0) goto L45
            java.lang.Throwable r1 = r3.getCause()
        L18:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.base.api.exceptions.ApiException
            if (r0 == 0) goto L27
            com.ss.android.ugc.aweme.base.api.exceptions.ApiException r1 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r1
            int r0 = r1.getErrorCode()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L26:
            return r2
        L27:
            boolean r0 = r1 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
            if (r0 == 0) goto L36
            com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r1 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r1
            int r0 = r1.getStatusCode()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            return r2
        L36:
            boolean r0 = r1 instanceof com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException
            if (r0 == 0) goto L26
            com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException r1 = (com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException) r1
            int r0 = r1.getStatusCode()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            return r2
        L45:
            r1 = r2
            goto L18
        L47:
            boolean r0 = r3 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
            if (r0 == 0) goto L57
            r0 = r3
            com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r0 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r0
            int r0 = r0.getStatusCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L10
        L57:
            boolean r0 = r3 instanceof com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException
            if (r0 == 0) goto L12
            r0 = r3
            com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException r0 = (com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException) r0
            int r0 = r0.getStatusCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L10
        L67:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1341360ktv.LIZ(java.lang.Throwable):java.lang.Integer");
    }
}
