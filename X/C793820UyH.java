package X;

import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.PhoneRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.SmsLoginContinueTransformer$requestInSaas$1;
import com.ss.android.ugc.aweme.user.network.UserApi;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.MaybeEmitter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONObject;

/* renamed from: X.0UyH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793820UyH extends AbstractC794300Uz3<C0V19<C794210Uyu>> {
    public final BaseAccountFlowFragment LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Map<String, String> LJFF;

    @Override // X.AbstractC794300Uz3
    public final Map<String, String> LJFF(JSONObject jSONObject) {
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("error_code", AbstractC794300Uz3.LJ(jSONObject));
        String strOptString = jSONObject.optString(MiPushMessage.KEY_DESC);
        if (strOptString == null) {
            strOptString = "";
        }
        pairArr[1] = TuplesKt.to("fail_info", strOptString);
        pairArr[2] = TuplesKt.to("platform", "sms_verification");
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        String enterFrom = this.LIZJ.getEnterFrom();
        if (TextUtils.equals(C796440V5z.LJIILL, "authentication")) {
            enterFrom = "overseas_user_verify";
        }
        mapHashMapOf.put("enter_from", enterFrom);
        mapHashMapOf.put("login_method", this.LIZJ.getSuggestMethod());
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZJ;
        Intrinsics.checkNotNull(c793650Uy0);
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, mapHashMapOf);
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0UyI, X.0UyJ] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C0V19<C794210Uyu>> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = this.LJFF;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        HashMap<String, String> mapLIZ = UserApi.LIZ();
        Intrinsics.checkNotNullExpressionValue(mapLIZ, "buildQueryLiteUserParams(...)");
        linkedHashMap.putAll(mapLIZ);
        ?? r3 = new AbstractC793830UyI() { // from class: X.0UyJ
            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C794210Uyu> c0v19) {
                String str;
                if (c0v19 != null) {
                    C793820UyH c793820UyH = this.c;
                    c793820UyH.getClass();
                    JSONObject jSONObjectLIZJ = AbstractC794300Uz3.LIZJ(c0v19);
                    Pair[] pairArr = new Pair[3];
                    if (jSONObjectLIZJ.optInt("new_user") == 0) {
                        str = "2";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    pairArr[0] = TuplesKt.to("is_register", str);
                    String strOptString = jSONObjectLIZJ.optString("user_id");
                    if (strOptString == null) {
                        strOptString = "";
                    }
                    pairArr[1] = TuplesKt.to("user_id", strOptString);
                    pairArr[2] = TuplesKt.to("platform", "sms_verification");
                    HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                    String enterFrom = c793820UyH.LIZJ.getEnterFrom();
                    if (TextUtils.equals(C796440V5z.LJIILL, "authentication")) {
                        enterFrom = "overseas_user_verify";
                    }
                    mapHashMapOf.put("enter_from", enterFrom);
                    mapHashMapOf.put("login_method", c793820UyH.LIZJ.getSuggestMethod());
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    BaseAccountFlowFragment baseAccountFlowFragment = c793820UyH.LIZJ;
                    Intrinsics.checkNotNull(c793650Uy0);
                    baseAccountFlowFragment.appendCommonParams(c793650Uy0, mapHashMapOf);
                    Map<String, String> map2 = c793650Uy0.LIZ;
                    Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
                    C0V2E.LIZJ(0, map2);
                    C796200V5b.LIZ().LIZIZ = true;
                    emitter.onSuccess(c0v19);
                } else {
                    MaybeEmitter<C0V19<C794210Uyu>> maybeEmitter = emitter;
                    C793500Uxl c793500Uxl = NetworkException.Companion;
                    Scene scene = Scene.SMS_LOGIN_CONTINUE;
                    Step stepEV = this.c.LIZJ.EV();
                    c793500Uxl.getClass();
                    maybeEmitter.onError(C793500Uxl.LIZ(scene, stepEV));
                }
                emitter.onComplete();
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            public final void LIZLLL(C0V19<C794210Uyu> c0v19, int i) {
                String str;
                T t2;
                JSONObject jSONObject;
                C793820UyH c793820UyH = this.c;
                c793820UyH.getClass();
                C0V2E.LIZJ(1, c793820UyH.LJFF(AbstractC794300Uz3.LIZJ(c0v19)));
                MaybeEmitter<C0V19<C794210Uyu>> maybeEmitter = emitter;
                JSONObject jSONObject2 = null;
                if (c0v19 != null) {
                    str = c0v19.errorMsg;
                } else {
                    str = null;
                }
                Scene scene = Scene.SMS_LOGIN_CONTINUE;
                Step stepEV = this.c.LIZJ.EV();
                if (c0v19 != null && (t2 = c0v19.LIZ) != 0 && (jSONObject = t2.LIZLLL) != null) {
                    jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                }
                maybeEmitter.onError(new NetworkException(i, str, scene, stepEV, jSONObject2, c0v19));
            }
        };
        if (!PhoneRelatedRequestUseSaaSOpt.LIZ()) {
            BDAccountDelegate.createBDAccountApi(this.LIZJ.getContext()).LJJIJIIJI(this.LIZLLL, this.LJ, linkedHashMap, r3);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZJ), null, null, new SmsLoginContinueTransformer$requestInSaas$1(this, r3, null), 3, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C793820UyH(BaseAccountFlowFragment fragment, String phoneNumber, String smsCodeKey, Map<String, String> map) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(smsCodeKey, "smsCodeKey");
        this.LIZJ = fragment;
        this.LIZLLL = phoneNumber;
        this.LJ = smsCodeKey;
        this.LJFF = map;
    }
}
