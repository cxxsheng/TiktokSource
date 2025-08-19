package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1803080wud {
    public final String LIZ;
    public final String LIZIZ;

    public C1803080wud(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("awemeId", String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("expand", String.class);
        if (param2 instanceof String) {
            this.LIZIZ = (String) param2;
        } else {
            this.LIZIZ = null;
        }
    }
}
