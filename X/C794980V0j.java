package X;

import android.view.View;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountConfirmFragment;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V0j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794980V0j implements MaybeOnSubscribe<CommonRequestResponse> {
    public final BaseAccountFlowFragment LIZ;
    public final Map<String, String> LIZIZ;
    public final Scene LIZJ;
    public final Step LIZLLL;

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<CommonRequestResponse> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/safe/unbind_old_user_mobile/", this.LIZIZ, new AbsApiCall<CommonRequestResponse>() { // from class: X.0V0l
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                TwiceAccountConfirmFragment twiceAccountConfirmFragment;
                TwiceAccountConfirmFragment twiceAccountConfirmFragment2;
                CommonRequestResponse commonRequestResponse = (CommonRequestResponse) baseApiResponse;
                if (commonRequestResponse != null) {
                    Integer numValueOf = null;
                    if (commonRequestResponse.success) {
                        emitter.onSuccess(commonRequestResponse);
                        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZ;
                        if ((baseAccountFlowFragment instanceof TwiceAccountConfirmFragment) && (twiceAccountConfirmFragment2 = (TwiceAccountConfirmFragment) baseAccountFlowFragment) != null) {
                            numValueOf = Integer.valueOf(twiceAccountConfirmFragment2.P);
                        }
                        C797470V9y.LIZJ(commonRequestResponse, numValueOf);
                    } else {
                        MaybeEmitter<CommonRequestResponse> maybeEmitter = emitter;
                        int i = commonRequestResponse.error;
                        String str = commonRequestResponse.errorMsg;
                        if (str == null) {
                            str = "";
                        }
                        C794980V0j c794980V0j = this;
                        Scene scene = c794980V0j.LIZJ;
                        Step step = c794980V0j.LIZLLL;
                        JSONObject jSONObject = commonRequestResponse.data;
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        maybeEmitter.onError(new NetworkException(i, str, scene, step, jSONObject, commonRequestResponse));
                        BaseAccountFlowFragment baseAccountFlowFragment2 = this.LIZ;
                        if ((baseAccountFlowFragment2 instanceof ViewOnClickListenerC797480V9z) && baseAccountFlowFragment2 != null) {
                            View view_$_findCachedViewById = baseAccountFlowFragment2._$_findCachedViewById(R.id.uje);
                            if (view_$_findCachedViewById != null) {
                                view_$_findCachedViewById.setVisibility(8);
                            }
                            View view_$_findCachedViewById2 = baseAccountFlowFragment2._$_findCachedViewById(R.id._5e8_res_0x7f0acbca);
                            if (view_$_findCachedViewById2 != null) {
                                view_$_findCachedViewById2.setClickable(true);
                            }
                            View view_$_findCachedViewById3 = baseAccountFlowFragment2._$_findCachedViewById(R.id.r_j);
                            if (view_$_findCachedViewById3 != null) {
                                view_$_findCachedViewById3.setClickable(true);
                            }
                        }
                        BaseAccountFlowFragment baseAccountFlowFragment3 = this.LIZ;
                        if ((baseAccountFlowFragment3 instanceof TwiceAccountConfirmFragment) && (twiceAccountConfirmFragment = (TwiceAccountConfirmFragment) baseAccountFlowFragment3) != null) {
                            numValueOf = Integer.valueOf(twiceAccountConfirmFragment.P);
                        }
                        C797470V9y.LIZJ(commonRequestResponse, numValueOf);
                    }
                } else {
                    MaybeEmitter<CommonRequestResponse> maybeEmitter2 = emitter;
                    C793500Uxl c793500Uxl = NetworkException.Companion;
                    C794980V0j c794980V0j2 = this;
                    Scene scene2 = c794980V0j2.LIZJ;
                    Step step2 = c794980V0j2.LIZLLL;
                    c793500Uxl.getClass();
                    maybeEmitter2.onError(C793500Uxl.LIZ(scene2, step2));
                }
                emitter.onComplete();
            }
        });
    }

    public C794980V0j(BaseAccountFlowFragment fragment, Scene scene, Step step, Map params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZ = fragment;
        this.LIZIZ = params;
        this.LIZJ = scene;
        this.LIZLLL = step;
    }
}
