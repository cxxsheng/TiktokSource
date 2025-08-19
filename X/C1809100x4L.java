package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0x4L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809100x4L {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Boolean LJ;
    public final String LJFF;
    public final String LJI;
    public final Boolean LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public C1809100x4L(ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam(MiPushMessage.KEY_TITLE, String.class);
        if (param instanceof String) {
            this.LIZ = (String) param;
        } else {
            this.LIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam(MiPushMessage.KEY_CONTENT, String.class);
        if (param2 instanceof String) {
            this.LIZIZ = (String) param2;
        } else {
            this.LIZIZ = null;
        }
        Object param3 = apiInvokeInfo.getParam("confirmText", String.class);
        if (param3 instanceof String) {
            this.LIZJ = (String) param3;
        } else {
            this.LIZJ = null;
        }
        Object param4 = apiInvokeInfo.getParam("cancelText", String.class);
        if (param4 instanceof String) {
            this.LIZLLL = (String) param4;
        } else {
            this.LIZLLL = null;
        }
        Object param5 = apiInvokeInfo.getParam("showCancel", Boolean.class);
        if (param5 instanceof Boolean) {
            this.LJ = (Boolean) param5;
        } else {
            this.LJ = Boolean.TRUE;
        }
        Object param6 = apiInvokeInfo.getParam("confirmColor", String.class);
        if (param6 instanceof String) {
            this.LJFF = (String) param6;
        } else {
            this.LJFF = null;
        }
        Object param7 = apiInvokeInfo.getParam("cancelColor", String.class);
        if (param7 instanceof String) {
            this.LJI = (String) param7;
        } else {
            this.LJI = null;
        }
        Object param8 = apiInvokeInfo.getParam("editable", Boolean.class);
        if (param8 instanceof Boolean) {
            this.LJII = (Boolean) param8;
        } else {
            this.LJII = Boolean.FALSE;
        }
        Object param9 = apiInvokeInfo.getParam("placeholderText", String.class);
        if (param9 instanceof String) {
            this.LJIIIIZZ = (String) param9;
        } else {
            this.LJIIIIZZ = null;
        }
        Object param10 = apiInvokeInfo.getParam("imageSrc", String.class);
        if (param10 instanceof String) {
            this.LJIIIZ = (String) param10;
        } else {
            this.LJIIIZ = null;
        }
    }
}
