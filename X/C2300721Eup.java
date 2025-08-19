package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.1Eup, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2300721Eup {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Boolean LIZJ;
    public final Boolean LIZLLL;
    public final String LJ;

    public C2300721Eup(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("defaultValue", String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = "";
        }
        Object param2 = apiInvokeInfo.getParam("maxLength", Integer.class);
        if (param2 instanceof Integer) {
            this.LIZIZ = (Integer) param2;
        } else {
            this.LIZIZ = Integer.valueOf(UserPublishActiveness.INVALID_VALUE);
        }
        Object param3 = apiInvokeInfo.getParam("multiple", Boolean.class);
        if (param3 instanceof Boolean) {
            this.LIZJ = (Boolean) param3;
        } else {
            this.LIZJ = Boolean.FALSE;
        }
        Object param4 = apiInvokeInfo.getParam("confirmHold", Boolean.class);
        if (param4 instanceof Boolean) {
            this.LIZLLL = (Boolean) param4;
        } else {
            this.LIZLLL = Boolean.FALSE;
        }
        Object param5 = apiInvokeInfo.getParam("confirmType", String.class);
        if (param5 instanceof String) {
            this.LJ = (String) param5;
        } else {
            this.LJ = "done";
        }
    }
}
