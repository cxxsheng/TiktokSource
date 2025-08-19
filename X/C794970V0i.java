package X;

import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.AccountAddLiteUserExperiment;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.ResetPasswordByTicketFragment;
import com.ss.android.ugc.aweme.user.network.UserApi;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794970V0i implements MaybeOnSubscribe<C795380V1x> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final HashMap<String, String> LIZLLL;

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C795380V1x> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJJJJI(this.LIZIZ, new AbstractC794590UzW() { // from class: X.0V0h
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v2, types: [X.0V0g] */
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                if (baseApiResponse != null) {
                    if (AccountAddLiteUserExperiment.LIZ()) {
                        this.c.LIZLLL.putAll(UserApi.LIZ());
                    }
                    C0V0J c0v0jCreateBDAccountApi = BDAccountDelegate.createBDAccountApi(this.c.LIZ.getContext());
                    final C794970V0i c794970V0i = this.c;
                    String str = c794970V0i.LIZIZ;
                    String str2 = c794970V0i.LIZJ;
                    HashMap<String, String> map = c794970V0i.LIZLLL;
                    final MaybeEmitter<C795380V1x> maybeEmitter = emitter;
                    c0v0jCreateBDAccountApi.LJIJJ(str, str2, map, new C0V0O() { // from class: X.0V0g
                        @Override // X.AbstractC795540V2n
                        public final void LJFF(BaseApiResponse baseApiResponse2) {
                            if (baseApiResponse2 != null) {
                                maybeEmitter.onSuccess(baseApiResponse2);
                                C0VHP.LJ(0, 0, "");
                            } else {
                                maybeEmitter.onError(new NetworkException(-1, "no data", Scene.LOGIN, Step.FIND_PASSWORD, null, baseApiResponse2));
                                C0VHP.LJ(1, -1, "no data");
                            }
                            maybeEmitter.onComplete();
                        }

                        /* JADX WARN: Removed duplicated region for block: B:24:0x0057 A[PHI: r0
                          0x0057: PHI (r0v1 int) = (r0v0 int), (r0v4 int) binds: [B:21:0x004f, B:23:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
                        @Override // X.AbstractC795540V2n
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZLLL(com.bytedance.sdk.account.api.call.BaseApiResponse r12, int r13) {
                            /*
                                r11 = this;
                                io.reactivex.MaybeEmitter<X.0V1x> r3 = r2
                                com.ss.android.ugc.aweme.account.business.network.NetworkException r4 = new com.ss.android.ugc.aweme.account.business.network.NetworkException
                                r0 = -10000(0xffffffffffffd8f0, float:NaN)
                                r10 = r12
                                if (r10 == 0) goto L67
                                int r5 = r10.error
                            Lb:
                                r9 = 0
                                if (r10 == 0) goto L65
                                java.lang.String r6 = r10.errorMsg
                            L10:
                                com.ss.android.ugc.aweme.account.business.common.Scene r7 = com.ss.android.ugc.aweme.account.business.common.Scene.LOGIN
                                com.ss.android.ugc.aweme.account.business.common.Step r8 = com.ss.android.ugc.aweme.account.business.common.Step.RESET_PASSWORD_BY_TICKET
                                if (r10 == 0) goto L20
                                org.json.JSONObject r2 = r10.result
                                if (r2 == 0) goto L20
                                java.lang.String r1 = "data"
                                org.json.JSONObject r9 = r2.optJSONObject(r1)
                            L20:
                                r4.<init>(r5, r6, r7, r8, r9, r10)
                                r3.onError(r4)
                                X.0V2x r2 = new X.0V2x
                                X.0V0i r1 = r1
                                com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment r1 = r1.LIZ
                                java.lang.String r3 = r1.getEnterFrom()
                                X.0V0i r1 = r1
                                com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment r1 = r1.LIZ
                                java.lang.String r4 = r1.getEnterMethod()
                                r7 = 0
                                if (r10 == 0) goto L63
                                int r5 = r10.error
                            L3d:
                                if (r10 == 0) goto L43
                                java.lang.String r6 = r10.errorMsg
                                if (r6 != 0) goto L45
                            L43:
                                java.lang.String r6 = ""
                            L45:
                                java.lang.String r8 = "mobile_password_recovery"
                                java.lang.String r9 = "reset"
                                r2.<init>(r3, r4, r5, r6, r7, r8, r9)
                                X.C795650V2y.LIZIZ(r2)
                                if (r10 == 0) goto L57
                                int r0 = r10.mDetailErrorCode
                                java.lang.String r2 = r10.errorMsg
                                if (r2 != 0) goto L59
                            L57:
                                java.lang.String r2 = "ResetPasswordTransformer->subscribe->onError1"
                            L59:
                                r1 = 1
                                X.C0VHP.LJ(r1, r0, r2)
                                io.reactivex.MaybeEmitter<X.0V1x> r0 = r2
                                r0.onComplete()
                                return
                            L63:
                                r5 = -1
                                goto L3d
                            L65:
                                r6 = r9
                                goto L10
                            L67:
                                r5 = -10000(0xffffffffffffd8f0, float:NaN)
                                goto Lb
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C794950V0g.LIZLLL(com.bytedance.sdk.account.api.call.BaseApiResponse, int):void");
                        }
                    });
                    return;
                }
                C795650V2y.LIZIZ(new C795640V2x(this.c.LIZ.getEnterFrom(), this.c.LIZ.getEnterMethod(), -1, "no data", false, "mobile_password_recovery", "reset"));
                emitter.onError(new NetworkException(-1, "no data", Scene.LOGIN, Step.FIND_PASSWORD, null, baseApiResponse));
                C0VHP.LJ(1, -1, "response is null");
                emitter.onComplete();
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0049 A[PHI: r0
              0x0049: PHI (r0v1 int) = (r0v0 int), (r0v4 int) binds: [B:13:0x0041, B:15:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.AbstractC795540V2n
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(com.bytedance.sdk.account.api.call.BaseApiResponse r12, int r13) {
                /*
                    r11 = this;
                    io.reactivex.MaybeEmitter<X.0V1x> r1 = r2
                    com.ss.android.ugc.aweme.account.business.network.NetworkException r4 = new com.ss.android.ugc.aweme.account.business.network.NetworkException
                    r0 = -10000(0xffffffffffffd8f0, float:NaN)
                    r10 = r12
                    if (r10 == 0) goto L57
                    int r5 = r10.error
                    java.lang.String r6 = r10.errorMsg
                Ld:
                    com.ss.android.ugc.aweme.account.business.common.Scene r7 = com.ss.android.ugc.aweme.account.business.common.Scene.LOGIN
                    com.ss.android.ugc.aweme.account.business.common.Step r8 = com.ss.android.ugc.aweme.account.business.common.Step.FIND_PASSWORD
                    r9 = 0
                    r4.<init>(r5, r6, r7, r8, r9, r10)
                    r1.onError(r4)
                    X.0V2x r2 = new X.0V2x
                    X.0V0i r1 = r11.c
                    com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment r1 = r1.LIZ
                    java.lang.String r3 = r1.getEnterFrom()
                    X.0V0i r1 = r11.c
                    com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment r1 = r1.LIZ
                    java.lang.String r4 = r1.getEnterMethod()
                    r7 = 0
                    if (r10 == 0) goto L55
                    int r5 = r10.error
                L2f:
                    if (r10 == 0) goto L35
                    java.lang.String r6 = r10.errorMsg
                    if (r6 != 0) goto L37
                L35:
                    java.lang.String r6 = ""
                L37:
                    java.lang.String r8 = "mobile_password_recovery"
                    java.lang.String r9 = "reset"
                    r2.<init>(r3, r4, r5, r6, r7, r8, r9)
                    X.C795650V2y.LIZIZ(r2)
                    if (r10 == 0) goto L49
                    int r0 = r10.mDetailErrorCode
                    java.lang.String r2 = r10.errorMsg
                    if (r2 != 0) goto L4b
                L49:
                    java.lang.String r2 = "ResetPasswordTransformer->subscribe->onError2"
                L4b:
                    r1 = 1
                    X.C0VHP.LJ(r1, r0, r2)
                    io.reactivex.MaybeEmitter<X.0V1x> r0 = r2
                    r0.onComplete()
                    return
                L55:
                    r5 = -1
                    goto L2f
                L57:
                    r5 = -10000(0xffffffffffffd8f0, float:NaN)
                    r6 = 0
                    goto Ld
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C794960V0h.LIZLLL(com.bytedance.sdk.account.api.call.BaseApiResponse, int):void");
            }
        });
    }

    public C794970V0i(ResetPasswordByTicketFragment fragment, String password, String verifyTicket, HashMap params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(verifyTicket, "verifyTicket");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = fragment;
        this.LIZIZ = password;
        this.LIZJ = verifyTicket;
        this.LIZLLL = params;
    }
}
