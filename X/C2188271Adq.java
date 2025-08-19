package X;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.base.StatusInfo;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Adq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188271Adq {
    public static final Pair<Integer, BaseResponse> LIZJ(Throwable th) {
        Throwable cause;
        ApiServerException apiServerException;
        Object obj = null;
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException2 = (ApiServerException) th;
            Integer numValueOf = Integer.valueOf(apiServerException2.getErrorCode());
            Object rawResponse = apiServerException2.getRawResponse();
            if (rawResponse instanceof BaseResponse) {
                obj = rawResponse;
            }
            return TuplesKt.to(numValueOf, obj);
        }
        if (th != null) {
            cause = th.getCause();
        } else {
            cause = null;
        }
        if ((cause instanceof ApiServerException) && (apiServerException = (ApiServerException) cause) != null) {
            Integer numValueOf2 = Integer.valueOf(apiServerException.getErrorCode());
            Object rawResponse2 = apiServerException.getRawResponse();
            if (rawResponse2 instanceof BaseResponse) {
                obj = rawResponse2;
            }
            return TuplesKt.to(numValueOf2, obj);
        }
        return TuplesKt.to(0, null);
    }

    public static final int LIZ(int i, Throwable th) {
        ApiException apiException;
        if (th instanceof ApiServerException) {
            return ((ApiException) th).getErrorCode();
        }
        Throwable cause = null;
        if (th != null) {
            cause = th.getCause();
        }
        if ((cause instanceof ApiServerException) && (apiException = (ApiException) cause) != null) {
            return apiException.getErrorCode();
        }
        return i;
    }

    public static final String LIZIZ(String defaultMsg, Throwable th) {
        ApiServerException apiServerException;
        LunaBaseResponse lunaBaseResponse;
        StatusInfo statusInfo;
        String statusMsg;
        Intrinsics.checkNotNullParameter(defaultMsg, "defaultMsg");
        Throwable cause = null;
        if (th instanceof ApiServerException) {
            String errorMsg = ((ApiServerException) th).getErrorMsg();
            if (errorMsg != null && errorMsg.length() > 0) {
                return errorMsg;
            }
            return defaultMsg;
        }
        if (th != null) {
            cause = th.getCause();
        }
        if ((cause instanceof ApiServerException) && (apiServerException = (ApiServerException) cause) != null) {
            Object rawResponse = apiServerException.getRawResponse();
            if ((rawResponse instanceof LunaBaseResponse) && (lunaBaseResponse = (LunaBaseResponse) rawResponse) != null && (statusInfo = lunaBaseResponse.getStatusInfo()) != null && (statusMsg = statusInfo.getStatusMsg()) != null && statusMsg.length() > 0) {
                return statusMsg;
            }
            return defaultMsg;
        }
        return defaultMsg;
    }
}
