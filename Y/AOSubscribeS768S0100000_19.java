package Y;

import X.C0VMG;
import X.C1908290zeK;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class AOSubscribeS768S0100000_19 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<String> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS768S0100000_19(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$0(AOSubscribeS768S0100000_19 aOSubscribeS768S0100000_19, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1908290zeK) aOSubscribeS768S0100000_19.l0).getLocationAndRequest();
    }

    public static final void subscribe$1(AOSubscribeS768S0100000_19 aOSubscribeS768S0100000_19, final ObservableEmitter observableEmitter) {
        ((C0VMG) aOSubscribeS768S0100000_19.l0).getClass();
        BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/mobile/change_mobile/index_page/", new HashMap(), new AbsApiCall<CommonRequestResponse>() { // from class: X.0V7A
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                JSONObject jSONObject;
                CommonRequestResponse commonRequestResponse = (CommonRequestResponse) baseApiResponse;
                if (commonRequestResponse != null && commonRequestResponse.success && (jSONObject = commonRequestResponse.data) != null && jSONObject.optBoolean("is_new_process") && !TextUtils.isEmpty(commonRequestResponse.data.optString("url"))) {
                    observableEmitter.onNext(SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), commonRequestResponse.data.optString("url")).buildIntent());
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    c793650Uy0.LJFF("page_from", "settings");
                    c793650Uy0.LJFF("params_for_special", "uc_login");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_same_person_check", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.service.BindService", "com.ss.android.ugc.aweme.account.service.BindService$3", "onResponse", "(Lcom/bytedance/sdk/account/api/response/CommonRequestResponse;)V", "0");
                    return;
                }
                observableEmitter.onNext(null);
            }
        });
    }
}
