package X;

import com.bytedance.sdk.account.api.ICommonRequestApi;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.password.UpdatePasswordFragment;
import com.ss.android.ugc.aweme.user.password.UserPasswordSetStatusManager;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V0y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795130V0y implements MaybeOnSubscribe<CommonRequestResponse> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final Scene LIZLLL;
    public final Step LJ;
    public final String LJFF;

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<CommonRequestResponse> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJJJJI(this.LJFF, new AbstractC794590UzW() { // from class: X.0V0x
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                if (baseApiResponse != null) {
                    ICommonRequestApi commonRequestProxy = BDAccountDelegate.getCommonRequestProxy();
                    final C795130V0y c795130V0y = this.c;
                    String str = c795130V0y.LIZIZ;
                    Map<String, String> map = c795130V0y.LIZJ;
                    final MaybeEmitter<CommonRequestResponse> maybeEmitter = emitter;
                    commonRequestProxy.LIZIZ(str, map, new AbsApiCall<CommonRequestResponse>() { // from class: X.0V0w
                        @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                        public final void onResponse(BaseApiResponse baseApiResponse2) {
                            CommonRequestResponse commonRequestResponse = (CommonRequestResponse) baseApiResponse2;
                            if (commonRequestResponse != null) {
                                if (commonRequestResponse.success) {
                                    C795650V2y.LIZIZ(new C795640V2x(c795130V0y.LIZ.getEnterFrom(), c795130V0y.LIZ.getEnterMethod(), "", C0V5I.LIZLLL(c795130V0y.LIZ), 0, true));
                                    UserPasswordSetStatusManager.LIZJ(true);
                                    maybeEmitter.onSuccess(commonRequestResponse);
                                } else {
                                    String enterFrom = c795130V0y.LIZ.getEnterFrom();
                                    String enterMethod = c795130V0y.LIZ.getEnterMethod();
                                    int i = commonRequestResponse.error;
                                    String errorMsg = commonRequestResponse.errorMsg;
                                    Intrinsics.checkNotNullExpressionValue(errorMsg, "errorMsg");
                                    C795650V2y.LIZIZ(new C795640V2x(enterFrom, enterMethod, errorMsg, C0V5I.LIZLLL(c795130V0y.LIZ), i, false));
                                    MaybeEmitter<CommonRequestResponse> maybeEmitter2 = maybeEmitter;
                                    int i2 = commonRequestResponse.error;
                                    String str2 = commonRequestResponse.errorMsg;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    C795130V0y c795130V0y2 = c795130V0y;
                                    Scene scene = c795130V0y2.LIZLLL;
                                    Step step = c795130V0y2.LJ;
                                    JSONObject jSONObject = commonRequestResponse.data;
                                    if (jSONObject == null) {
                                        jSONObject = new JSONObject();
                                    }
                                    maybeEmitter2.onError(new NetworkException(i2, str2, scene, step, jSONObject, commonRequestResponse));
                                }
                            } else {
                                MaybeEmitter<CommonRequestResponse> maybeEmitter3 = maybeEmitter;
                                C793500Uxl c793500Uxl = NetworkException.Companion;
                                C795130V0y c795130V0y3 = c795130V0y;
                                Scene scene2 = c795130V0y3.LIZLLL;
                                Step step2 = c795130V0y3.LJ;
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
                C795130V0y c795130V0y2 = this.c;
                Scene scene = c795130V0y2.LIZLLL;
                Step step = c795130V0y2.LJ;
                c793500Uxl.getClass();
                maybeEmitter2.onError(C793500Uxl.LIZ(scene, step));
                emitter.onComplete();
            }

            @Override // X.AbstractC795540V2n
            public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
                String str;
                C795650V2y.LIZIZ(new C795640V2x(this.c.LIZ.getEnterFrom(), this.c.LIZ.getEnterMethod(), "", C0V5I.LIZLLL(this.c.LIZ), -1, false));
                MaybeEmitter<CommonRequestResponse> maybeEmitter = emitter;
                if (baseApiResponse == null || (str = baseApiResponse.errorMsg) == null) {
                    str = "";
                }
                C795130V0y c795130V0y = this.c;
                maybeEmitter.onError(new NetworkException(i, str, c795130V0y.LIZLLL, c795130V0y.LJ, null, baseApiResponse));
                emitter.onComplete();
            }
        });
    }

    public C795130V0y(UpdatePasswordFragment fragment, Scene scene, Step step, String newPassword, Map params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(newPassword, "newPassword");
        this.LIZ = fragment;
        this.LIZIZ = "/passport/password/update/";
        this.LIZJ = params;
        this.LIZLLL = scene;
        this.LJ = step;
        this.LJFF = newPassword;
    }
}
