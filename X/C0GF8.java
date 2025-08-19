package X;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;

/* renamed from: X.0GF8, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GF8 {
    public static final String LIZ(Exception exc) {
        ApiServerException apiServerException;
        String response;
        if (!(exc instanceof ApiServerException) || (apiServerException = (ApiServerException) exc) == null || (response = apiServerException.getResponse()) == null) {
            return exc.getMessage();
        }
        return response;
    }

    public static final String LIZIZ(Exception exc) {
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
