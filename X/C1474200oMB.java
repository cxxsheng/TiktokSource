package X;

import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.live.openplatform.impl.base.openapi.OpenApiErrorInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oMB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1474200oMB {
    public static C1474190oMA LIZIZ(OpenApiErrorInfo errorInfo, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        return LIZ(errorInfo.getErrorCode(), errorInfo.getErrorMsg(), jSONObject);
    }

    public static C1474190oMA LIZ(int i, String errMsg, JSONObject jSONObject) {
        OpenApiErrorInfo openApiErrorInfo;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        switch (i) {
            case 408:
                openApiErrorInfo = OpenApiErrorInfo.NET_REQUEST_TIMEOUT;
                break;
            case 10001:
            case BuildConfig.VERSION_CODE /* 10002 */:
            case 4001010:
            case 4001011:
                openApiErrorInfo = OpenApiErrorInfo.INTERNAL_ERROR;
                break;
            case 10003:
                openApiErrorInfo = OpenApiErrorInfo.SIGNATURE_ERROR;
                break;
            case 10004:
            case 4014031:
            case 4014040:
                openApiErrorInfo = OpenApiErrorInfo.DATA_NOT_EXIST;
                break;
            case 10011:
            case 4014038:
                openApiErrorInfo = OpenApiErrorInfo.INCORRECT_PARAMS;
                break;
            case 10013:
                openApiErrorInfo = OpenApiErrorInfo.INVALID_URL_PARAMS;
                break;
            case 20003:
                openApiErrorInfo = OpenApiErrorInfo.NOT_LOGIN;
                break;
            case 20087:
                openApiErrorInfo = OpenApiErrorInfo.ILLEGAL_APP_ID;
                break;
            case 40023:
                openApiErrorInfo = OpenApiErrorInfo.NET_REQUEST_RESPONSE_INCOMPATIBLE;
                break;
            case 40033:
            case 4005024:
            case 4014045:
                openApiErrorInfo = OpenApiErrorInfo.DATA_ALREADY_EXIST;
                break;
            case 41001:
                openApiErrorInfo = OpenApiErrorInfo.ACCOUNT_EXCEPTION;
                break;
            case 90203:
            case 90204:
                openApiErrorInfo = OpenApiErrorInfo.NET_REQUEST_CONCURRENCY_EXCEED_LIMIT;
                break;
            case 90504:
            case 4014047:
            case 4014048:
            case 4014052:
                openApiErrorInfo = OpenApiErrorInfo.INCORRECT_PARAMS;
                break;
            case 4008074:
                openApiErrorInfo = OpenApiErrorInfo.REWARD_REACH_LIMIT;
                break;
            case 4014016:
                openApiErrorInfo = OpenApiErrorInfo.APP_NOT_LAUNCH;
                break;
            case 4014023:
                openApiErrorInfo = OpenApiErrorInfo.USER_NOT_IN_ROOM;
                break;
            case 4014034:
                openApiErrorInfo = OpenApiErrorInfo.EXCEED_FREQ_LIMIT;
                break;
            case 4014035:
                openApiErrorInfo = OpenApiErrorInfo.SENSITIVE_WORD_DETECTED;
                break;
            case 4014036:
                openApiErrorInfo = OpenApiErrorInfo.INVALID_ACCESS_TOKEN;
                break;
            case 4014044:
                openApiErrorInfo = OpenApiErrorInfo.PAY_DIAMONDS_REACH_LIMIT;
                break;
            case 4019001:
                openApiErrorInfo = OpenApiErrorInfo.LOGIN_OUT_DATE;
                break;
            default:
                C1474190oMA c1474190oMA = new C1474190oMA(i);
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                c1474190oMA.LIZIZ = errMsg;
                c1474190oMA.LIZJ = jSONObject;
                return c1474190oMA;
        }
        if (openApiErrorInfo != null) {
            i = openApiErrorInfo.getErrorCode();
            errMsg = openApiErrorInfo.getErrorMsg();
        }
        C1474190oMA c1474190oMA2 = new C1474190oMA(i);
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        c1474190oMA2.LIZIZ = errMsg;
        c1474190oMA2.LIZJ = jSONObject;
        return c1474190oMA2;
    }
}
