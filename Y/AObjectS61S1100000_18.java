package Y;

import X.C0TD5;
import X.C420420GTt;
import X.C430240GnD;
import X.C740490SuS;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.shortvideo.TitleModule;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.BugfixPublishFailResponseLog;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class AObjectS61S1100000_18 implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS61S1100000_18 aObjectS61S1100000_18, Object obj) {
        TitleModule titleModule = (TitleModule) aObjectS61S1100000_18.l1;
        String str = aObjectS61S1100000_18.s0;
        titleModule.getClass();
        CreativeLoginDSLKt.LJ((C420420GTt) obj, new C430240GnD(titleModule.LIZ.getActivity(), "", "click_at_friend", C0TD5.LIZ(str).LIZ));
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS61S1100000_18 aObjectS61S1100000_18, Object obj) {
        BaseResponse.ServerTimeExtra serverTimeExtra;
        String str = aObjectS61S1100000_18.s0;
        ApiServerException apiServerException = (ApiServerException) aObjectS61S1100000_18.l1;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam(Scene.SCENE_SERVICE, str);
        eventMapBuilder.appendParam("error_code", apiServerException.getErrorCode());
        eventMapBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, apiServerException.getErrorMsg());
        Object rawResponse = apiServerException.getRawResponse();
        if ((rawResponse instanceof BaseResponse) && (serverTimeExtra = ((BaseResponse) rawResponse).extra) != null) {
            eventMapBuilder.appendParam("log_id", serverTimeExtra.logid);
        }
        if (((Boolean) BugfixPublishFailResponseLog.LIZ.getValue()).booleanValue()) {
            ToolsLogUtil.e(C740490SuS.LIZIZ, "publish_fail_response", apiServerException.getResponse());
            return null;
        }
        return null;
    }

    public AObjectS61S1100000_18(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
