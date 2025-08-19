package X;

import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelperKt;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.RegisterSubAccountTransformer;
import com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountFragment;
import com.ss.android.ugc.aweme.account.experiment.AccountErrorProcessUseSaasExperiment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.MaybeEmitter;
import org.json.JSONObject;

/* renamed from: X.0Uxx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793620Uxx extends AbsApiCall<CommonRequestResponse> {
    public final /* synthetic */ C795760V3j c;
    public final /* synthetic */ RegisterSubAccountTransformer d;
    public final /* synthetic */ MaybeEmitter<C795340V1t> e;

    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void onResponse(CommonRequestResponse commonRequestResponse) {
        Integer numValueOf;
        CreateSubAccountFragment createSubAccountFragment;
        CreateSubAccountFragment createSubAccountFragment2;
        Integer numValueOf2;
        CreateSubAccountFragment createSubAccountFragment3;
        CreateSubAccountFragment createSubAccountFragment4;
        this.c.LIZJ();
        if (commonRequestResponse != null) {
            Integer numValueOf3 = null;
            if (commonRequestResponse.success) {
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                c793650Uy0.LJFF("enter_from", this.d.LIZJ.getEnterFrom());
                c793650Uy0.LJFF("enter_method", this.d.LIZJ.getEnterMethod());
                c793650Uy0.LJFF("status", "success");
                c793650Uy0.LJFF("params_for_special", "uc_login");
                BaseAccountFlowFragment baseAccountFlowFragment = this.d.LIZJ;
                if ((baseAccountFlowFragment instanceof CreateSubAccountFragment) && (createSubAccountFragment4 = (CreateSubAccountFragment) baseAccountFlowFragment) != null) {
                    numValueOf2 = Integer.valueOf(createSubAccountFragment4.aW());
                } else {
                    numValueOf2 = null;
                }
                c793650Uy0.LIZJ(numValueOf2, "is_default_nickname");
                BaseAccountFlowFragment baseAccountFlowFragment2 = this.d.LIZJ;
                if ((baseAccountFlowFragment2 instanceof CreateSubAccountFragment) && (createSubAccountFragment3 = (CreateSubAccountFragment) baseAccountFlowFragment2) != null) {
                    numValueOf3 = Integer.valueOf(createSubAccountFragment3.S);
                }
                c793650Uy0.LIZJ(numValueOf3, "is_default_portrait");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("altaccount_create_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.network.transformer.login.RegisterSubAccountTransformer", "com.ss.android.ugc.aweme.account.business.network.transformer.login.RegisterSubAccountTransformer$subscribe$originCallback$1", "onResponse", "(Lcom/bytedance/sdk/account/api/response/CommonRequestResponse;)V", "0");
                this.e.onSuccess(commonRequestResponse);
            } else {
                if (AccountErrorProcessUseSaasExperiment.LIZ()) {
                    NetworkHelperKt.LIZ(commonRequestResponse);
                }
                C793650Uy0 c793650Uy02 = new C793650Uy0();
                c793650Uy02.LJFF("enter_from", this.d.LIZJ.getEnterFrom());
                c793650Uy02.LJFF("enter_method", this.d.LIZJ.getEnterMethod());
                c793650Uy02.LJFF("status", "fail");
                c793650Uy02.LJFF("params_for_special", "uc_login");
                c793650Uy02.LIZ(commonRequestResponse.error, "error_code");
                String str = commonRequestResponse.errorMsg;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                c793650Uy02.LJFF("fail_info", str);
                BaseAccountFlowFragment baseAccountFlowFragment3 = this.d.LIZJ;
                if ((baseAccountFlowFragment3 instanceof CreateSubAccountFragment) && (createSubAccountFragment2 = (CreateSubAccountFragment) baseAccountFlowFragment3) != null) {
                    numValueOf = Integer.valueOf(createSubAccountFragment2.aW());
                } else {
                    numValueOf = null;
                }
                c793650Uy02.LIZJ(numValueOf, "is_default_nickname");
                BaseAccountFlowFragment baseAccountFlowFragment4 = this.d.LIZJ;
                if ((baseAccountFlowFragment4 instanceof CreateSubAccountFragment) && (createSubAccountFragment = (CreateSubAccountFragment) baseAccountFlowFragment4) != null) {
                    numValueOf3 = Integer.valueOf(createSubAccountFragment.S);
                }
                c793650Uy02.LIZJ(numValueOf3, "is_default_portrait");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("altaccount_create_result", c793650Uy02.LIZ, "com.ss.android.ugc.aweme.account.business.network.transformer.login.RegisterSubAccountTransformer", "com.ss.android.ugc.aweme.account.business.network.transformer.login.RegisterSubAccountTransformer$subscribe$originCallback$1", "onResponse", "(Lcom/bytedance/sdk/account/api/response/CommonRequestResponse;)V", "0");
                MaybeEmitter<C795340V1t> maybeEmitter = this.e;
                int i = commonRequestResponse.error;
                String str3 = commonRequestResponse.errorMsg;
                if (str3 != null) {
                    str2 = str3;
                }
                RegisterSubAccountTransformer registerSubAccountTransformer = this.d;
                Scene scene = registerSubAccountTransformer.LIZLLL;
                Step stepEV = registerSubAccountTransformer.LIZJ.EV();
                JSONObject jSONObject = commonRequestResponse.data;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                maybeEmitter.onError(new NetworkException(i, str2, scene, stepEV, jSONObject, commonRequestResponse));
            }
        } else {
            MaybeEmitter<C795340V1t> maybeEmitter2 = this.e;
            C793500Uxl c793500Uxl = NetworkException.Companion;
            RegisterSubAccountTransformer registerSubAccountTransformer2 = this.d;
            Scene scene2 = registerSubAccountTransformer2.LIZLLL;
            Step stepEV2 = registerSubAccountTransformer2.LIZJ.EV();
            c793500Uxl.getClass();
            maybeEmitter2.onError(C793500Uxl.LIZ(scene2, stepEV2));
        }
        this.e.onComplete();
    }

    public C793620Uxx(C795760V3j c795760V3j, RegisterSubAccountTransformer registerSubAccountTransformer, MaybeEmitter<C795340V1t> maybeEmitter) {
        this.c = c795760V3j;
        this.d = registerSubAccountTransformer;
        this.e = maybeEmitter;
    }
}
