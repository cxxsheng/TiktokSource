package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1BwK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2225211BwK {
    public final Boolean LIZ;

    public C2225211BwK(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("animation", Boolean.class);
        if (param instanceof Boolean) {
            this.LIZ = (Boolean) param;
        } else {
            this.LIZ = Boolean.FALSE;
        }
    }
}
