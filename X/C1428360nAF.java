package X;

import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.ss.android.http.legacy.client.HttpResponseException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nAF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428360nAF {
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
