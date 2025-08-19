package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailFindPasswordFragment;
import io.reactivex.MaybeEmitter;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V0u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795090V0u extends AbstractC794300Uz3<C0V1J> {
    public final BaseAccountFlowFragment LIZJ;
    public final C795100V0v LIZLLL;

    @Override // X.AbstractC794300Uz3
    public final Map<String, String> LJFF(JSONObject jSONObject) {
        return MapsKt__MapsKt.emptyMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0V0t] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C0V1J> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C0V0J c0v0jCreateBDAccountApi = BDAccountDelegate.createBDAccountApi(this.LIZJ.getContext());
        C795100V0v c795100V0v = this.LIZLLL;
        c0v0jCreateBDAccountApi.LJJIZ(c795100V0v.LIZ, c795100V0v.LIZIZ, c795100V0v.LIZJ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("need_user_not_exist_error", ProfileManager.VERSION)), new AbstractC794900V0b() { // from class: X.0V0t
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                if (baseApiResponse != null) {
                    emitter.onSuccess(baseApiResponse);
                    return;
                }
                MaybeEmitter<C0V1J> maybeEmitter = emitter;
                C793500Uxl c793500Uxl = NetworkException.Companion;
                C795100V0v c795100V0v2 = this.LIZLLL;
                Scene scene = c795100V0v2.LIZLLL;
                Step step = c795100V0v2.LJ;
                c793500Uxl.getClass();
                maybeEmitter.onError(C793500Uxl.LIZ(scene, step));
            }

            @Override // X.AbstractC795540V2n
            public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
                if (baseApiResponse != null) {
                    MaybeEmitter<C0V1J> maybeEmitter = emitter;
                    int i2 = baseApiResponse.error;
                    String str = baseApiResponse.errorMsg;
                    C795100V0v c795100V0v2 = this.LIZLLL;
                    Scene scene = c795100V0v2.LIZLLL;
                    Step step = c795100V0v2.LJ;
                    JSONObject jSONObject = baseApiResponse.result;
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    maybeEmitter.onError(new NetworkException(i2, str, scene, step, jSONObject, baseApiResponse));
                    return;
                }
                MaybeEmitter<C0V1J> maybeEmitter2 = emitter;
                C793500Uxl c793500Uxl = NetworkException.Companion;
                C795100V0v c795100V0v3 = this.LIZLLL;
                Scene scene2 = c795100V0v3.LIZLLL;
                Step step2 = c795100V0v3.LJ;
                c793500Uxl.getClass();
                maybeEmitter2.onError(C793500Uxl.LIZ(scene2, step2));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C795090V0u(AccountOverseasEmailFindPasswordFragment fragment, C795100V0v params) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZJ = fragment;
        this.LIZLLL = params;
    }
}
