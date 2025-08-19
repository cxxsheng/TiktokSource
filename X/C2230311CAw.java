package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1CAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2230311CAw {
    public final Boolean LIZ;

    public C2230311CAw(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("visible", Boolean.class);
        if (param instanceof Boolean) {
            this.LIZ = (Boolean) param;
        } else {
            this.LIZ = Boolean.TRUE;
        }
    }
}
