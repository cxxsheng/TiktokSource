package X;

import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Uxo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793530Uxo implements MaybeOnSubscribe<CommonRequestResponse> {
    public final String LIZ;
    public final String LIZIZ;
    public final Scene LIZJ;

    public C793530Uxo(Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = "verify";
        this.LIZIZ = "change_mobile";
        this.LIZJ = scene;
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<CommonRequestResponse> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.getCommonRequestProxy().LJI("/passport/safe/query_decision/", MapsKt__MapsKt.mapOf(TuplesKt.to("account_flow", this.LIZ), TuplesKt.to("verify_scene", this.LIZIZ)), new AbsApiCall<CommonRequestResponse>() { // from class: X.0Uxn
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
                        if (str == null) {
                            str = "";
                        }
                        Scene scene = this.LIZJ;
                        Step step = Step.OPERATOR_IDENTITY_VERIFY;
                        JSONObject jSONObject = commonRequestResponse.data;
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        maybeEmitter.onError(new NetworkException(i, str, scene, step, jSONObject, commonRequestResponse));
                    }
                } else {
                    MaybeEmitter<CommonRequestResponse> maybeEmitter2 = emitter;
                    C793500Uxl c793500Uxl = NetworkException.Companion;
                    Scene scene2 = this.LIZJ;
                    Step step2 = Step.OPERATOR_IDENTITY_VERIFY;
                    c793500Uxl.getClass();
                    maybeEmitter2.onError(C793500Uxl.LIZ(scene2, step2));
                }
                emitter.onComplete();
            }
        });
    }
}
