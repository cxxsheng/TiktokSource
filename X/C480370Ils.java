package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0Ils, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480370Ils {
    public final Boolean LIZ;
    public final String LIZIZ;

    public C480370Ils(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("needSession", Boolean.class);
        if (param instanceof Boolean) {
            this.LIZ = (Boolean) param;
        } else {
            this.LIZ = Boolean.FALSE;
        }
        Object param2 = apiInvokeInfo.getParam("_from", String.class);
        if (param2 instanceof String) {
            this.LIZIZ = (String) param2;
        } else {
            this.LIZIZ = null;
        }
    }
}
