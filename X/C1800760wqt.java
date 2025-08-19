package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wqt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1800760wqt {
    public final Boolean LIZ;
    public final Boolean LIZIZ;

    public C1800760wqt(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("isFullExit", Boolean.class);
        if (param instanceof Boolean) {
            this.LIZ = (Boolean) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("isFullExitWithRemoveTask", Boolean.class);
        if (param2 instanceof Boolean) {
            this.LIZIZ = (Boolean) param2;
        } else {
            this.LIZIZ = Boolean.FALSE;
        }
    }
}
