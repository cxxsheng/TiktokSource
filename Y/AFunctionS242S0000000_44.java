package Y;

import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import io.reactivex.Single;
import io.reactivex.functions.Function;

/* loaded from: classes40.dex */
public class AFunctionS242S0000000_44 implements Function {
    public final int $t;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS242S0000000_44(int i) {
        this.$t = i;
    }

    public static final Object apply$0(AFunctionS242S0000000_44 aFunctionS242S0000000_44, Object obj) {
        int errorCode;
        String errorMsg;
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            errorCode = apiServerException.getErrorCode();
            errorMsg = apiServerException.getErrorMsg();
        } else {
            errorCode = -1;
            errorMsg = "";
        }
        com.bytedance.android.live.base.exception.ApiServerException apiServerException2 = new com.bytedance.android.live.base.exception.ApiServerException(errorCode);
        apiServerException2.setErrorMsg(errorMsg);
        return Single.error(apiServerException2);
    }

    public static final Object apply$1(AFunctionS242S0000000_44 aFunctionS242S0000000_44, Object obj) {
        int errorCode;
        String errorMsg;
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            errorCode = apiServerException.getErrorCode();
            errorMsg = apiServerException.getErrorMsg();
        } else {
            errorCode = -1;
            errorMsg = "";
        }
        com.bytedance.android.live.base.exception.ApiServerException apiServerException2 = new com.bytedance.android.live.base.exception.ApiServerException(errorCode);
        apiServerException2.setErrorMsg(errorMsg);
        return Single.error(apiServerException2);
    }
}
