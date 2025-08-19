package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1EuN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2300441EuN {
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;

    public C2300441EuN(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("withNormalPermission", Boolean.class);
        if (param instanceof Boolean) {
            this.LIZ = (Boolean) param;
        } else {
            this.LIZ = Boolean.TRUE;
        }
        Object param2 = apiInvokeInfo.getParam("withLifeServiceInfo", Boolean.class);
        if (param2 instanceof Boolean) {
            this.LIZIZ = (Boolean) param2;
        } else {
            this.LIZIZ = Boolean.FALSE;
        }
        Object param3 = apiInvokeInfo.getParam("withSubscriptions", Boolean.class);
        if (param3 instanceof Boolean) {
            this.LIZJ = (Boolean) param3;
        } else {
            this.LIZJ = Boolean.FALSE;
        }
    }
}
