package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0JWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C497530JWi {
    public final String LIZ;

    public C497530JWi(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("type", String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = null;
        }
    }
}
