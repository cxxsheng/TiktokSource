package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.user.network.UserApi;
import io.reactivex.MaybeEmitter;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Uza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794630Uza extends AbstractC794300Uz3<C795340V1t> {
    public final BaseAccountFlowFragment LIZJ;
    public final OneLoginPhoneBean LIZLLL;
    public final Scene LJ;
    public final Step LJFF;

    @Override // X.AbstractC794300Uz3
    public final Map<String, String> LJFF(JSONObject jSONObject) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZJ;
        Intrinsics.checkNotNull(c793650Uy0);
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "one_click"), TuplesKt.to("carrier_verify_type", "mask"), TuplesKt.to("platform", "carrier_mask_login"), TuplesKt.to("trust_one_click_is_show", ProfileManager.VERSION), TuplesKt.to("is_intermediate_process", ProfileManager.VERSION)));
        c793650Uy0.LJ(LIZ(jSONObject));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        return map;
    }

    public final Map<String, String> LJI(JSONObject jSONObject) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZJ;
        Intrinsics.checkNotNull(c793650Uy0);
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "one_click"), TuplesKt.to("carrier_verify_type", "mask"), TuplesKt.to("platform", "carrier_mask_login")));
        c793650Uy0.LJ(LIZIZ(jSONObject));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0Uyc] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C795340V1t> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        final C795740V3h c795740V3h = C793460Uxh.LIZ().LJ;
        C798360VDj.LIZIZ.LIZLLL();
        ?? r3 = new AbstractC795540V2n<C795340V1t>() { // from class: X.0Uyc
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) throws JSONException {
                C795340V1t c795340V1t = (C795340V1t) baseApiResponse;
                c795740V3h.LIZIZ();
                C798360VDj.LIZIZ.LJ();
                if (c795340V1t == null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("flag_id", true);
                    MaybeEmitter<C795340V1t> maybeEmitter = emitter;
                    C794630Uza c794630Uza = this;
                    maybeEmitter.onError(new NetworkException(-1, "no data", c794630Uza.LJ, c794630Uza.LJFF, jSONObject, c795340V1t));
                    this.LJII(false, null, "success with null response", c795340V1t);
                    return;
                }
                emitter.onSuccess(c795340V1t);
                emitter.onComplete();
                this.LJII(true, null, null, c795340V1t);
            }

            @Override // X.AbstractC795540V2n
            public final void LIZLLL(BaseApiResponse baseApiResponse, int i) throws JSONException {
                JSONObject jSONObject;
                String str;
                C795340V1t c795340V1t = (C795340V1t) baseApiResponse;
                if (c795340V1t == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("flag_id", true);
                    MaybeEmitter<C795340V1t> maybeEmitter = emitter;
                    C794630Uza c794630Uza = this;
                    maybeEmitter.onError(new NetworkException(-1, "no data", c794630Uza.LJ, c794630Uza.LJFF, jSONObject2, c795340V1t));
                } else {
                    JSONObject jSONObject3 = c795340V1t.result;
                    if (jSONObject3 == null || (jSONObject = jSONObject3.optJSONObject("data")) == null) {
                        jSONObject = new JSONObject();
                    }
                    jSONObject.put("flag_id", true);
                    MaybeEmitter<C795340V1t> maybeEmitter2 = emitter;
                    String str2 = c795340V1t.errorMsg;
                    C794630Uza c794630Uza2 = this;
                    maybeEmitter2.onError(new NetworkException(i, str2, c794630Uza2.LJ, c794630Uza2.LJFF, jSONObject, c795340V1t));
                }
                C794630Uza c794630Uza3 = this;
                Integer numValueOf = Integer.valueOf(i);
                if (c795340V1t != null) {
                    str = c795340V1t.mDetailErrorMsg;
                } else {
                    str = null;
                }
                c794630Uza3.LJII(false, numValueOf, str, c795340V1t);
            }
        };
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("mix_mode", ProfileManager.VERSION), TuplesKt.to("d_ticket", C0HV3.LIZ(KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "aweme_user", 0).getString("one_login_d_ticket", ""))));
        boolean z = C795230V1i.LIZ;
        HashMap<String, String> mapLIZ = UserApi.LIZ();
        Intrinsics.checkNotNullExpressionValue(mapLIZ, "buildQueryLiteUserParams(...)");
        C795230V1i.LIZIZ(mapLIZ);
        mapMutableMapOf.putAll(mapLIZ);
        c795740V3h.LIZ("/auth/mask_mobile_one_login/");
        BDAccountDelegate.createBDAccountApi(this.LIZJ.getContext()).LJJIIJZLJL(this.LIZLLL.getMobile(), mapMutableMapOf, r3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C794630Uza(BaseAccountFlowFragment fragment, OneLoginPhoneBean phoneBean, Scene scene, Step step) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneBean, "phoneBean");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZJ = fragment;
        this.LIZLLL = phoneBean;
        this.LJ = scene;
        this.LJFF = step;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(boolean r9, java.lang.Integer r10, java.lang.String r11, X.C795340V1t r12) {
        /*
            r8 = this;
            r1 = 1
            if (r9 == 0) goto L29
            org.json.JSONObject r0 = X.AbstractC794300Uz3.LIZLLL(r12)
            java.util.Map r1 = r8.LJI(r0)
            r0 = 0
            X.C0V2E.LIZJ(r0, r1)
            X.0VBu r1 = X.C798360VDj.LIZIZ
            java.lang.String r0 = "carrier_one_key"
            r1.LJI(r0)
            org.json.JSONObject r0 = X.AbstractC794300Uz3.LIZLLL(r12)
            java.util.Map r0 = r8.LJI(r0)
            r1.LIZ(r0)
        L21:
            r6 = r9 ^ 1
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            goto L35
        L29:
            org.json.JSONObject r0 = X.AbstractC794300Uz3.LIZLLL(r12)
            java.util.Map r0 = r8.LJFF(r0)
            X.C0V2E.LIZJ(r1, r0)
            goto L21
        L35:
            java.lang.String r1 = "carrier_type"
            com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean r0 = r8.LIZLLL     // Catch: org.json.JSONException -> L8f
            java.lang.String r7 = r0.getFromMobLabel()     // Catch: org.json.JSONException -> L8f
            if (r7 == 0) goto L89
            int r0 = r7.hashCode()     // Catch: org.json.JSONException -> L8f
            java.lang.String r4 = "china_unicom"
            java.lang.String r3 = "china_mobile"
            java.lang.String r2 = "china_telecom"
            switch(r0) {
                case -1429363305: goto L4d;
                case -1068855134: goto L56;
                case -944421142: goto L5f;
                case -880936273: goto L68;
                case -840542575: goto L71;
                case 472856714: goto L7a;
                case 701169273: goto L83;
                default: goto L4c;
            }
        L4c:
            goto L89
        L4d:
            java.lang.String r0 = "telecom"
            boolean r0 = r7.equals(r0)     // Catch: org.json.JSONException -> L8f
            if (r0 != 0) goto L6f
            goto L89
        L56:
            java.lang.String r0 = "mobile"
            boolean r0 = r7.equals(r0)     // Catch: org.json.JSONException -> L8f
            if (r0 != 0) goto L81
            goto L89
        L5f:
            java.lang.String r0 = "unicom_v2"
            boolean r0 = r7.equals(r0)     // Catch: org.json.JSONException -> L8f
            if (r0 != 0) goto L8b
            goto L89
        L68:
            boolean r0 = r7.equals(r2)     // Catch: org.json.JSONException -> L8f
            if (r0 != 0) goto L6f
            goto L89
        L6f:
            r4 = r2
            goto L8b
        L71:
            java.lang.String r0 = "unicom"
            boolean r0 = r7.equals(r0)     // Catch: org.json.JSONException -> L8f
            if (r0 != 0) goto L8b
            goto L89
        L7a:
            boolean r0 = r7.equals(r3)     // Catch: org.json.JSONException -> L8f
            if (r0 != 0) goto L81
            goto L89
        L81:
            r4 = r3
            goto L8b
        L83:
            boolean r0 = r7.equals(r4)     // Catch: org.json.JSONException -> L8f
            if (r0 != 0) goto L8b
        L89:
            java.lang.String r4 = ""
        L8b:
            r5.put(r1, r4)     // Catch: org.json.JSONException -> L8f
            goto L9e
        L8f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ac.bu.n.tra19.log4.one6"
            java.lang.String r2 = "mores"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L9e:
            if (r10 == 0) goto La9
            int r1 = r10.intValue()
            java.lang.String r0 = "error_code"
            r5.put(r0, r1)
        La9:
            if (r11 == 0) goto Lb0
            java.lang.String r0 = "error_desc"
            r5.put(r0, r11)
        Lb0:
            java.lang.String r0 = "d_ticket"
            com.ss.android.ugc.aweme.base.TerminalMonitor.monitorStatusRate(r0, r6, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C794630Uza.LJII(boolean, java.lang.Integer, java.lang.String, X.0V1t):void");
    }
}
