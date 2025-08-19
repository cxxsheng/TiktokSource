package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.scene.Scene;

/* renamed from: X.1EvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2300941EvB {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Boolean LIZJ;

    public C2300941EvB(ApiInvokeInfo apiInvokeInfo) {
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
        Object param3 = apiInvokeInfo.getParam("allScene", Boolean.class);
        if (param3 instanceof Boolean) {
            this.LIZJ = (Boolean) param3;
        } else {
            this.LIZJ = null;
        }
    }
}
