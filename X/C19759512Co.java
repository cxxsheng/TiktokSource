package X;

import com.bytedance.android.gamecp.base.network.NetWorkStatusCode;
import com.bytedance.android.gamecp.base.network.exception.CustomApiServerException;
import com.bytedance.android.gamecp.base.network.response.RequestError;
import com.bytedance.android.gamecp.host_api.model.network.Extra;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.12Co, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19759512Co {
    public static void LIZ(int i, RequestError requestError, Extra extra, String str) throws CustomApiServerException {
        LIZIZ(i, requestError, GsonProtectorUtils.toJson(GsonHelper.get(), extra), str);
        throw null;
    }

    public static void LIZIZ(int i, RequestError requestError, String str, String str2) throws CustomApiServerException {
        if (requestError == null) {
            requestError = new RequestError();
            requestError.prompts = C826900WPd.LJIIJ(R.string.__res_0x7f113514);
        }
        if (i == NetWorkStatusCode.NOT_SUPPORT_FORIGNER.getValue()) {
            requestError.prompts = "";
        }
        CustomApiServerException customApiServerException = new CustomApiServerException(i, requestError.url, str2);
        customApiServerException.setErrorMsg(requestError.message);
        customApiServerException.setPrompt(requestError.prompts);
        customApiServerException.setAlert(requestError.alert);
        customApiServerException.setBlockNotice(requestError.isBlockNotice());
        customApiServerException.setExtra(str);
        throw customApiServerException;
    }
}
