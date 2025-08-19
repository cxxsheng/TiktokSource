package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Bz8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226951Bz8 {
    public final String LIZ;

    public C2226951Bz8(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("containerId", String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = null;
        }
    }
}
