package X;

import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UzR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794540UzR implements MaybeOnSubscribe<C0V19<C794310Uz4>> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C0V19<C794310Uz4>> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJJJJI(this.LIZIZ, new AbstractC794590UzW() { // from class: X.0UzQ
            /* JADX WARN: Removed duplicated region for block: B:9:0x0020 A[PHI: r2
              0x0020: PHI (r2v1 int) = (r2v0 int), (r2v3 int) binds: [B:6:0x0018, B:8:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.AbstractC795540V2n
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(com.bytedance.sdk.account.api.call.BaseApiResponse r11) {
                /*
                    r10 = this;
                    io.reactivex.MaybeEmitter<X.0V19<X.0Uz4>> r0 = r2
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
                    java.lang.String r1 = "ResetPasswordTransformer->subscribe->onNeedCaptcha2"
                L22:
                    r0 = 1
                    X.C0VHP.LJ(r0, r2, r1)
                    io.reactivex.MaybeEmitter<X.0V19<X.0Uz4>> r0 = r2
                    r0.onComplete()
                    return
                L2c:
                    r4 = -10000(0xffffffffffffd8f0, float:NaN)
                    r5 = 0
                    goto Ld
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C794530UzQ.LJ(com.bytedance.sdk.account.api.call.BaseApiResponse):void");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v2, types: [X.0UzD] */
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                if (baseApiResponse != null) {
                    C0V0J c0v0jCreateBDAccountApi = BDAccountDelegate.createBDAccountApi(this.c.LIZ.getContext());
                    C794540UzR c794540UzR = this.c;
                    String str = c794540UzR.LIZLLL;
                    String str2 = c794540UzR.LIZJ;
                    String str3 = c794540UzR.LIZIZ;
                    final MaybeEmitter<C0V19<C794310Uz4>> maybeEmitter = emitter;
                    c0v0jCreateBDAccountApi.LJJIJIL(str, str2, str3, new AbstractC794390UzC() { // from class: X.0UzD
                        @Override // X.AbstractC794050Uye
                        /* renamed from: LJII */
                        public final void LJFF(C0V19<C794310Uz4> c0v19) {
                            if (c0v19 != null) {
                                maybeEmitter.onSuccess(c0v19);
                                C0VHP.LJ(0, 0, "");
                            } else {
                                maybeEmitter.onError(new NetworkException(-1, "no data", Scene.LOGIN, Step.FIND_PASSWORD, null, c0v19));
                                C0VHP.LJ(1, -1, "no data");
                            }
                            maybeEmitter.onComplete();
                        }

                        /* JADX WARN: Removed duplicated region for block: B:19:0x0034 A[PHI: r2
                          0x0034: PHI (r2v1 int) = (r2v0 int), (r2v3 int) binds: [B:16:0x002c, B:18:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
                        @Override // X.AbstractC795540V2n
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LJ(com.bytedance.sdk.account.api.call.BaseApiResponse r12) {
                            /*
                                r11 = this;
                                r10 = r12
                                X.0V19 r10 = (X.C0V19) r10
                                io.reactivex.MaybeEmitter<X.0V19<X.0Uz4>> r3 = r1
                                com.ss.android.ugc.aweme.account.business.network.NetworkException r4 = new com.ss.android.ugc.aweme.account.business.network.NetworkException
                                r2 = -10000(0xffffffffffffd8f0, float:NaN)
                                if (r10 == 0) goto L42
                                int r5 = r10.error
                            Ld:
                                r9 = 0
                                if (r10 == 0) goto L40
                                java.lang.String r6 = r10.errorMsg
                            L12:
                                com.ss.android.ugc.aweme.account.business.common.Scene r7 = com.ss.android.ugc.aweme.account.business.common.Scene.LOGIN
                                com.ss.android.ugc.aweme.account.business.common.Step r8 = com.ss.android.ugc.aweme.account.business.common.Step.FIND_PASSWORD
                                if (r10 == 0) goto L26
                                T extends X.0V1A r0 = r10.LIZ
                                if (r0 == 0) goto L26
                                org.json.JSONObject r1 = r0.LIZLLL
                                if (r1 == 0) goto L26
                                java.lang.String r0 = "data"
                                org.json.JSONObject r9 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r1, r0)
                            L26:
                                r4.<init>(r5, r6, r7, r8, r9, r10)
                                r3.onError(r4)
                                if (r10 == 0) goto L34
                                int r2 = r10.mDetailErrorCode
                                java.lang.String r1 = r10.errorMsg
                                if (r1 != 0) goto L36
                            L34:
                                java.lang.String r1 = "ResetPasswordTransformer->subscribe->onNeedCaptcha1"
                            L36:
                                r0 = 1
                                X.C0VHP.LJ(r0, r2, r1)
                                io.reactivex.MaybeEmitter<X.0V19<X.0Uz4>> r0 = r1
                                r0.onComplete()
                                return
                            L40:
                                r6 = r9
                                goto L12
                            L42:
                                r5 = -10000(0xffffffffffffd8f0, float:NaN)
                                goto Ld
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C794400UzD.LJ(com.bytedance.sdk.account.api.call.BaseApiResponse):void");
                        }

                        /* JADX WARN: Removed duplicated region for block: B:19:0x0032 A[PHI: r2
                          0x0032: PHI (r2v1 int) = (r2v0 int), (r2v3 int) binds: [B:16:0x002a, B:18:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
                        @Override // X.AbstractC794050Uye
                        /* renamed from: LJI */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZLLL(X.C0V19<X.C794310Uz4> r12, int r13) {
                            /*
                                r11 = this;
                                io.reactivex.MaybeEmitter<X.0V19<X.0Uz4>> r3 = r1
                                com.ss.android.ugc.aweme.account.business.network.NetworkException r4 = new com.ss.android.ugc.aweme.account.business.network.NetworkException
                                r2 = -10000(0xffffffffffffd8f0, float:NaN)
                                r10 = r12
                                if (r10 == 0) goto L40
                                int r5 = r10.error
                            Lb:
                                r9 = 0
                                if (r10 == 0) goto L3e
                                java.lang.String r6 = r10.errorMsg
                            L10:
                                com.ss.android.ugc.aweme.account.business.common.Scene r7 = com.ss.android.ugc.aweme.account.business.common.Scene.LOGIN
                                com.ss.android.ugc.aweme.account.business.common.Step r8 = com.ss.android.ugc.aweme.account.business.common.Step.FIND_PASSWORD
                                if (r10 == 0) goto L24
                                T extends X.0V1A r0 = r10.LIZ
                                if (r0 == 0) goto L24
                                org.json.JSONObject r1 = r0.LIZLLL
                                if (r1 == 0) goto L24
                                java.lang.String r0 = "data"
                                org.json.JSONObject r9 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r1, r0)
                            L24:
                                r4.<init>(r5, r6, r7, r8, r9, r10)
                                r3.onError(r4)
                                if (r10 == 0) goto L32
                                int r2 = r10.mDetailErrorCode
                                java.lang.String r1 = r10.errorMsg
                                if (r1 != 0) goto L34
                            L32:
                                java.lang.String r1 = "ResetPasswordTransformer->subscribe->onError1"
                            L34:
                                r0 = 1
                                X.C0VHP.LJ(r0, r2, r1)
                                io.reactivex.MaybeEmitter<X.0V19<X.0Uz4>> r0 = r1
                                r0.onComplete()
                                return
                            L3e:
                                r6 = r9
                                goto L10
                            L40:
                                r5 = -10000(0xffffffffffffd8f0, float:NaN)
                                goto Lb
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C794400UzD.LIZLLL(X.0V19, int):void");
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
                    io.reactivex.MaybeEmitter<X.0V19<X.0Uz4>> r0 = r2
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
                    io.reactivex.MaybeEmitter<X.0V19<X.0Uz4>> r0 = r2
                    r0.onComplete()
                    return
                L2c:
                    r4 = -10000(0xffffffffffffd8f0, float:NaN)
                    r5 = 0
                    goto Ld
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C794530UzQ.LIZLLL(com.bytedance.sdk.account.api.call.BaseApiResponse, int):void");
            }
        });
    }

    public C794540UzR(BaseAccountFlowFragment fragment, String password, String smsCode, String phoneNumber) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(smsCode, "smsCode");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        this.LIZ = fragment;
        this.LIZIZ = password;
        this.LIZJ = smsCode;
        this.LIZLLL = phoneNumber;
    }
}
