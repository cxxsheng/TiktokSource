package X;

import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HNX, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HNX {
    public static Integer LIZ(Throwable e) {
        CronetIOException cronetIOException;
        int statusCode;
        HttpResponseException httpResponseException;
        Intrinsics.checkNotNullParameter(e, "e");
        if ((e instanceof HttpResponseException) && (httpResponseException = (HttpResponseException) e) != null) {
            statusCode = httpResponseException.getStatusCode();
        } else {
            if (!(e instanceof CronetIOException) || (cronetIOException = (CronetIOException) e) == null) {
                return null;
            }
            statusCode = cronetIOException.getStatusCode();
        }
        return Integer.valueOf(statusCode);
    }
}
