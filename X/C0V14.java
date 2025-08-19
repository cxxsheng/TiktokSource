package X;

import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.lark.EnterpriseUserKeva;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V14, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V14 implements MaybeOnSubscribe<CommonRequestResponse> {
    public final C0V15 LIZ;

    public C0V14(C0V15 model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<CommonRequestResponse> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.createBDAccountApi(this.LIZ.LIZ.getContext()).LJJJJI(this.LIZ.LJFF, new AbstractC794590UzW() { // from class: X.0V13
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                if (baseApiResponse != null) {
                    final C0V15 c0v15 = this.c.LIZ;
                    final MaybeEmitter<CommonRequestResponse> maybeEmitter = emitter;
                    BDAccountDelegate.getCommonRequestProxy().LIZIZ(c0v15.LIZIZ, c0v15.LIZJ, new AbsApiCall<CommonRequestResponse>() { // from class: X.0V12
                        @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                        public final void onResponse(BaseApiResponse baseApiResponse2) {
                            CommonRequestResponse commonRequestResponse = (CommonRequestResponse) baseApiResponse2;
                            if (commonRequestResponse != null) {
                                if (commonRequestResponse.success) {
                                    C795650V2y.LIZIZ(new C795640V2x(c0v15.LIZ.getEnterFrom(), c0v15.LIZ.getEnterMethod(), 0, "", true, "biz_account_register", "initial"));
                                    Lazy lazy = EnterpriseUserKeva.LIZ;
                                    String strLIZLLL = C800460VLl.LIZLLL();
                                    Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getCurUserId(...)");
                                    EnterpriseUserKeva.LJII(1, strLIZLLL);
                                    maybeEmitter.onSuccess(commonRequestResponse);
                                } else {
                                    String enterFrom = c0v15.LIZ.getEnterFrom();
                                    String enterMethod = c0v15.LIZ.getEnterMethod();
                                    int i = commonRequestResponse.mDetailErrorCode;
                                    String str = commonRequestResponse.errorMsg;
                                    if (str == null) {
                                        str = "Unknow error";
                                    }
                                    C795650V2y.LIZIZ(new C795640V2x(enterFrom, enterMethod, i, str, false, c0v15.LIZLLL.name(), "initial"));
                                    MaybeEmitter<CommonRequestResponse> maybeEmitter2 = maybeEmitter;
                                    int i2 = commonRequestResponse.error;
                                    String str2 = commonRequestResponse.errorMsg;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    C0V15 c0v152 = c0v15;
                                    Scene scene = c0v152.LIZLLL;
                                    Step step = c0v152.LJ;
                                    JSONObject jSONObject = commonRequestResponse.data;
                                    if (jSONObject == null) {
                                        jSONObject = new JSONObject();
                                    }
                                    maybeEmitter2.onError(new NetworkException(i2, str2, scene, step, jSONObject, commonRequestResponse));
                                }
                            } else {
                                C795650V2y.LIZIZ(new C795640V2x(c0v15.LIZ.getEnterFrom(), c0v15.LIZ.getEnterMethod(), -1, "", false, "biz_account_register", "initial"));
                                MaybeEmitter<CommonRequestResponse> maybeEmitter3 = maybeEmitter;
                                C793500Uxl c793500Uxl = NetworkException.Companion;
                                C0V15 c0v153 = c0v15;
                                Scene scene2 = c0v153.LIZLLL;
                                Step step2 = c0v153.LJ;
                                c793500Uxl.getClass();
                                maybeEmitter3.onError(C793500Uxl.LIZ(scene2, step2));
                            }
                            maybeEmitter.onComplete();
                        }
                    });
                    return;
                }
                MaybeEmitter<CommonRequestResponse> maybeEmitter2 = emitter;
                C793500Uxl c793500Uxl = NetworkException.Companion;
                C0V15 c0v152 = this.c.LIZ;
                Scene scene = c0v152.LIZLLL;
                Step step = c0v152.LJ;
                c793500Uxl.getClass();
                maybeEmitter2.onError(C793500Uxl.LIZ(scene, step));
                C795650V2y.LIZIZ(new C795640V2x(this.c.LIZ.LIZ.getEnterFrom(), this.c.LIZ.LIZ.getEnterMethod(), -1, "Unknow error", false, "biz_account_register", "initial"));
                emitter.onComplete();
            }

            @Override // X.AbstractC795540V2n
            public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
                String str;
                int i2;
                String str2;
                MaybeEmitter<CommonRequestResponse> maybeEmitter = emitter;
                if (baseApiResponse == null || (str = baseApiResponse.errorMsg) == null) {
                    str = "";
                }
                C0V15 c0v15 = this.c.LIZ;
                maybeEmitter.onError(new NetworkException(i, str, c0v15.LIZLLL, c0v15.LJ, null, baseApiResponse));
                emitter.onComplete();
                String enterFrom = this.c.LIZ.LIZ.getEnterFrom();
                String enterMethod = this.c.LIZ.LIZ.getEnterMethod();
                if (baseApiResponse != null) {
                    i2 = baseApiResponse.mDetailErrorCode;
                } else {
                    i2 = -1;
                }
                if (baseApiResponse == null || (str2 = baseApiResponse.errorMsg) == null) {
                    str2 = "Unknow error";
                }
                C795650V2y.LIZIZ(new C795640V2x(enterFrom, enterMethod, i2, str2, false, "biz_account_register", "initial"));
            }
        });
    }
}
