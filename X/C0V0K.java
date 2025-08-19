package X;

import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.password.AccountOverseasSetPasswordFragment;
import io.reactivex.MaybeEmitter;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V0K, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V0K extends AbstractC794300Uz3<C795380V1x> {
    public final BaseAccountFlowFragment LIZJ;
    public final C0V0N LIZLLL;

    @Override // X.AbstractC794300Uz3
    public final Map<String, String> LJFF(JSONObject jSONObject) {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C795380V1x> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.createBDAccountApi(this.LIZJ.getContext()).LJJJJI(this.LIZLLL.LIZ, new AbstractC794590UzW() { // from class: X.0V0L
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v8, types: [X.0V0M] */
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                if (baseApiResponse != null) {
                    final C0V0K c0v0k = this.c;
                    final MaybeEmitter<C795380V1x> maybeEmitter = emitter;
                    C0V0J c0v0jCreateBDAccountApi = BDAccountDelegate.createBDAccountApi(c0v0k.LIZJ.getContext());
                    C0V0N c0v0n = c0v0k.LIZLLL;
                    c0v0jCreateBDAccountApi.LJIL(c0v0n.LIZ, c0v0n.LIZIZ, MapsKt__MapsKt.emptyMap(), new C0V0O() { // from class: X.0V0M
                        @Override // X.AbstractC795540V2n
                        public final void LJFF(BaseApiResponse baseApiResponse2) {
                            if (baseApiResponse2 != null) {
                                maybeEmitter.onSuccess(baseApiResponse2);
                            } else {
                                MaybeEmitter<C795380V1x> maybeEmitter2 = maybeEmitter;
                                C793500Uxl c793500Uxl = NetworkException.Companion;
                                C0V0N c0v0n2 = c0v0k.LIZLLL;
                                Scene scene = c0v0n2.LIZJ;
                                Step step = c0v0n2.LIZLLL;
                                c793500Uxl.getClass();
                                maybeEmitter2.onError(C793500Uxl.LIZ(scene, step));
                            }
                            maybeEmitter.onComplete();
                        }

                        @Override // X.AbstractC795540V2n
                        public final void LIZLLL(BaseApiResponse baseApiResponse2, int i) {
                            if (baseApiResponse2 != null) {
                                MaybeEmitter<C795380V1x> maybeEmitter2 = maybeEmitter;
                                int i2 = baseApiResponse2.error;
                                String str = baseApiResponse2.errorMsg;
                                C0V0N c0v0n2 = c0v0k.LIZLLL;
                                Scene scene = c0v0n2.LIZJ;
                                Step step = c0v0n2.LIZLLL;
                                JSONObject jSONObjectOptJSONObject = baseApiResponse2.result.optJSONObject("data");
                                if (jSONObjectOptJSONObject == null) {
                                    jSONObjectOptJSONObject = new JSONObject();
                                }
                                maybeEmitter2.onError(new NetworkException(i2, str, scene, step, jSONObjectOptJSONObject, baseApiResponse2));
                            } else {
                                MaybeEmitter<C795380V1x> maybeEmitter3 = maybeEmitter;
                                C793500Uxl c793500Uxl = NetworkException.Companion;
                                C0V0N c0v0n3 = c0v0k.LIZLLL;
                                Scene scene2 = c0v0n3.LIZJ;
                                Step step2 = c0v0n3.LIZLLL;
                                c793500Uxl.getClass();
                                maybeEmitter3.onError(C793500Uxl.LIZ(scene2, step2));
                            }
                            maybeEmitter.onComplete();
                        }
                    });
                    return;
                }
                MaybeEmitter<C795380V1x> maybeEmitter2 = emitter;
                C793500Uxl c793500Uxl = NetworkException.Companion;
                C0V0N c0v0n2 = this.c.LIZLLL;
                Scene scene = c0v0n2.LIZJ;
                Step step = c0v0n2.LIZLLL;
                c793500Uxl.getClass();
                maybeEmitter2.onError(C793500Uxl.LIZ(scene, step));
                emitter.onComplete();
            }

            @Override // X.AbstractC795540V2n
            public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
                int i2;
                String str;
                MaybeEmitter<C795380V1x> maybeEmitter = emitter;
                if (baseApiResponse != null) {
                    i2 = baseApiResponse.error;
                } else {
                    i2 = -10000;
                }
                if (baseApiResponse != null) {
                    str = baseApiResponse.errorMsg;
                } else {
                    str = null;
                }
                maybeEmitter.onError(new NetworkException(i2, str, Scene.LOGIN, Step.FIND_PASSWORD, null, baseApiResponse));
                emitter.onComplete();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0V0K(AccountOverseasSetPasswordFragment fragment, C0V0N params) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZJ = fragment;
        this.LIZLLL = params;
    }
}
