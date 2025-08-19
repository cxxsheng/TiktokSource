package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wqx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1800800wqx {
    public final Boolean LIZ;

    public C1800800wqx(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("keepScreenOn", Boolean.class);
        if (param instanceof Boolean) {
            this.LIZ = (Boolean) param;
        } else {
            this.LIZ = Boolean.FALSE;
        }
    }
}
