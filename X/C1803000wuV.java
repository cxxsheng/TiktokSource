package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0wuV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1803000wuV {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Boolean LJI;
    public final String LJII;
    public final Integer LJIIIIZZ;
    public final Long LJIIIZ;
    public final Long LJIIJ;

    public C1803000wuV(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam(MiPushMessage.KEY_TITLE, String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, MiPushMessage.KEY_TITLE);
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, MiPushMessage.KEY_TITLE, "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("startTime", Long.class);
        if (param2 instanceof Long) {
            this.LIZJ = (Long) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "startTime");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "startTime", "Long");
            }
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("endTime", Long.class);
        if (param3 instanceof Long) {
            this.LIZLLL = (Long) param3;
        } else {
            if (param3 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "endTime");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "endTime", "Long");
            }
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam(MiPushMessage.KEY_DESC, String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
        } else {
            this.LJ = null;
        }
        Object param5 = apiInvokeInfo.getParam("location", String.class);
        if (param5 instanceof String) {
            this.LJFF = (String) param5;
        } else {
            this.LJFF = null;
        }
        Object param6 = apiInvokeInfo.getParam("alarm", Boolean.class);
        if (param6 instanceof Boolean) {
            this.LJI = (Boolean) param6;
        } else {
            this.LJI = Boolean.FALSE;
        }
        Object param7 = apiInvokeInfo.getParam("repeatInterval", String.class);
        if (param7 instanceof String) {
            this.LJII = (String) param7;
        } else {
            this.LJII = "never";
        }
        Object param8 = apiInvokeInfo.getParam("repeatStep", Integer.class);
        if (param8 instanceof Integer) {
            this.LJIIIIZZ = (Integer) param8;
        } else {
            this.LJIIIIZZ = 1;
        }
        Object param9 = apiInvokeInfo.getParam("repeatEndTime", Long.class);
        if (param9 instanceof Long) {
            this.LJIIIZ = (Long) param9;
        } else {
            this.LJIIIZ = null;
        }
        Object param10 = apiInvokeInfo.getParam("alarmOffset", Long.class);
        if (param10 instanceof Long) {
            this.LJIIJ = (Long) param10;
        } else {
            this.LJIIJ = 0L;
        }
    }
}
