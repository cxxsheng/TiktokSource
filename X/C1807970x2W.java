package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0x2W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1807970x2W {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final JSONArray LIZLLL;
    public final JSONArray LJ;
    public final JSONArray LJFF;
    public final JSONArray LJI;
    public final JSONArray LJII;
    public final String LJIIIIZZ;
    public final JSONArray LJIIIZ;
    public final JSONArray LJIIJ;
    public final JSONObject LJIIJJI;

    public C1807970x2W(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("from", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "from");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "from", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("videoPath", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("taskIds", JSONArray.class);
        if (param3 instanceof JSONArray) {
            this.LIZLLL = (JSONArray) param3;
        } else {
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("textStickers", JSONArray.class);
        if (param4 instanceof JSONArray) {
            this.LJ = (JSONArray) param4;
        } else {
            this.LJ = null;
        }
        Object param5 = apiInvokeInfo.getParam("hashtagStickers", JSONArray.class);
        if (param5 instanceof JSONArray) {
            this.LJFF = (JSONArray) param5;
        } else {
            this.LJFF = null;
        }
        Object param6 = apiInvokeInfo.getParam("mentionStickers", JSONArray.class);
        if (param6 instanceof JSONArray) {
            this.LJI = (JSONArray) param6;
        } else {
            this.LJI = null;
        }
        Object param7 = apiInvokeInfo.getParam("customStickers", JSONArray.class);
        if (param7 instanceof JSONArray) {
            this.LJII = (JSONArray) param7;
        } else {
            this.LJII = null;
        }
        Object param8 = apiInvokeInfo.getParam(MiPushMessage.KEY_TITLE, String.class);
        if (param8 instanceof String) {
            this.LJIIIIZZ = (String) param8;
        } else {
            this.LJIIIIZZ = null;
        }
        Object param9 = apiInvokeInfo.getParam("mentionMarkers", JSONArray.class);
        if (param9 instanceof JSONArray) {
            this.LJIIIZ = (JSONArray) param9;
        } else {
            this.LJIIIZ = null;
        }
        Object param10 = apiInvokeInfo.getParam("hashtagMarkers", JSONArray.class);
        if (param10 instanceof JSONArray) {
            this.LJIIJ = (JSONArray) param10;
        } else {
            this.LJIIJ = null;
        }
        Object param11 = apiInvokeInfo.getParam(MiPushMessage.KEY_EXTRA, JSONObject.class);
        if (param11 instanceof JSONObject) {
            this.LJIIJJI = (JSONObject) param11;
        } else {
            this.LJIIJJI = null;
        }
    }
}
