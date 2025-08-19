package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0JBC, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JBC {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public C0JBC(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("type", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            this.LIZIZ = "bar";
        }
        String str = this.LIZIZ;
        if (str != null && !str.equals("bar") && !this.LIZIZ.equals("tip")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "type");
        }
        Object param2 = apiInvokeInfo.getParam(MiPushMessage.KEY_CONTENT, String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("position", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            this.LIZLLL = "bottom";
        }
        String str2 = this.LIZLLL;
        if (str2 != null && !str2.equals("bottom") && !this.LIZLLL.equals("overtab")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "position");
        }
    }
}
