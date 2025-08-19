package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.0wg6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1794070wg6 {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;

    public C1794070wg6(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("type", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "type");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "type", "String");
            }
            this.LIZIZ = null;
        }
        String str = this.LIZIZ;
        if (str != null && !str.equals("joinRtcRoom") && !this.LIZIZ.equals("exitRtcRoom") && !this.LIZIZ.equals("changeVideoCapture") && !this.LIZIZ.equals("changeAudioCapture") && !this.LIZIZ.equals("switchCamera") && !this.LIZIZ.equals("changeStreamPublishState") && !this.LIZIZ.equals("changeStreamSubscribeState") && !this.LIZIZ.equals("changeScreenPublishState") && !this.LIZIZ.equals("changeScreenSubscribeState") && !this.LIZIZ.equals("changeUserVisibility") && !this.LIZIZ.equals("updateToken") && !this.LIZIZ.equals("setVideoEncoderConfig") && !this.LIZIZ.equals("setAudioPlaybackDevice") && !this.LIZIZ.equals("setAnsMode")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "type");
        }
        Object param2 = apiInvokeInfo.getParam("params", JSONObject.class);
        if (param2 instanceof JSONObject) {
            this.LIZJ = (JSONObject) param2;
        } else {
            this.LIZJ = null;
        }
    }
}
