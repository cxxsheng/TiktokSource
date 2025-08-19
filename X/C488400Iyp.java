package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* renamed from: X.0Iyp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488400Iyp {
    public final String LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;

    public C488400Iyp(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam(MiPushMessage.KEY_TITLE, String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, String.class);
        if (param2 instanceof String) {
            this.LIZIZ = (String) param2;
        } else {
            this.LIZIZ = null;
        }
        Object param3 = apiInvokeInfo.getParam(MiPushMessage.KEY_EXTRA, JSONObject.class);
        if (param3 instanceof JSONObject) {
            this.LIZJ = (JSONObject) param3;
        } else {
            this.LIZJ = null;
        }
    }
}
