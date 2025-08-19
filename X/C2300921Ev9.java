package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.scene.Scene;
import org.json.JSONArray;

/* renamed from: X.1Ev9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2300921Ev9 {
    public final String LIZ;
    public final Integer LIZIZ;
    public final JSONArray LIZJ;
    public final Boolean LIZLLL;

    public C2300921Ev9(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("type", String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam(Scene.SCENE_SERVICE, Integer.class);
        if (param2 instanceof Integer) {
            this.LIZIZ = (Integer) param2;
        } else {
            this.LIZIZ = null;
        }
        Object param3 = apiInvokeInfo.getParam("contentIDs", JSONArray.class);
        if (param3 instanceof JSONArray) {
            this.LIZJ = (JSONArray) param3;
        } else {
            this.LIZJ = null;
        }
        Object param4 = apiInvokeInfo.getParam("allScene", Boolean.class);
        if (param4 instanceof Boolean) {
            this.LIZLLL = (Boolean) param4;
        } else {
            this.LIZLLL = null;
        }
    }
}
