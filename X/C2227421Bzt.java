package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapp.audio.background.BgAudioManagerClient;

/* renamed from: X.1Bzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227421Bzt {
    public final ApiCallbackData LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;

    public C2227421Bzt(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("type", Integer.class);
        if (param instanceof Integer) {
            this.LIZIZ = (Integer) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "type");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "type", "Integer");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("orderStatus", Integer.class);
        if (param2 instanceof Integer) {
            this.LIZJ = (Integer) param2;
        } else {
            this.LIZJ = null;
        }
        boolean z = apiInvokeInfo.getParam(BgAudioManagerClient.API_CALLBACK_ERRMSG, String.class) instanceof String;
    }
}
