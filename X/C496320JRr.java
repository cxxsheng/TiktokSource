package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0JRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496320JRr {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Boolean LJFF;
    public final Boolean LJI;

    public C496320JRr(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("schema", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "schema");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "schema", "String");
            }
            this.LIZIZ = null;
        }
        String str = this.LIZIZ;
        if (str != null && str.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "schema");
        }
        Object param2 = apiInvokeInfo.getParam("packageName", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "packageName");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "packageName", "String");
            }
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("appName", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam(MiPushMessage.KEY_DESC, String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
        } else {
            this.LJ = null;
        }
        Object param5 = apiInvokeInfo.getParam("showModal", Boolean.class);
        if (param5 instanceof Boolean) {
            this.LJFF = (Boolean) param5;
        } else {
            this.LJFF = Boolean.FALSE;
        }
        Object param6 = apiInvokeInfo.getParam("hasInstalled", Boolean.class);
        if (param6 instanceof Boolean) {
            this.LJI = (Boolean) param6;
        } else {
            this.LJI = null;
        }
    }
}
