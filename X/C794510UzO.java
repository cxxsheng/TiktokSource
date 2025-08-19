package X;

import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.ResetPasswordByTicketFragment;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0UzO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794510UzO implements MaybeOnSubscribe<CommonRequestResponse> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<CommonRequestResponse> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJJJJI(this.LIZIZ, new AbstractC794590UzW() { // from class: X.0UzN
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                if (baseApiResponse != null) {
                    C794510UzO c794510UzO = this.c;
                    final MaybeEmitter<CommonRequestResponse> maybeEmitter = emitter;
                    c794510UzO.getClass();
                    BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/staff_relation_password/reset_by_ticket/", c794510UzO.LIZJ, new AbsApiCall<CommonRequestResponse>() { // from class: X.0UzF
                        @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                        public final void onResponse(BaseApiResponse baseApiResponse2) {
                            JSONObject jSONObjectOptJSONObject;
                            if (baseApiResponse2 != null) {
                                if (baseApiResponse2.success) {
                                    maybeEmitter.onSuccess(baseApiResponse2);
                                    C0VHP.LJ(0, 0, "");
                                } else {
                                    MaybeEmitter<CommonRequestResponse> maybeEmitter2 = maybeEmitter;
                                    int i = baseApiResponse2.error;
                                    String str = baseApiResponse2.errorMsg;
                                    Scene scene = Scene.LOGIN;
                                    Step step = Step.RESET_PASSWORD_BY_TICKET;
                                    JSONObject jSONObject = baseApiResponse2.result;
                                    if (jSONObject != null) {
                                        jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                                    } else {
                                        jSONObjectOptJSONObject = null;
                                    }
                                    maybeEmitter2.onError(new NetworkException(i, str, scene, step, jSONObjectOptJSONObject, baseApiResponse2));
                                    int i2 = baseApiResponse2.mDetailErrorCode;
                                    String str2 = baseApiResponse2.errorMsg;
                                    if (str2 == null) {
                                        str2 = "ResetOperatorPasswordTransformer->subscribe->onError1";
                                    }
                                    C0VHP.LJ(1, i2, str2);
                                }
                            } else {
                                maybeEmitter.onError(new NetworkException(-1, "no data", Scene.LOGIN, Step.FIND_PASSWORD, null, baseApiResponse2));
                                C0VHP.LJ(1, -1, "no data");
                            }
                            maybeEmitter.onComplete();
                        }
                    });
                    return;
                }
                emitter.onError(new NetworkException(-1, "no data", Scene.LOGIN, Step.FIND_PASSWORD, null, baseApiResponse));
                C0VHP.LJ(1, -1, "response is null");
                emitter.onComplete();
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x0020 A[PHI: r2
              0x0020: PHI (r2v1 int) = (r2v0 int), (r2v3 int) binds: [B:6:0x0018, B:8:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.AbstractC795540V2n
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(com.bytedance.sdk.account.api.call.BaseApiResponse r11, int r12) {
                /*
                    r10 = this;
                    io.reactivex.MaybeEmitter<com.bytedance.sdk.account.api.response.CommonRequestResponse> r0 = r2
                    com.ss.android.ugc.aweme.account.business.network.NetworkException r3 = new com.ss.android.ugc.aweme.account.business.network.NetworkException
                    r2 = -10000(0xffffffffffffd8f0, float:NaN)
                    r9 = r11
                    if (r9 == 0) goto L2c
                    int r4 = r9.error
                    java.lang.String r5 = r9.errorMsg
                Ld:
                    com.ss.android.ugc.aweme.account.business.common.Scene r6 = com.ss.android.ugc.aweme.account.business.common.Scene.LOGIN
                    com.ss.android.ugc.aweme.account.business.common.Step r7 = com.ss.android.ugc.aweme.account.business.common.Step.FIND_PASSWORD
                    r8 = 0
                    r3.<init>(r4, r5, r6, r7, r8, r9)
                    r0.onError(r3)
                    if (r9 == 0) goto L20
                    int r2 = r9.mDetailErrorCode
                    java.lang.String r1 = r9.errorMsg
                    if (r1 != 0) goto L22
                L20:
                    java.lang.String r1 = "ResetPasswordTransformer->subscribe->onError2"
                L22:
                    r0 = 1
                    X.C0VHP.LJ(r0, r2, r1)
                    io.reactivex.MaybeEmitter<com.bytedance.sdk.account.api.response.CommonRequestResponse> r0 = r2
                    r0.onComplete()
                    return
                L2c:
                    r4 = -10000(0xffffffffffffd8f0, float:NaN)
                    r5 = 0
                    goto Ld
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C794500UzN.LIZLLL(com.bytedance.sdk.account.api.call.BaseApiResponse, int):void");
            }
        });
    }

    public C794510UzO(ResetPasswordByTicketFragment fragment, String password, Map params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = fragment;
        this.LIZIZ = password;
        this.LIZJ = params;
    }
}
