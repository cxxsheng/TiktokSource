package X;

import Y.AObjectS61S1100000_18;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.MalformedJsonException;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import java.io.EOFException;

/* renamed from: X.0U8d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771520U8d {
    public static String LIZ(Throwable th) {
        BaseResponse.ServerTimeExtra serverTimeExtra;
        if (th instanceof ApiServerException) {
            Object rawResponse = ((ApiServerException) th).getRawResponse();
            if ((rawResponse instanceof BaseResponse) && (serverTimeExtra = ((BaseResponse) rawResponse).extra) != null) {
                return serverTimeExtra.logid;
            }
            return "";
        }
        return "";
    }

    public static int LIZIZ(String str, Throwable th) {
        int errorCode;
        if (!NetUtils.LIZJ(C2317371Fga.LIZ)) {
            errorCode = -2;
        } else {
            errorCode = -1;
        }
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            errorCode = apiServerException.getErrorCode();
            CreativeMonitorExperiment.LJII("creation_publish_service_error_mob", new AObjectS61S1100000_18(apiServerException, str, 0));
        }
        if (errorCode == -1) {
            if (th instanceof EOFException) {
                return -11001;
            }
            if (!(th instanceof JsonSyntaxException) && !(th instanceof MalformedJsonException)) {
                if (!(th instanceof CronetIOException)) {
                    return errorCode;
                }
                return -11003;
            }
            return -11002;
        }
        return errorCode;
    }
}
