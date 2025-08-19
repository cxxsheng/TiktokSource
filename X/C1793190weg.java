package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0weg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1793190weg {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final String LJI;
    public final Integer LJII;

    public C1793190weg(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("operationType", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "operationType");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "operationType", "String");
            }
            this.LIZIZ = null;
        }
        String str = this.LIZIZ;
        if (str != null && !str.equals("start") && !this.LIZIZ.equals("pause") && !this.LIZIZ.equals("resume") && !this.LIZIZ.equals("stop")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "operationType");
        }
        Object param2 = apiInvokeInfo.getParam("duration", Integer.class);
        if (param2 instanceof Integer) {
            this.LIZJ = (Integer) param2;
        } else {
            this.LIZJ = 60000;
        }
        Object param3 = apiInvokeInfo.getParam("sampleRate", Integer.class);
        if (param3 instanceof Integer) {
            this.LIZLLL = (Integer) param3;
        } else {
            this.LIZLLL = 8000;
        }
        Object param4 = apiInvokeInfo.getParam("encodeBitRate", Integer.class);
        if (param4 instanceof Integer) {
            this.LJ = (Integer) param4;
        } else {
            this.LJ = 48000;
        }
        Object param5 = apiInvokeInfo.getParam("numberOfChannels", Integer.class);
        if (param5 instanceof Integer) {
            this.LJFF = (Integer) param5;
        } else {
            this.LJFF = 2;
        }
        Object param6 = apiInvokeInfo.getParam("format", String.class);
        if (param6 instanceof String) {
            this.LJI = (String) param6;
        } else {
            this.LJI = null;
        }
        Object param7 = apiInvokeInfo.getParam("frameSize", Integer.class);
        if (param7 instanceof Integer) {
            this.LJII = (Integer) param7;
        } else {
            this.LJII = 8000;
        }
    }
}
