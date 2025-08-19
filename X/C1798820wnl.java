package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wnl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1798820wnl {
    public final Boolean LIZ;

    public C1798820wnl(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("needPrivateData", Boolean.class);
        if (param instanceof Boolean) {
            this.LIZ = (Boolean) param;
        } else {
            this.LIZ = null;
        }
    }
}
