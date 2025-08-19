package X;

import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.transformer.SendCodeBySecUidOrTokenTransformer;
import io.reactivex.MaybeEmitter;
import org.json.JSONObject;

/* renamed from: X.0Uy7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793720Uy7 extends AbsApiCall<CommonRequestResponse> {
    public final /* synthetic */ MaybeEmitter<CommonRequestResponse> c;
    public final /* synthetic */ SendCodeBySecUidOrTokenTransformer d;

    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void onResponse(CommonRequestResponse commonRequestResponse) {
        if (commonRequestResponse != null) {
            if (commonRequestResponse.success) {
                this.c.onSuccess(commonRequestResponse);
            } else {
                MaybeEmitter<CommonRequestResponse> maybeEmitter = this.c;
                int i = commonRequestResponse.error;
                String str = commonRequestResponse.errorMsg;
                if (str == null) {
                    str = "";
                }
                SendCodeBySecUidOrTokenTransformer.Params params = this.d.LIZIZ;
                Scene scene = params.a;
                Step step = params.b;
                JSONObject jSONObject = commonRequestResponse.data;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                maybeEmitter.onError(new NetworkException(i, str, scene, step, jSONObject, commonRequestResponse));
            }
        } else {
            MaybeEmitter<CommonRequestResponse> maybeEmitter2 = this.c;
            C793500Uxl c793500Uxl = NetworkException.Companion;
            SendCodeBySecUidOrTokenTransformer.Params params2 = this.d.LIZIZ;
            Scene scene2 = params2.a;
            Step step2 = params2.b;
            c793500Uxl.getClass();
            maybeEmitter2.onError(C793500Uxl.LIZ(scene2, step2));
        }
        this.c.onComplete();
    }

    public C793720Uy7(MaybeEmitter<CommonRequestResponse> maybeEmitter, SendCodeBySecUidOrTokenTransformer sendCodeBySecUidOrTokenTransformer) {
        this.c = maybeEmitter;
        this.d = sendCodeBySecUidOrTokenTransformer;
    }
}
