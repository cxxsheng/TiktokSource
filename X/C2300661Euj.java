package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Euj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2300661Euj {
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;
    public final Integer LJ;

    public C2300661Euj(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("showConfirmBar", Boolean.class);
        if (param instanceof Boolean) {
            this.LIZ = (Boolean) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("holdKeyboard", Boolean.class);
        if (param2 instanceof Boolean) {
            this.LIZIZ = (Boolean) param2;
        } else {
            this.LIZIZ = null;
        }
        Object param3 = apiInvokeInfo.getParam("confirmType", String.class);
        if (param3 instanceof String) {
            this.LIZJ = (String) param3;
        } else {
            this.LIZJ = null;
        }
        Object param4 = apiInvokeInfo.getParam("adjustPosition", Boolean.class);
        if (param4 instanceof Boolean) {
            this.LIZLLL = (Boolean) param4;
        } else {
            this.LIZLLL = null;
        }
        Object param5 = apiInvokeInfo.getParam("bottom", Integer.class);
        if (param5 instanceof Integer) {
            this.LJ = (Integer) param5;
        } else {
            this.LJ = null;
        }
    }
}
