package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0JVg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C497250JVg {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C497250JVg(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("message", String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("cancelText", String.class);
        if (param2 instanceof String) {
            this.LIZIZ = (String) param2;
        } else {
            this.LIZIZ = null;
        }
        Object param3 = apiInvokeInfo.getParam("confirmText", String.class);
        if (param3 instanceof String) {
            this.LIZJ = (String) param3;
        } else {
            this.LIZJ = null;
        }
    }
}
