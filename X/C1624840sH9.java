package X;

import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;

/* renamed from: X.0sH9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624840sH9 {
    public static C1624730sGy LIZ(Throwable th) {
        C1624730sGy c1624730sGy = new C1624730sGy();
        c1624730sGy.LIZ = -1;
        if (th instanceof CustomApiServerException) {
            CustomApiServerException customApiServerException = (CustomApiServerException) th;
            c1624730sGy.LIZ = customApiServerException.getErrorCode();
            c1624730sGy.LIZIZ = customApiServerException.getXTtLogId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CustomApiServerException(");
            sb.append(customApiServerException.getErrorMsg());
            sb.append(")");
            c1624730sGy.LIZJ = StringBuilderCache.release(sb);
        } else {
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ApiServerException(");
                sb2.append(apiServerException.getErrorMsg());
                sb2.append(")");
                c1624730sGy.LIZJ = StringBuilderCache.release(sb2);
                c1624730sGy.LIZ = apiServerException.getErrorCode();
                return c1624730sGy;
            }
            if (th instanceof ApiException) {
                ApiException apiException = (ApiException) th;
                c1624730sGy.LIZ = apiException.getErrorCode();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ApiException(");
                sb3.append(apiException.getMessage());
                sb3.append(")");
                c1624730sGy.LIZJ = StringBuilderCache.release(sb3);
                return c1624730sGy;
            }
            if (th instanceof NetworkErrorException) {
                NetworkErrorException networkErrorException = (NetworkErrorException) th;
                c1624730sGy.LIZ = networkErrorException.getStatusCode();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("NetworkErrorException(");
                sb4.append(networkErrorException.getMessage());
                sb4.append(")");
                c1624730sGy.LIZJ = StringBuilderCache.release(sb4);
                return c1624730sGy;
            }
            if (th instanceof IOException) {
                c1624730sGy.LIZ = 103;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("IOException(");
                sb5.append(th.getMessage());
                sb5.append(")");
                c1624730sGy.LIZJ = StringBuilderCache.release(sb5);
                return c1624730sGy;
            }
            if (th != null) {
                c1624730sGy.LIZJ = th.getMessage();
                return c1624730sGy;
            }
        }
        return c1624730sGy;
    }
}
