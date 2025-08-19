package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wer, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1793300wer {
    public final Double LIZ;
    public final Double LIZIZ;
    public final Boolean LIZJ;

    public C1793300wer(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("latitude", Double.class);
        if (param instanceof Double) {
            this.LIZ = (Double) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("longitude", Double.class);
        if (param2 instanceof Double) {
            this.LIZIZ = (Double) param2;
        } else {
            this.LIZIZ = null;
        }
        Object param3 = apiInvokeInfo.getParam("requiredName", Boolean.class);
        if (param3 instanceof Boolean) {
            this.LIZJ = (Boolean) param3;
        } else {
            this.LIZJ = null;
        }
    }
}
