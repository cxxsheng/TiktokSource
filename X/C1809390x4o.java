package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0x4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809390x4o {
    public final ApiCallbackData LIZ;

    public C1809390x4o(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        boolean z = apiInvokeInfo.getParam("id", Long.class) instanceof Long;
        Object param = apiInvokeInfo.getParam("guid", String.class);
        if (!(param instanceof String)) {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "guid");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "guid", "String");
            }
        }
        Object param2 = apiInvokeInfo.getParam("app_name", String.class);
        if (!(param2 instanceof String)) {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "app_name");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "app_name", "String");
            }
        }
        Object param3 = apiInvokeInfo.getParam("pkg_name", String.class);
        if (!(param3 instanceof String)) {
            if (param3 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "pkg_name");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "pkg_name", "String");
            }
        }
        boolean z2 = apiInvokeInfo.getParam("icon", String.class) instanceof String;
        Object param4 = apiInvokeInfo.getParam("download_url", String.class);
        if (!(param4 instanceof String)) {
            if (param4 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "download_url");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "download_url", "String");
            }
        }
        boolean z3 = apiInvokeInfo.getParam("backup_urls", JSONArray.class) instanceof JSONArray;
        boolean z4 = apiInvokeInfo.getParam(MiPushMessage.KEY_EXTRA, JSONObject.class) instanceof JSONObject;
    }
}
