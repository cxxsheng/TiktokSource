package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.UpSmsLoginTransformer;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.MaybeEmitter;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Uxy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793630Uxy extends AbsApiCall<CommonRequestResponse> {
    public final /* synthetic */ UpSmsLoginTransformer c;
    public final /* synthetic */ MaybeEmitter<C810030VjK> d;

    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void onResponse(CommonRequestResponse commonRequestResponse) throws JSONException {
        boolean z;
        String str;
        int iOptInt;
        String strOptString;
        String str2;
        String strOptString2;
        if (commonRequestResponse != null && commonRequestResponse.success) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "";
        if (z) {
            UpSmsLoginTransformer upSmsLoginTransformer = this.c;
            MaybeEmitter<C810030VjK> maybeEmitter = this.d;
            JSONObject jSONObject = commonRequestResponse.result;
            upSmsLoginTransformer.getClass();
            if (jSONObject == null) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f110709);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                UpSmsLoginTransformer.LJI(10000, "fail", strLJFF);
                maybeEmitter.onError(new NetworkException(10000, C817760Vvn.LJFF(R.string.__res_0x7f11b528), upSmsLoginTransformer.LJ, upSmsLoginTransformer.LJFF, null, commonRequestResponse));
            } else {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    iOptInt = jSONObjectOptJSONObject.optInt("error_code");
                } else {
                    iOptInt = -1;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject2 == null || (strOptString = jSONObjectOptJSONObject2.optString(MiPushMessage.KEY_DESC)) == null) {
                    strOptString = "";
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject3 != null) {
                    jSONObjectOptJSONObject3.put("original_error_code", Integer.valueOf(C793640Uxz.LIZ(commonRequestResponse)));
                }
                if (TextUtils.equals(jSONObject.optString("message"), "success")) {
                    C810030VjK c810030VjKLIZ = C0V2W.LIZ(jSONObject);
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    BaseAccountFlowFragment baseAccountFlowFragment = upSmsLoginTransformer.LIZJ;
                    Intrinsics.checkNotNull(c793650Uy0);
                    Pair[] pairArr = new Pair[5];
                    pairArr[0] = TuplesKt.to("login_method", "phone_sms");
                    pairArr[1] = TuplesKt.to("sms_verify_type", "up");
                    pairArr[2] = TuplesKt.to("platform", "sms_verification");
                    if (jSONObjectOptJSONObject3 != null && jSONObjectOptJSONObject3.optInt("new_user") == 0) {
                        str2 = "2";
                    } else {
                        str2 = ProfileManager.VERSION;
                    }
                    pairArr[3] = TuplesKt.to("is_register", str2);
                    if (jSONObjectOptJSONObject3 != null && (strOptString2 = jSONObjectOptJSONObject3.optString("user_id")) != null) {
                        str3 = strOptString2;
                    }
                    pairArr[4] = TuplesKt.to("user_id", str3);
                    baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(pairArr));
                    Map<String, String> map = c793650Uy0.LIZ;
                    Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
                    C0V2E.LIZJ(0, map);
                    UpSmsLoginTransformer.LJI(iOptInt, "success", strOptString);
                    maybeEmitter.onSuccess(c810030VjKLIZ);
                } else if (iOptInt >= 0 && strOptString.length() != 0) {
                    C0V2E.LIZJ(1, upSmsLoginTransformer.LJFF(jSONObjectOptJSONObject3));
                    UpSmsLoginTransformer.LJI(iOptInt, "fail", strOptString);
                    maybeEmitter.onError(new NetworkException(iOptInt, strOptString, upSmsLoginTransformer.LJ, upSmsLoginTransformer.LJFF, jSONObject.optJSONObject("data"), commonRequestResponse));
                } else {
                    C0V2E.LIZJ(1, upSmsLoginTransformer.LJFF(jSONObjectOptJSONObject3));
                    UpSmsLoginTransformer.LJI(iOptInt, "fail", strOptString);
                    maybeEmitter.onError(new NetworkException(10000, C817760Vvn.LJFF(R.string.__res_0x7f11b528), upSmsLoginTransformer.LJ, upSmsLoginTransformer.LJFF, null, commonRequestResponse));
                }
            }
            maybeEmitter.onComplete();
            return;
        }
        UpSmsLoginTransformer upSmsLoginTransformer2 = this.c;
        MaybeEmitter<C810030VjK> maybeEmitter2 = this.d;
        if (commonRequestResponse != null && (str = commonRequestResponse.errorMsg) != null) {
            str3 = str;
        }
        upSmsLoginTransformer2.getClass();
        C0V2E.LIZJ(1, upSmsLoginTransformer2.LJFF(new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", GeckoXAdapter.INVALID_BUCKET_ID), TuplesKt.to("fail_info", str3)))));
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f110709);
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
        UpSmsLoginTransformer.LJI(10000, "fail", strLJFF2);
        maybeEmitter2.onError(new NetworkException(10000, C817760Vvn.LJFF(R.string.__res_0x7f11b528), upSmsLoginTransformer2.LJ, upSmsLoginTransformer2.LJFF, null, commonRequestResponse));
        maybeEmitter2.onComplete();
    }

    public C793630Uxy(UpSmsLoginTransformer upSmsLoginTransformer, MaybeEmitter<C810030VjK> maybeEmitter) {
        this.c = upSmsLoginTransformer;
        this.d = maybeEmitter;
    }
}
