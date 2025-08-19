package X;

import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Uxf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793440Uxf implements MaybeOnSubscribe<CommonRequestResponse> {
    public final Map<String, String> LIZ;
    public final Scene LIZIZ;
    public final Step LIZJ;

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<CommonRequestResponse> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/device/check_push_result/", this.LIZ, new AbsApiCall<CommonRequestResponse>() { // from class: X.0Uxk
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
                        C793440Uxf c793440Uxf = this;
                        Scene scene = c793440Uxf.LIZIZ;
                        Step step = c793440Uxf.LIZJ;
                        JSONObject jSONObject = commonRequestResponse.data;
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        maybeEmitter.onError(new NetworkException(i, str, scene, step, jSONObject, commonRequestResponse));
                    }
                } else {
                    MaybeEmitter<CommonRequestResponse> maybeEmitter2 = emitter;
                    C793500Uxl c793500Uxl = NetworkException.Companion;
                    C793440Uxf c793440Uxf2 = this;
                    Scene scene2 = c793440Uxf2.LIZIZ;
                    Step step2 = c793440Uxf2.LIZJ;
                    c793500Uxl.getClass();
                    maybeEmitter2.onError(C793500Uxl.LIZ(scene2, step2));
                }
                emitter.onComplete();
            }
        });
    }

    public C793440Uxf(BaseAccountFlowFragment fragment, Scene scene, Step step, Map params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZ = params;
        this.LIZIZ = scene;
        this.LIZJ = step;
    }
}
