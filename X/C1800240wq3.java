package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;

/* renamed from: X.0wq3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1800240wq3 {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;

    public C1800240wq3(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("interval", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            this.LIZIZ = LiveAudienceAvatarConfig.DEFAULT;
        }
        String str = this.LIZIZ;
        if (str != null && !str.equals("game") && !this.LIZIZ.equals("ui") && !this.LIZIZ.equals(LiveAudienceAvatarConfig.DEFAULT)) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "interval");
        }
        Object param2 = apiInvokeInfo.getParam("enable", Boolean.class);
        if (param2 instanceof Boolean) {
            this.LIZJ = (Boolean) param2;
        } else {
            this.LIZJ = Boolean.FALSE;
        }
    }
}
