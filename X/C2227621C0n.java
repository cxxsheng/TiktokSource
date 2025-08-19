package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1C0n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227621C0n {
    public final String LIZ;
    public final Boolean LIZIZ;

    public C2227621C0n(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("pluginName", String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("needInstall", Boolean.class);
        if (param2 instanceof Boolean) {
            this.LIZIZ = (Boolean) param2;
        } else {
            this.LIZIZ = null;
        }
    }
}
