package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Bzj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227321Bzj {
    public final String LIZ;

    public C2227321Bzj(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("awemeId", String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = null;
        }
    }
}
