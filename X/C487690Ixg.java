package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.scene.Scene;

/* renamed from: X.0Ixg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C487690Ixg {
    public final String LIZ;
    public final String LIZIZ;

    public C487690Ixg(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam(Scene.SCENE_SERVICE, String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("clue_component_id", String.class);
        if (param2 instanceof String) {
            this.LIZIZ = (String) param2;
        } else {
            this.LIZIZ = null;
        }
    }
}
