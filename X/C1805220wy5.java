package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;

/* renamed from: X.0wy5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1805220wy5 {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;

    public C1805220wy5(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("adUnitId", String.class);
        if (!(param instanceof String)) {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "adUnitId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "adUnitId", "String");
            }
        }
        Object param2 = apiInvokeInfo.getParam("type", String.class);
        if (param2 instanceof String) {
            this.LIZIZ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "type");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "type", "String");
            }
            this.LIZIZ = null;
        }
        String str = this.LIZIZ;
        if (str != null && !str.equals("create") && !this.LIZIZ.equals(TrackLoadSettingsAtom.TYPE) && !this.LIZIZ.equals("show") && !this.LIZIZ.equals("destroy")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "type");
        }
    }
}
