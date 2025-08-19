package X;

import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.lark.EnterpriseUserKeva;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.password.VerifyPasswordFragment;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V10, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V10 implements MaybeOnSubscribe<CommonRequestResponse> {
    public final BaseAccountFlowFragment LIZ;
    public final Scene LIZIZ;
    public final Step LIZJ;
    public final Map<String, String> LIZLLL;

    public static String LIZ() {
        if (AccountProxyService.userService().getOperatorUserInfo().LJFF()) {
            return "reset";
        }
        return "initial";
    }

    public final String LIZIZ() {
        String strLIZLLL = C0V5I.LIZLLL(this.LIZ);
        if (strLIZLLL.length() <= 0) {
            return this.LIZIZ.name();
        }
        return strLIZLLL;
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<CommonRequestResponse> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/staff_relation_password/change/", this.LIZLLL, new AbsApiCall<CommonRequestResponse>() { // from class: X.0V0z
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                CommonRequestResponse commonRequestResponse = (CommonRequestResponse) baseApiResponse;
                if (commonRequestResponse != null) {
                    if (commonRequestResponse.success) {
                        C0VHP.LIZJ(0, commonRequestResponse.error);
                        String enterFrom = this.c.LIZ.getEnterFrom();
                        String enterMethod = this.c.LIZ.getEnterMethod();
                        String strLIZIZ = this.c.LIZIZ();
                        this.c.getClass();
                        C795650V2y.LIZIZ(new C795640V2x(enterFrom, enterMethod, 0, "", true, strLIZIZ, C0V10.LIZ()));
                        Lazy lazy = EnterpriseUserKeva.LIZ;
                        String strLIZLLL = C800460VLl.LIZLLL();
                        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getCurUserId(...)");
                        EnterpriseUserKeva.LJII(1, strLIZLLL);
                        emitter.onSuccess(commonRequestResponse);
                    } else {
                        C0VHP.LIZJ(1, commonRequestResponse.mDetailErrorCode);
                        String enterFrom2 = this.c.LIZ.getEnterFrom();
                        String enterMethod2 = this.c.LIZ.getEnterMethod();
                        int i = commonRequestResponse.mDetailErrorCode;
                        String str = commonRequestResponse.errorMsg;
                        if (str == null) {
                            str = "Unknow error";
                        }
                        String strLIZIZ2 = this.c.LIZIZ();
                        this.c.getClass();
                        C795650V2y.LIZIZ(new C795640V2x(enterFrom2, enterMethod2, i, str, false, strLIZIZ2, C0V10.LIZ()));
                        MaybeEmitter<CommonRequestResponse> maybeEmitter = emitter;
                        int i2 = commonRequestResponse.error;
                        String str2 = commonRequestResponse.errorMsg;
                        if (str2 == null) {
                            str2 = "";
                        }
                        C0V10 c0v10 = this.c;
                        Scene scene = c0v10.LIZIZ;
                        Step step = c0v10.LIZJ;
                        JSONObject jSONObject = commonRequestResponse.data;
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        maybeEmitter.onError(new NetworkException(i2, str2, scene, step, jSONObject, commonRequestResponse));
                    }
                } else {
                    C0VHP.LIZJ(1, -1);
                    String enterFrom3 = this.c.LIZ.getEnterFrom();
                    String enterMethod3 = this.c.LIZ.getEnterMethod();
                    String strLIZIZ3 = this.c.LIZIZ();
                    this.c.getClass();
                    C795650V2y.LIZIZ(new C795640V2x(enterFrom3, enterMethod3, -1, "", false, strLIZIZ3, C0V10.LIZ()));
                    MaybeEmitter<CommonRequestResponse> maybeEmitter2 = emitter;
                    C793500Uxl c793500Uxl = NetworkException.Companion;
                    C0V10 c0v102 = this.c;
                    Scene scene2 = c0v102.LIZIZ;
                    Step step2 = c0v102.LIZJ;
                    c793500Uxl.getClass();
                    maybeEmitter2.onError(C793500Uxl.LIZ(scene2, step2));
                }
                emitter.onComplete();
            }
        });
    }

    public C0V10(VerifyPasswordFragment fragment, Scene scene, Step step, Map params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = fragment;
        this.LIZIZ = scene;
        this.LIZJ = step;
        this.LIZLLL = params;
    }
}
