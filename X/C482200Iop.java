package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0Iop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C482200Iop {
    public final String LIZ;
    public final Long LIZIZ;

    public C482200Iop(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("phase", String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("timestamp", Long.class);
        if (param2 instanceof Long) {
            this.LIZIZ = (Long) param2;
        } else {
            this.LIZIZ = 0L;
        }
    }
}
