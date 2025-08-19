package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1ByE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226391ByE {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;
    public final Integer LJIIIZ;
    public final Integer LJIIJ;
    public final Integer LJIIJJI;
    public final Integer LJIIL;
    public final Integer LJIILIIL;

    public C2226391ByE(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("containerId", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "containerId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "containerId", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("width", Integer.class);
        if (param2 instanceof Integer) {
            this.LIZJ = (Integer) param2;
        } else {
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("width_percent", Integer.class);
        if (param3 instanceof Integer) {
            this.LIZLLL = (Integer) param3;
        } else {
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("height", Integer.class);
        if (param4 instanceof Integer) {
            this.LJ = (Integer) param4;
        } else {
            this.LJ = null;
        }
        Object param5 = apiInvokeInfo.getParam("height_percent", Integer.class);
        if (param5 instanceof Integer) {
            this.LJFF = (Integer) param5;
        } else {
            this.LJFF = null;
        }
        Object param6 = apiInvokeInfo.getParam("left", Integer.class);
        if (param6 instanceof Integer) {
            this.LJI = (Integer) param6;
        } else {
            this.LJI = null;
        }
        Object param7 = apiInvokeInfo.getParam("left_percent", Integer.class);
        if (param7 instanceof Integer) {
            this.LJII = (Integer) param7;
        } else {
            this.LJII = null;
        }
        Object param8 = apiInvokeInfo.getParam("right", Integer.class);
        if (param8 instanceof Integer) {
            this.LJIIIIZZ = (Integer) param8;
        } else {
            this.LJIIIIZZ = null;
        }
        Object param9 = apiInvokeInfo.getParam("right_percent", Integer.class);
        if (param9 instanceof Integer) {
            this.LJIIIZ = (Integer) param9;
        } else {
            this.LJIIIZ = null;
        }
        Object param10 = apiInvokeInfo.getParam("bottom", Integer.class);
        if (param10 instanceof Integer) {
            this.LJIIJ = (Integer) param10;
        } else {
            this.LJIIJ = null;
        }
        Object param11 = apiInvokeInfo.getParam("bottom_percent", Integer.class);
        if (param11 instanceof Integer) {
            this.LJIIJJI = (Integer) param11;
        } else {
            this.LJIIJJI = null;
        }
        Object param12 = apiInvokeInfo.getParam("top", Integer.class);
        if (param12 instanceof Integer) {
            this.LJIIL = (Integer) param12;
        } else {
            this.LJIIL = null;
        }
        Object param13 = apiInvokeInfo.getParam("top_percent", Integer.class);
        if (param13 instanceof Integer) {
            this.LJIILIIL = (Integer) param13;
        } else {
            this.LJIILIIL = null;
        }
    }
}
