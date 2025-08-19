package X;

import O.O;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Uz8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794350Uz8<T, K> implements MaybeOnSubscribe<C0V19<C798810VFc>> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Map<T, K> LJFF;
    public final String LJI;
    public final boolean LJII;
    public final HashMap<String, String> LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0Uz9] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C0V19<C798810VFc>> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJJI(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, new AbstractC794370UzA(this) { // from class: X.0Uz9
            public final /* synthetic */ C794350Uz8<T, K> c;

            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C798810VFc> c0v19) {
                if (c0v19 != null) {
                    String enterFrom = this.c.LIZ.getEnterFrom();
                    if (TextUtils.equals(C796440V5z.LJIILL, "authentication")) {
                        enterFrom = "overseas_user_verify";
                    }
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    c793650Uy0.LJFF("enter_from", enterFrom);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("phone_bundling_success", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.network.transformer.ChangeMobileTransformer", "com.ss.android.ugc.aweme.account.business.network.transformer.ChangeMobileTransformer$subscribe$1", "onSuccess", "(Lcom/bytedance/sdk/account/api/call/MobileApiResponse;)V", "0");
                    this.c.LIZ(true, c0v19);
                    TerminalMonitor.monitorStatusRate("monitor_rebind_phone", 0, C21060086t.LIZ(0, "", "changePhone"));
                    C796200V5b.LIZ().LIZLLL = true;
                    emitter.onSuccess(c0v19);
                } else {
                    emitter.onError(new NetworkException(-1, "no data", Scene.MODIFY_PHONE, Step.CHANGE_MOBILE_VERIFY, null, c0v19));
                }
                emitter.onComplete();
            }

            {
                this.c = this;
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            public final void LIZLLL(C0V19<C798810VFc> c0v19, int i) {
                String str;
                String str2;
                JSONObject jSONObject;
                int i2;
                T t2;
                JSONObject jSONObject2;
                if (C796200V5b.LIZ().LIZLLL) {
                    FragmentActivity activity = this.c.LIZ.getActivity();
                    if (activity != null) {
                        activity.finish();
                        return;
                    }
                    return;
                }
                String str3 = null;
                if (c0v19 != null) {
                    str = c0v19.errorMsg;
                } else {
                    str = null;
                }
                TerminalMonitor.monitorStatusRate("monitor_rebind_phone", 1, C21060086t.LIZ(i, str, "changePhone"));
                if (i != 1057) {
                    this.c.LIZ(false, c0v19);
                } else {
                    BaseAccountFlowFragment baseAccountFlowFragment = this.c.LIZ;
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    C794350Uz8<T, K> c794350Uz8 = this.c;
                    c794350Uz8.LIZ.appendCommonParams(c793650Uy0, c794350Uz8.LJIIIIZZ);
                    C0V5I.LIZIZ(c794350Uz8.LIZ, c793650Uy0);
                    Map<String, String> map = c793650Uy0.LIZ;
                    Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
                    C0V5I.LIZ(baseAccountFlowFragment, map);
                }
                MaybeEmitter<C0V19<C798810VFc>> maybeEmitter = emitter;
                if (c0v19 == null || (str2 = c0v19.errorMsg) == null) {
                    str2 = "";
                }
                Scene scene = Scene.MODIFY_PHONE;
                Step step = Step.CHANGE_MOBILE_VERIFY;
                if (c0v19 != null && (t2 = c0v19.LIZ) != 0 && (jSONObject2 = t2.LIZLLL) != null) {
                    jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "data");
                } else {
                    jSONObject = null;
                }
                maybeEmitter.onError(new NetworkException(i, str2, scene, step, jSONObject, c0v19));
                MobClickHelper.onEvent(AppContextManager.INSTANCE.getApplicationContext(), "toast_show", "psd_error", C800460VLl.LIZLLL(), 0L);
                C794350Uz8<T, K> c794350Uz82 = this.c;
                if (c794350Uz82.LJII) {
                    String str4 = c794350Uz82.LJI;
                    if (c0v19 != null) {
                        i2 = c0v19.mDetailErrorCode;
                    } else {
                        i2 = -1;
                    }
                    if (c0v19 != null) {
                        str3 = c0v19.mDetailErrorMsg;
                    }
                    C0VHP.LJII(1, i2, str4, O.C("ChangeMobileTransformer Error:", str3));
                }
            }
        });
    }

    public final void LIZ(boolean z, C0V19<C798810VFc> c0v19) {
        int i;
        String str;
        HashMap<String, String> map = new HashMap<>();
        if (!z) {
            map.put("status", "fail");
            if (c0v19 != null) {
                i = c0v19.error;
            } else {
                i = -1;
            }
            map.put("error_code", String.valueOf(i));
            if (c0v19 == null || (str = c0v19.errorMsg) == null) {
                str = "";
            }
            map.put("fail_info", str);
        } else {
            map.put("status", "success");
        }
        HashMap<String, String> map2 = this.LJIIIIZZ;
        if (map2 != null) {
            map.putAll(map2);
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        this.LIZ.appendCommonParams(c793650Uy0, map);
        C0V5I.LIZIZ(this.LIZ, c793650Uy0);
        Map<String, String> map3 = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map3, "builder(...)");
        C0V4L.LIZJ(AccountMobHelper.LIZLLL(), map3);
    }

    public C794350Uz8(C0V4D fragment, String mobile, String code, String captcha, String ticket, Map map, String enterFrom, boolean z, HashMap map2) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(captcha, "captcha");
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = fragment;
        this.LIZIZ = mobile;
        this.LIZJ = code;
        this.LIZLLL = captcha;
        this.LJ = ticket;
        this.LJFF = map;
        this.LJI = enterFrom;
        this.LJII = z;
        this.LJIIIIZZ = map2;
    }
}
