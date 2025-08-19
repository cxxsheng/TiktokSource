package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391370FGa {
    public static final String LIZ(Throwable th) {
        BaseResponse baseResponse;
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof ApiServerException) {
            StringBuilder sb = new StringBuilder();
            sb.append(th.getClass().getSimpleName());
            sb.append(": ");
            Object rawResponse = ((ApiServerException) th).getRawResponse();
            String strRelease = null;
            if ((rawResponse instanceof BaseResponse) && (baseResponse = (BaseResponse) rawResponse) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("status:");
                sb2.append(baseResponse.error_code);
                sb2.append(", msg:");
                sb2.append(baseResponse.status_msg);
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
            return sb.toString();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(' ');
        sb3.append(th.getClass().getSimpleName());
        sb3.append(": ");
        sb3.append(th.getMessage());
        return StringBuilderCache.release(sb3);
    }
}
