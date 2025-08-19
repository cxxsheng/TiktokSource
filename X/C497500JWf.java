package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0JWf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C497500JWf {
    public final String LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;

    public C497500JWf(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("type", String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("isHighAccuracy", Boolean.class);
        if (param2 instanceof Boolean) {
            this.LIZIZ = (Boolean) param2;
        } else {
            this.LIZIZ = null;
        }
        Object param3 = apiInvokeInfo.getParam("fromH5", Boolean.class);
        if (param3 instanceof Boolean) {
            this.LIZJ = (Boolean) param3;
        } else {
            this.LIZJ = null;
        }
    }
}
