package X;

import android.content.Context;
import android.os.Bundle;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyThirdLoginForceBindFragment;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uzr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794800Uzr implements MaybeOnSubscribe<C810080VjP> {
    public final BaseAccountFlowFragment LIZ;
    public final C794840Uzv LIZIZ;

    public final HashMap<String, String> LIZ() {
        boolean z;
        String string;
        String string2;
        HashMap<String, String> map = new HashMap<>();
        map.put("bind_type", "oneclick_bind");
        map.put("mobile_type", LiveAudienceAvatarConfig.DEFAULT);
        map.put("bind_channel", "bind_oneclickbind");
        map.put("uid_type", AccountMobHelper.LIZLLL());
        Bundle arguments = this.LIZ.getArguments();
        if (arguments != null && arguments.containsKey("creds_guide_type")) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            Bundle arguments2 = this.LIZ.getArguments();
            if (arguments2 == null || (string2 = arguments2.getString("creds_guide_type")) == null) {
                string2 = "";
            }
            map.put("creds_guide_type", string2);
        }
        Bundle arguments3 = this.LIZ.getArguments();
        if (arguments3 != null && arguments3.containsKey("creds_guide_task_id")) {
            Bundle arguments4 = this.LIZ.getArguments();
            if (arguments4 != null && (string = arguments4.getString("creds_guide_task_id")) != null) {
                str = string;
            }
            map.put("creds_guide_task_id", str);
        }
        return map;
    }

    public final void LIZIZ(HashMap<String, String> map) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        this.LIZ.appendCommonParams(c793650Uy0, LIZ());
        C0V5I.LIZIZ(this.LIZ, c793650Uy0);
        c793650Uy0.LIZLLL("button", "next");
        c793650Uy0.LJ(map);
        Map<String, String> map2 = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
        C0V4L.LIZJ(AccountMobHelper.LIZLLL(), map2);
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C810080VjP> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        InterfaceC799770VIu interfaceC799770VIuLJIIJJI = C800460VLl.LJIIJJI();
        final Context context = this.LIZ.getContext();
        AbstractC794780Uzp abstractC794780Uzp = new AbstractC794780Uzp(context) { // from class: X.0Uzs
            /* JADX WARN: Can't wrap try/catch for region: R(15:4|(13:15|(1:17)|14|42|18|(1:20)|21|25|(3:27|(1:29)|30)(1:41)|(1:32)|33|(1:37)|38)(1:10)|11|(1:13)|14|42|18|(0)|21|25|(0)(0)|(0)|33|(2:35|37)|38) */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
            
                r8 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, "c.s.a.u.aw.ac.bu.n.tra19.one5", "hbier", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r8, "aweme-account-throwable");
                r8 = -1;
             */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0096  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00ba  */
            @Override // X.InterfaceC794820Uzt
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(X.C0V1C r15) throws org.json.JSONException, java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 225
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C794810Uzs.LIZJ(X.0V1C):void");
            }

            @Override // X.InterfaceC794820Uzt
            public final void LIZLLL(C0V19<C794860Uzx> c0v19) {
                C810030VjK c810030VjK;
                boolean z;
                Context context2;
                final C794800Uzr c794800Uzr = this.LJIIIIZZ;
                final MaybeEmitter<C810080VjP> maybeEmitter = emitter;
                c794800Uzr.getClass();
                if (c0v19 != null) {
                    String str = "";
                    C21060086t.LIZIZ(0, 0, "oneKeyBind", "");
                    HashMap<String, String> map = new HashMap<>();
                    map.put("status", "success");
                    c794800Uzr.LIZIZ(map);
                    C794860Uzx c794860Uzx = (C794860Uzx) c0v19.LIZ;
                    if (c794860Uzx != null) {
                        c810030VjK = c794860Uzx.LJFF;
                    } else {
                        c810030VjK = null;
                    }
                    if (c810030VjK != null) {
                        if (Intrinsics.areEqual(c794800Uzr.LIZIZ.LIZLLL.k, "8502") && (context2 = c794800Uzr.LIZ.getContext()) != null) {
                            DuxToast.showText(context2, R.string.__res_0x7f1166e8);
                        }
                        Bundle arguments = c794800Uzr.LIZ.getArguments();
                        if (arguments != null && arguments.getBoolean("is_in_hotsoon_qq_bind")) {
                            HashMap<String, String> map2 = new HashMap<>();
                            map2.put("status", "success");
                            c794800Uzr.LIZIZ(map2);
                        }
                        C794840Uzv c794840Uzv = c794800Uzr.LIZIZ;
                        String str2 = c794840Uzv.LIZIZ;
                        String str3 = c794840Uzv.LIZ;
                        ThirdPartyAuthInfo thirdPartyAuthInfo = c794840Uzv.LIZLLL;
                        AbsApiCall<C795340V1t> absApiCall = new AbsApiCall<C795340V1t>() { // from class: X.0Uz0
                            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                            public final void onResponse(BaseApiResponse baseApiResponse) {
                                C795340V1t c795340V1t = (C795340V1t) baseApiResponse;
                                if (c795340V1t == null) {
                                    maybeEmitter.onError(new Exception("response failed"));
                                    maybeEmitter.onComplete();
                                    return;
                                }
                                C810030VjK c810030VjK2 = c795340V1t.LIZ;
                                if (c810030VjK2 == null) {
                                    BaseAccountFlowFragment baseAccountFlowFragment = c794800Uzr.LIZ;
                                    int i = c795340V1t.error;
                                    String str4 = c795340V1t.errorMsg;
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    C0V6R.LIZLLL(baseAccountFlowFragment, i, str4, Scene.LOGIN, baseAccountFlowFragment.EV(), null, c795340V1t);
                                    maybeEmitter.onComplete();
                                    return;
                                }
                                maybeEmitter.onSuccess(c810030VjK2);
                            }
                        };
                        if (c794800Uzr.LIZ.getContext() != null) {
                            String str4 = thirdPartyAuthInfo.a;
                            Intrinsics.checkNotNullExpressionValue(str4, "getToken(...)");
                            if (str4.length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                ((C0VF9) C0VF9.LJII()).LIZJ(thirdPartyAuthInfo.k, str2, thirdPartyAuthInfo.a, thirdPartyAuthInfo.c, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("profile_key", str3)), absApiCall);
                            } else {
                                String str5 = thirdPartyAuthInfo.e;
                                Intrinsics.checkNotNullExpressionValue(str5, "getCode(...)");
                                if (str5.length() > 0) {
                                    ((C0VF9) C0VF9.LJII()).LJI(thirdPartyAuthInfo.k, str2, thirdPartyAuthInfo.e, thirdPartyAuthInfo.c, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("profile_key", str3)), absApiCall);
                                } else {
                                    maybeEmitter.onError(new Exception("access token and auth code are both empty"));
                                    maybeEmitter.onComplete();
                                }
                            }
                        }
                    } else {
                        Bundle arguments2 = c794800Uzr.LIZ.getArguments();
                        if (arguments2 != null && arguments2.getBoolean("is_in_hotsoon_qq_bind")) {
                            HashMap<String, String> map3 = new HashMap<>();
                            map3.put("status", "fail");
                            map3.put("error_code", String.valueOf(c0v19.error));
                            String str6 = c0v19.errorMsg;
                            if (str6 != null) {
                                str = str6;
                            }
                            map3.put("fail_info", str);
                            c794800Uzr.LIZIZ(map3);
                        }
                        BaseAccountFlowFragment baseAccountFlowFragment = c794800Uzr.LIZ;
                        C0V6R.LIZLLL(baseAccountFlowFragment, -10000, "the info is null", Scene.LOGIN, baseAccountFlowFragment.EV(), null, c0v19);
                        maybeEmitter.onComplete();
                    }
                } else {
                    maybeEmitter.onError(new NetworkException(-1, "no data", Scene.BIND_PHONE, Step.PHONE_BIND, null, c0v19));
                }
                maybeEmitter.onComplete();
            }
        };
        Map<String, String> map = this.LIZIZ.LIZJ;
        if (map != null) {
            abstractC794780Uzp.LJ = "";
            abstractC794780Uzp.LJFF = 0;
            abstractC794780Uzp.LIZ = map;
        }
        interfaceC799770VIuLJIIJJI.LJ(abstractC794780Uzp);
    }

    public C794800Uzr(OneKeyThirdLoginForceBindFragment fragment, C794840Uzv params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = fragment;
        this.LIZIZ = params;
    }
}
