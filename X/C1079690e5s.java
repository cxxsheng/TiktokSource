package X;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;

/* renamed from: X.0e5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079690e5s {
    public static final int LIZ(Exception exc) {
        ApiException apiException;
        if ((exc instanceof ApiException) && (apiException = (ApiException) exc) != null) {
            return apiException.getErrorCode();
        }
        return -1;
    }

    public static final String LIZIZ(Exception exc) {
        ApiServerException apiServerException;
        String response;
        if ((exc instanceof ApiServerException) && (apiServerException = (ApiServerException) exc) != null && (response = apiServerException.getResponse()) != null) {
            return response;
        }
        if (exc == null) {
            return null;
        }
        return exc.getMessage();
    }

    public static final String LIZJ(Exception exc) {
        Object rawResponse;
        BaseResponse baseResponse;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        ApiServerException apiServerException;
        if ((exc instanceof ApiServerException) && (apiServerException = (ApiServerException) exc) != null) {
            rawResponse = apiServerException.getRawResponse();
        } else {
            rawResponse = null;
        }
        if (!(rawResponse instanceof BaseResponse) || (baseResponse = (BaseResponse) rawResponse) == null || (serverTimeExtra = baseResponse.extra) == null) {
            return null;
        }
        return serverTimeExtra.logid;
    }
}
