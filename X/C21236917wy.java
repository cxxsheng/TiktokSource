package X;

import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17wy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21236917wy {
    public static final int LIZ(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof CustomApiServerException) {
            return ((ApiException) th).getErrorCode();
        }
        if (th instanceof HttpResponseException) {
            return ((HttpResponseException) th).getStatusCode();
        }
        if (th instanceof ApiException) {
            return ((ApiException) th).getErrorCode();
        }
        if (th instanceof NetworkErrorException) {
            return ((NetworkErrorException) th).statusCode;
        }
        return -1;
    }
}
