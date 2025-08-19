package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0JWT, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JWT {
    public final Integer LIZ;

    public C0JWT(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("delta", Integer.class);
        if (param instanceof Integer) {
            this.LIZ = (Integer) param;
        } else {
            this.LIZ = 1;
        }
    }
}
