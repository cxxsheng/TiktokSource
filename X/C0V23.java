package X;

import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.FindPasswordFragment;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V23, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V23 implements MaybeOnSubscribe<CommonRequestResponse> {
    public final BaseAccountFlowFragment LIZ;
    public final Map<String, String> LIZIZ;
    public final Scene LIZJ;
    public final Step LIZLLL;

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<CommonRequestResponse> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.getCommonRequestProxy().LJI("/passport/user/get_brief_info_by_sms/", this.LIZIZ, new AbsApiCall<CommonRequestResponse>() { // from class: X.0V22
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                CommonRequestResponse commonRequestResponse = (CommonRequestResponse) baseApiResponse;
                if (commonRequestResponse != null) {
                    if (commonRequestResponse.success) {
                        emitter.onSuccess(commonRequestResponse);
                    } else {
                        MaybeEmitter<CommonRequestResponse> maybeEmitter = emitter;
                        int i = commonRequestResponse.error;
                        String str = commonRequestResponse.errorMsg;
                        String str2 = "";
                        if (str == null) {
                            str = "";
                        }
                        C0V23 c0v23 = this;
                        Scene scene = c0v23.LIZJ;
                        Step step = c0v23.LIZLLL;
                        JSONObject jSONObject = commonRequestResponse.data;
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        maybeEmitter.onError(new NetworkException(i, str, scene, step, jSONObject, commonRequestResponse));
                        String enterFrom = this.LIZ.getEnterFrom();
                        String enterMethod = this.LIZ.getEnterMethod();
                        Boolean bool = Boolean.FALSE;
                        Integer numValueOf = Integer.valueOf(commonRequestResponse.error);
                        String str3 = commonRequestResponse.errorMsg;
                        if (str3 != null) {
                            str2 = str3;
                        }
                        C795610V2u.LIZ("uc_forget_password_result", new C795620V2v(numValueOf, enterFrom, enterMethod, bool, "mobile_sms", str2));
                    }
                } else {
                    MaybeEmitter<CommonRequestResponse> maybeEmitter2 = emitter;
                    C793500Uxl c793500Uxl = NetworkException.Companion;
                    C0V23 c0v232 = this;
                    Scene scene2 = c0v232.LIZJ;
                    Step step2 = c0v232.LIZLLL;
                    c793500Uxl.getClass();
                    maybeEmitter2.onError(C793500Uxl.LIZ(scene2, step2));
                    C795610V2u.LIZ("uc_forget_password_result", new C795620V2v(-1, this.LIZ.getEnterFrom(), this.LIZ.getEnterMethod(), Boolean.FALSE, "mobile_sms", "no data"));
                }
                emitter.onComplete();
            }
        });
    }

    public C0V23(FindPasswordFragment fragment, Scene scene, Step step, Map params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZ = fragment;
        this.LIZIZ = params;
        this.LIZJ = scene;
        this.LIZLLL = step;
    }
}
