package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wre, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801230wre {
    public final String LIZ;

    public C1801230wre(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("extraData", String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = null;
        }
    }
}
