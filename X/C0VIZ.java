package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.common.applog.AppLog;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.bindmobile.DYBindMobileActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyBindFragment;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyThirdLoginForceBindFragment;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VIZ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VIZ extends C0V73 {
    public final int LIZIZ;
    public final Scene LIZJ;
    public final Step LIZLLL;
    public final JSONObject LJ;

    public final void LJII() throws JSONException {
        final Bundle extras;
        FragmentActivity fragmentActivity;
        String strOptString;
        String string;
        String strRelease;
        Sequence<Map.Entry> sequenceAsSequence;
        String str;
        MediatorLiveData<String> mediatorLiveData;
        Set<String> setKeySet;
        String string2 = null;
        if (this.LIZ.getActivity() instanceof DYBindMobileActivity) {
            FragmentActivity activity = this.LIZ.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.bindmobile.DYBindMobileActivity");
            DYBindMobileActivity dYBindMobileActivity = (DYBindMobileActivity) activity;
            extras = dYBindMobileActivity.t4();
            fragmentActivity = dYBindMobileActivity;
        } else {
            FragmentActivity activity2 = this.LIZ.getActivity();
            if (activity2 == null) {
                return;
            }
            Intent intent = activity2.getIntent();
            if (intent != null) {
                extras = intent.getExtras();
                fragmentActivity = activity2;
            } else {
                extras = null;
                fragmentActivity = activity2;
            }
        }
        C0VKN c0vkn = new C0VKN(extras) { // from class: X.0VIl
            @Override // X.C0VKN
            public final void LIZ(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                super.LIZ(bundle);
                this.LJIIJ = bundle.getString("_bytedance_params_optional_scope0");
                this.LJIIJJI = bundle.getString("_bytedance_params_optional_scope1");
            }

            @Override // X.C0VKN
            public final void LIZIZ(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                super.LIZIZ(bundle);
                bundle.putString("_bytedance_params_optional_scope0", this.LJIIJ);
                bundle.putString("_bytedance_params_optional_scope1", this.LJIIJJI);
            }
        };
        C799640VIh c799640VIh = new C799640VIh();
        c799640VIh.LJII(c0vkn.LIZLLL);
        c799640VIh.LJIIIIZZ(c0vkn.LIZIZ);
        c799640VIh.LJIIIZ(c0vkn.LIZJ);
        c799640VIh.LJIIJ(c0vkn.LJI);
        c799640VIh.LJIILIIL(c0vkn.LJIIIZ);
        c799640VIh.LJIILJJIL(c0vkn.LJ);
        c799640VIh.LJIIJJI(c0vkn.LJIIJ);
        c799640VIh.LJIIL(c0vkn.LJIIJJI);
        String json = GsonProtectorUtils.toJson(new Gson(), c799640VIh);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Keva repo = Keva.getRepo("auth_third_app_info");
        repo.storeString("auth_third_bundle", json);
        Bundle bundle = c0vkn.LIZ;
        JSONObject jSONObject = new JSONObject();
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            for (String str2 : setKeySet) {
                jSONObject.put(str2, bundle.get(str2));
            }
            repo.storeString("auth_bindle_extras_key", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        JSONObject jSONObject2 = this.LJ;
        if (jSONObject2 == null || (strOptString = jSONObject2.optString("next_url")) == null) {
            strOptString = "";
        }
        Bundle arguments = this.LIZ.getArguments();
        if (arguments != null) {
            string = arguments.getString("not_login_ticket");
        } else {
            string = null;
        }
        Bundle arguments2 = this.LIZ.getArguments();
        if (arguments2 != null && arguments2.getBoolean("is_in_hotsoon_qq_bind") && string != null && string.length() != 0) {
            Bundle arguments3 = this.LIZ.getArguments();
            if (arguments3 != null) {
                string2 = arguments3.getString("profile_key");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strOptString);
            sb.append("&not_login_ticket=");
            sb.append(string);
            sb.append("&need_customize_success=1&profile_key=");
            sb.append(string2);
            strRelease = StringBuilderCache.release(sb);
            if (Intrinsics.areEqual(this.LIZ.getEnterFrom(), "faq_qq_question")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("&enter_type=qq_retrieve_bind");
                strRelease = StringBuilderCache.release(sb2);
            }
            BaseAccountFlowFragment baseAccountFlowFragment = this.LIZ;
            if (baseAccountFlowFragment instanceof OneKeyThirdLoginForceBindFragment) {
                str = "oneclick_bind";
            } else {
                str = "sms_bind";
            }
            C0V5O c0v5oLIZ = C0V6W.LIZ(baseAccountFlowFragment.getActivity());
            if (c0v5oLIZ != null && (mediatorLiveData = c0v5oLIZ.c) != null) {
                mediatorLiveData.setValue(str);
            }
            AccountMobHelper.LJII(this.LIZ.getEnterFrom(), "", str, "", "", null);
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strOptString);
            sb3.append("&should_login_now=true");
            strRelease = StringBuilderCache.release(sb3);
        }
        if (strRelease.length() > 0) {
            JSONObject jSONObject3 = new JSONObject();
            Map<String, String> mapAddRequestHeader = TTTokenManager.addRequestHeader(strRelease);
            if (mapAddRequestHeader != null && (sequenceAsSequence = MapsKt___MapsKt.asSequence(mapAddRequestHeader)) != null) {
                for (Map.Entry entry : sequenceAsSequence) {
                    jSONObject3.put((String) entry.getKey(), entry.getValue());
                }
            }
            String strAddCommonParams = AppLog.addCommonParams(LJFF(strRelease), false);
            Intrinsics.checkNotNullExpressionValue(strAddCommonParams, "addCommonParams(...)");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            C799350VHe.LIZLLL(fragmentActivity, strAddCommonParams, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0245  */
    @Override // X.C0V73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 760
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VIZ.LIZ():boolean");
    }

    public final String LJFF(String str) {
        Map<String, String> mapLIZIZ;
        Bundle arguments = this.LIZ.getArguments();
        if (arguments != null && (mapLIZIZ = C1837340xnt.LIZIZ(arguments, "bind_conflict_error_extra_mob")) != null && !mapLIZIZ.isEmpty()) {
            for (Map.Entry<String, String> entry : mapLIZIZ.entrySet()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('&');
                sb.append(entry.getKey());
                sb.append('=');
                sb.append(entry.getValue());
                str = StringBuilderCache.release(sb);
            }
        }
        return str;
    }

    public final void LJI(boolean z) {
        FragmentActivity activity = this.LIZ.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.bindmobile.DYBindMobileActivity");
        DYBindMobileActivity dYBindMobileActivity = (DYBindMobileActivity) activity;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LIZLLL("enter_from", this.LIZ.getEnterFrom());
        if (this.LIZ instanceof OneKeyBindFragment) {
            c793650Uy0.LIZLLL("bind_type", "oneclick_bind");
        } else {
            c793650Uy0.LIZLLL("bind_type", "sms_bind");
        }
        c793650Uy0.LIZLLL("platform", C0VHK.LIZ(C0VIQ.LIZIZ(this.LIZ.getEnterFrom())));
        c793650Uy0.LIZ(1057, "error_code");
        c793650Uy0.LIZLLL("fail_info", "");
        c793650Uy0.LIZLLL("is_trust", ProfileManager.VERSION);
        String string = null;
        if (!z) {
            Context context = this.LIZ.getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f11196e);
            }
            c793650Uy0.LIZLLL("click_button", string);
        } else {
            Context context2 = this.LIZ.getContext();
            if (context2 != null) {
                string = context2.getString(R.string.__res_0x7f111d15);
            }
            c793650Uy0.LIZLLL("click_button", string);
        }
        c793650Uy0.LIZLLL("platform", "");
        c793650Uy0.LIZLLL("oauth_client_key", dYBindMobileActivity.t4().getString("_bytedance_params_client_key"));
        c793650Uy0.LIZLLL("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_conflict_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.network.errorhandler.BindConflictErrorHandler", "com.ss.android.ugc.aweme.account.business.network.errorhandler.BindConflictErrorHandler", "clickDialogMob", "(ZZ)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0VIZ(BaseAccountFlowFragment fragment, int i, Scene scene, Step step, JSONObject jSONObject) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZIZ = i;
        this.LIZJ = scene;
        this.LIZLLL = step;
        this.LJ = jSONObject;
    }
}
