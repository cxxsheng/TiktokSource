package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Bw8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2225091Bw8 {
    public final String LIZ;

    public C2225091Bw8(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("protocolPath", String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = null;
        }
    }
}
