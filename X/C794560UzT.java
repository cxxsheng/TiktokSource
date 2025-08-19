package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0UzT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794560UzT implements MaybeOnSubscribe<C0V19<C798890VFk>> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C0V19<C798890VFk>> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJJJJI(this.LIZIZ, new AbstractC794590UzW() { // from class: X.0UzS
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
                    io.reactivex.MaybeEmitter<X.0V19<X.0VFk>> r0 = r2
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
                    io.reactivex.MaybeEmitter<X.0V19<X.0VFk>> r0 = r2
                    r0.onComplete()
                    return
                L2c:
                    r4 = -10000(0xffffffffffffd8f0, float:NaN)
                    r5 = 0
                    goto Ld
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C794550UzS.LJ(com.bytedance.sdk.account.api.call.BaseApiResponse):void");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v2, types: [X.0UzU] */
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                if (baseApiResponse != null) {
                    C0V0J c0v0jCreateBDAccountApi = BDAccountDelegate.createBDAccountApi(this.c.LIZ.getContext());
                    String str = this.c.LIZIZ;
                    final MaybeEmitter<C0V19<C798890VFk>> maybeEmitter = emitter;
                    c0v0jCreateBDAccountApi.LJJIJIIJIL(str, new AbstractC794580UzV() { // from class: X.0UzU
                        @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                        public final void onResponse(BaseApiResponse baseApiResponse2) {
                            int i;
                            String str2;
                            T t2;
                            JSONObject jSONObject;
                            C0V19<C798890VFk> c0v19 = (C0V19) baseApiResponse2;
                            if (c0v19 != null && c0v19.success) {
                                maybeEmitter.onSuccess(c0v19);
                                return;
                            }
                            MaybeEmitter<C0V19<C798890VFk>> maybeEmitter2 = maybeEmitter;
                            if (c0v19 != null) {
                                i = c0v19.error;
                            } else {
                                i = -10000;
                            }
                            JSONObject jSONObject2 = null;
                            if (c0v19 != null) {
                                str2 = c0v19.errorMsg;
                            } else {
                                str2 = null;
                            }
                            Scene scene = Scene.LOGIN;
                            Step step = Step.SET_PASSWORD;
                            if (c0v19 != null && (t2 = c0v19.LIZ) != 0 && (jSONObject = t2.LIZLLL) != null) {
                                jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                            }
                            maybeEmitter2.onError(new NetworkException(i, str2, scene, step, jSONObject2, c0v19));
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
                    io.reactivex.MaybeEmitter<X.0V19<X.0VFk>> r0 = r2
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
                    io.reactivex.MaybeEmitter<X.0V19<X.0VFk>> r0 = r2
                    r0.onComplete()
                    return
                L2c:
                    r4 = -10000(0xffffffffffffd8f0, float:NaN)
                    r5 = 0
                    goto Ld
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C794550UzS.LIZLLL(com.bytedance.sdk.account.api.call.BaseApiResponse, int):void");
            }
        });
    }

    public C794560UzT(BaseAccountFlowFragment fragment, String password) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(password, "password");
        this.LIZ = fragment;
        this.LIZIZ = password;
    }
}
