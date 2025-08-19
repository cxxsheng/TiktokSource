package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wqB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1800320wqB {
    public final Integer LIZ;

    public C1800320wqB(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("interval", Integer.class);
        if (param instanceof Integer) {
            this.LIZ = (Integer) param;
        } else {
            this.LIZ = null;
        }
    }
}
