package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.transformer.OverseasEmailQuickLoginTransformer;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.MaybeEmitter;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Uxi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793470Uxi extends AbsApiCall<CommonRequestResponse> {
    public final /* synthetic */ MaybeEmitter<CommonRequestResponse> c;
    public final /* synthetic */ OverseasEmailQuickLoginTransformer d;

    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void onResponse(CommonRequestResponse commonRequestResponse) throws JSONException {
        if (commonRequestResponse != null) {
            if (commonRequestResponse.success) {
                this.c.onSuccess(commonRequestResponse);
                OverseasEmailQuickLoginTransformer overseasEmailQuickLoginTransformer = this.d;
                JSONObject jSONObject = commonRequestResponse.data;
                overseasEmailQuickLoginTransformer.getClass();
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                BaseAccountFlowFragment baseAccountFlowFragment = overseasEmailQuickLoginTransformer.LIZJ;
                Intrinsics.checkNotNull(c793650Uy0);
                baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "email_sms")));
                c793650Uy0.LJ(overseasEmailQuickLoginTransformer.LIZIZ(jSONObject));
                Map<String, String> map = c793650Uy0.LIZ;
                Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
                C0V2E.LIZJ(0, map);
            } else {
                MaybeEmitter<CommonRequestResponse> maybeEmitter = this.c;
                int i = commonRequestResponse.error;
                String str = commonRequestResponse.errorMsg;
                if (str == null) {
                    str = "";
                }
                C793390Uxa c793390Uxa = this.d.LIZLLL;
                Scene scene = c793390Uxa.LIZLLL;
                Step step = c793390Uxa.LIZJ;
                JSONObject jSONObject2 = commonRequestResponse.data;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                maybeEmitter.onError(new NetworkException(i, str, scene, step, jSONObject2, commonRequestResponse));
                C0V2E.LIZJ(1, this.d.LJFF(commonRequestResponse.data));
            }
        } else {
            MaybeEmitter<CommonRequestResponse> maybeEmitter2 = this.c;
            C793500Uxl c793500Uxl = NetworkException.Companion;
            C793390Uxa c793390Uxa2 = this.d.LIZLLL;
            Scene scene2 = c793390Uxa2.LIZLLL;
            Step step2 = c793390Uxa2.LIZJ;
            c793500Uxl.getClass();
            maybeEmitter2.onError(C793500Uxl.LIZ(scene2, step2));
            OverseasEmailQuickLoginTransformer overseasEmailQuickLoginTransformer2 = this.d;
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("error_code", GeckoXAdapter.INVALID_BUCKET_ID);
            jSONObject3.put(MiPushMessage.KEY_DESC, "no data");
            C0V2E.LIZJ(1, overseasEmailQuickLoginTransformer2.LJFF(jSONObject3));
        }
        this.c.onComplete();
    }

    public C793470Uxi(MaybeEmitter<CommonRequestResponse> maybeEmitter, OverseasEmailQuickLoginTransformer overseasEmailQuickLoginTransformer) {
        this.c = maybeEmitter;
        this.d = overseasEmailQuickLoginTransformer;
    }
}
