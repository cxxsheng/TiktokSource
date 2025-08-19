package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0x1N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1807260x1N {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final Boolean LJIIL;
    public final JSONArray LJIILIIL;
    public final JSONObject LJIILJJIL;
    public final JSONObject LJIILL;
    public final JSONObject LJIILLIIL;

    public C1807260x1N(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("channel", String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("from", String.class);
        if (param2 instanceof String) {
            this.LIZIZ = (String) param2;
        } else {
            this.LIZIZ = null;
        }
        Object param3 = apiInvokeInfo.getParam(MiPushMessage.KEY_TITLE, String.class);
        if (param3 instanceof String) {
            this.LIZJ = (String) param3;
        } else {
            this.LIZJ = null;
        }
        Object param4 = apiInvokeInfo.getParam("desc", String.class);
        if (param4 instanceof String) {
            this.LIZLLL = (String) param4;
        } else {
            this.LIZLLL = null;
        }
        Object param5 = apiInvokeInfo.getParam("imageUrl", String.class);
        if (param5 instanceof String) {
            this.LJ = (String) param5;
        } else {
            this.LJ = null;
        }
        Object param6 = apiInvokeInfo.getParam("imMsgType", Integer.class);
        if (param6 instanceof Integer) {
            this.LJFF = (Integer) param6;
        } else {
            this.LJFF = null;
        }
        Object param7 = apiInvokeInfo.getParam("templateId", String.class);
        if (param7 instanceof String) {
            this.LJI = (String) param7;
        } else {
            this.LJI = null;
        }
        Object param8 = apiInvokeInfo.getParam("query", String.class);
        if (param8 instanceof String) {
            this.LJII = (String) param8;
        } else {
            this.LJII = null;
        }
        Object param9 = apiInvokeInfo.getParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, String.class);
        if (param9 instanceof String) {
            this.LJIIIIZZ = (String) param9;
        } else {
            this.LJIIIIZZ = null;
        }
        Object param10 = apiInvokeInfo.getParam("innerExtra", String.class);
        if (param10 instanceof String) {
            this.LJIIIZ = (String) param10;
        } else {
            this.LJIIIZ = null;
        }
        Object param11 = apiInvokeInfo.getParam("entryPath", String.class);
        if (param11 instanceof String) {
            this.LJIIJ = (String) param11;
        } else {
            this.LJIIJ = null;
        }
        Object param12 = apiInvokeInfo.getParam("linkTitle", String.class);
        if (param12 instanceof String) {
            this.LJIIJJI = (String) param12;
        } else {
            this.LJIIJJI = null;
        }
        Object param13 = apiInvokeInfo.getParam("withShareTicket", Boolean.class);
        if (param13 instanceof Boolean) {
            this.LJIIL = (Boolean) param13;
        } else {
            this.LJIIL = Boolean.FALSE;
        }
        Object param14 = apiInvokeInfo.getParam("taskIds", JSONArray.class);
        if (param14 instanceof JSONArray) {
            this.LJIILIIL = (JSONArray) param14;
        } else {
            this.LJIILIIL = null;
        }
        Object param15 = apiInvokeInfo.getParam("bdp_log_params", JSONObject.class);
        if (param15 instanceof JSONObject) {
            this.LJIILJJIL = (JSONObject) param15;
        } else {
            this.LJIILJJIL = null;
        }
        Object param16 = apiInvokeInfo.getParam("bdp_popup_schema", JSONObject.class);
        if (param16 instanceof JSONObject) {
            this.LJIILL = (JSONObject) param16;
        } else {
            this.LJIILL = null;
        }
        Object param17 = apiInvokeInfo.getParam(MiPushMessage.KEY_EXTRA, JSONObject.class);
        if (param17 instanceof JSONObject) {
            this.LJIILLIIL = (JSONObject) param17;
        } else {
            this.LJIILLIIL = null;
        }
    }
}
