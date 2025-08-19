package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0JRn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496280JRn {
    public final String LIZ;
    public final Boolean LIZIZ;

    public C496280JRn(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("appParameter", String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("getApp", Boolean.class);
        if (param2 instanceof Boolean) {
            this.LIZIZ = (Boolean) param2;
        } else {
            this.LIZIZ = Boolean.FALSE;
        }
    }
}
