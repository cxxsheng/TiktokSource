package X;

import Y.AActionS575S0100000_9;
import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import android.text.TextUtils;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.experiment.PhoneRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.experiment.RestRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.subaccount.ChooseSubAccountFragment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.InterceptResult;
import com.ss.android.ugc.aweme.cert_api.CertService;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0V60, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V60 implements C0VOG {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f2325m = 0;
    public Activity a;
    public String b;
    public int c;
    public boolean d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public int l;

    @Override // X.C0VOG
    public final /* synthetic */ InterceptResult LIZIZ(String str, String str2, int i, Map map) {
        return C0VOP.LIZ(this, str, null, str2, i, map);
    }

    public final void LIZJ(int i) {
        String str;
        int i2 = this.l;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    str = "";
                } else {
                    str = "third_login";
                }
            } else {
                str = "password_login";
            }
        } else {
            str = "sms_login";
        }
        C0VHP.LJIILJJIL(i, this.c, str);
    }

    public static void LIZLLL(String str) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", "login");
        c793650Uy0.LJFF("verify_channel", "authentication");
        c793650Uy0.LJFF("result", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("verify_response", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.service.interceptor.OverseaForceVerifyInterceptor", "com.ss.android.ugc.aweme.account.service.interceptor.OverseaForceVerifyInterceptor", "onVerifyResponse", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.C0VOG
    public final Map<String, String> LIZ(String str, Request request, String str2, int i, Map<String, String> map) throws UnsupportedEncodingException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Map<String, String> map2;
        Object second;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return null;
        }
        this.a = currentActivity;
        this.b = str;
        this.c = i;
        int i2 = 2;
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/passport/mobile/sms_login/", false, 2, (Object) null)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = 1;
        } else {
            Lazy lazy = RestRelatedRequestUseSaaSOpt.LIZ;
            if (!RestRelatedRequestUseSaaSOpt.LIZ(this.b)) {
                String str3 = this.b;
                if (str3 != null && StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) "/passport/auth/login/", false, 2, (Object) null)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    i2 = 3;
                } else {
                    String str4 = this.b;
                    if (str4 != null && StringsKt__StringsKt.contains$default((CharSequence) str4, (CharSequence) "/passport/email/quick_login/", false, 2, (Object) null)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        i2 = 4;
                    } else {
                        i2 = 0;
                    }
                }
            }
        }
        this.l = i2;
        if (map != null) {
            this.k = StringUtils.decryptWithXor(map.get("mobile"), new Boolean[0]);
            StringUtils.decryptWithXor(map.get("code"), new Boolean[0]);
            this.j = map.get("ticket");
            this.d = Intrinsics.areEqual(map.get("register_new_user"), "true");
        }
        if (str2 != null && str2.length() != 0) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z4) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str2).optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    this.e = jSONObjectOptJSONObject.optString("not_login_ticket");
                    this.g = jSONObjectOptJSONObject.optString("profile_key");
                    this.f = jSONObjectOptJSONObject.optString("auth_ticket");
                    this.h = jSONObjectOptJSONObject.optString("sms_code_key");
                    this.i = jSONObjectOptJSONObject.optString("email_code_key");
                    String str5 = this.j;
                    if (str5 == null) {
                        str5 = "";
                    }
                    this.j = jSONObjectOptJSONObject.optString("verify_ticket", str5);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.se.int2.OverseaForceVerifyInterceptor", "pares1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url = ");
        sb.append(str);
        sb.append("after parse: verifyTicket = ");
        sb.append(this.j);
        sb.append("authTicket = ");
        sb.append(this.f);
        sb.append(" notLoginTicket = ");
        sb.append(this.e);
        AccountLog.LIZJ("OverseaVerifyInterceptor", StringBuilderCache.release(sb));
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        HashMap<String, String> map3 = new HashMap<>();
        int appId = AppContextManager.INSTANCE.getAppId();
        map3.put(Scene.SCENE_SERVICE, "douyin_oversea_risky_account_face_auth_passport_register");
        map3.put("mode", "0");
        map3.put("cert_app_id", String.valueOf(appId));
        String str6 = this.f;
        if (str6 == null) {
            str6 = "";
        }
        map3.put("ticket", str6);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("userInfo  = ");
        sb2.append(map3);
        AccountLog.LIZJ("OverseaVerifyInterceptor", StringBuilderCache.release(sb2));
        CertService certService = CertService.Companion.get();
        Activity activity = this.a;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            activity = null;
        }
        certService.LIZJ(activity, map3, new IAwemeCert.H5CallbackProxy() { // from class: X.0V61
            @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.H5CallbackProxy
            public final void onH5Close(JSONObject jsonObject) {
                JSONObject jSONObjectOptJSONObject2;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                JSONObject jSONObjectOptJSONObject3 = jsonObject.optJSONObject("ext_data");
                if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject3.optJSONObject("state")) != null && jSONObjectOptJSONObject2.optInt("living_detect_state", 0) == 1) {
                    taskCompletionSource.LIZJ(1);
                    return;
                }
                if (jsonObject.optInt("error_code", 0) == -10000) {
                    Activity activity2 = this.a;
                    if (activity2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activity");
                        activity2 = null;
                    }
                    DmtToast.makeNeutralToast(activity2, "实名操作失败，请稍后重试").show();
                }
                taskCompletionSource.LIZJ(0);
            }
        }, new IAwemeCert.IWebEventCallbackProxy() { // from class: X.0V62
            @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IWebEventCallbackProxy
            public void onWebEvent(String str7, JSONObject jSONObject) {
            }
        }, true);
        Task task = taskCompletionSource.getTask();
        Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
        try {
            task.waitForCompletion();
        } catch (InterruptedException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.se.int2.OverseaForceVerifyInterceptor", "trtint", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        Integer num = (Integer) task.getResult();
        HashMap map4 = new HashMap();
        if (num != null && num.intValue() == 1) {
            LIZLLL("success");
            LIZJ(0);
            if (this.l == 1) {
                String str7 = this.f;
                TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                Activity activity2 = this.a;
                if (activity2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activity");
                    activity2 = null;
                }
                if (activity2 instanceof BaseAccountFlowActivity) {
                    Activity activity3 = this.a;
                    if (activity3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activity");
                        activity3 = null;
                    }
                    BaseAccountFlowFragment baseAccountFlowFragmentD4 = ((BaseAccountFlowActivity) activity3).d4();
                    if (baseAccountFlowFragmentD4 instanceof ChooseSubAccountFragment) {
                        baseAccountFlowFragmentD4 = C0V32.LIZIZ();
                    }
                    if (baseAccountFlowFragmentD4 == null) {
                        taskCompletionSource2.LIZJ(TuplesKt.to(Boolean.FALSE, null));
                    } else {
                        HashMap map5 = new HashMap();
                        if (!TextUtils.isEmpty(str7)) {
                            if (str7 == null) {
                                str7 = "";
                            }
                            map5.put("auth_ticket", str7);
                        }
                        if (this.d) {
                            map5.put("register_new_user", "true");
                        }
                        map5.put(Scene.SCENE_SERVICE, "douyin_oversea_risky_account_face_auth_passport_register");
                        if (PhoneRelatedRequestUseSaaSOpt.LIZ()) {
                            taskCompletionSource2.LIZJ(TuplesKt.to(Boolean.TRUE, "flag_account_saas_need_resend"));
                        } else {
                            String str8 = this.k;
                            if (str8 == null) {
                                str8 = "";
                            }
                            String str9 = this.h;
                            if (str9 == null) {
                                str9 = "";
                            }
                            NetworkHelper.LJJIJLIJ(baseAccountFlowFragmentD4, str8, str9, map5).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(taskCompletionSource2, (TaskCompletionSource<C0V52>) 389), 105)).doOnComplete(new AActionS575S0100000_9(taskCompletionSource2, 0)).LJIIL();
                        }
                    }
                    map2 = null;
                } else {
                    map2 = null;
                    taskCompletionSource2.LIZJ(TuplesKt.to(Boolean.FALSE, null));
                }
                Task task2 = taskCompletionSource2.getTask();
                Intrinsics.checkNotNullExpressionValue(task2, "getTask(...)");
                try {
                    task2.waitForCompletion();
                } catch (InterruptedException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ac.se.int2.OverseaForceVerifyInterceptor", "trtint", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
                Pair pair = (Pair) task2.getResult();
                if (pair != null && (second = pair.getSecond()) != null) {
                    map4.put(second, ProfileManager.VERSION);
                    if (!TextUtils.isEmpty(this.f)) {
                        String str10 = this.f;
                        if (str10 == null) {
                            str10 = "";
                        }
                        map4.put("auth_ticket", str10);
                    }
                    if (this.d) {
                        map4.put("register_new_user", "true");
                    }
                    if (!TextUtils.isEmpty(this.h)) {
                        String strEncryptWithXor = StringUtils.encryptWithXor(this.h);
                        Intrinsics.checkNotNullExpressionValue(strEncryptWithXor, "encryptWithXor(...)");
                        map4.put("sms_code_key", strEncryptWithXor);
                    }
                    map4.put(Scene.SCENE_SERVICE, "douyin_oversea_risky_account_face_auth_passport_register");
                } else {
                    return map2;
                }
            } else {
                if (!TextUtils.isEmpty(this.g)) {
                    String str11 = this.g;
                    if (str11 == null) {
                        str11 = "";
                    }
                    map4.put("profile_key", str11);
                }
                if (!TextUtils.isEmpty(this.f)) {
                    String str12 = this.f;
                    if (str12 == null) {
                        str12 = "";
                    }
                    map4.put("auth_ticket", str12);
                }
                map4.put(Scene.SCENE_SERVICE, "douyin_oversea_risky_account_face_auth_passport_register");
                if (!TextUtils.isEmpty(this.i)) {
                    String strEncryptWithXor2 = StringUtils.encryptWithXor(this.i);
                    Intrinsics.checkNotNullExpressionValue(strEncryptWithXor2, "encryptWithXor(...)");
                    map4.put("email_code_key", strEncryptWithXor2);
                    map4.put("mix_mode", ProfileManager.VERSION);
                }
                if (!TextUtils.isEmpty(this.h)) {
                    String strEncryptWithXor3 = StringUtils.encryptWithXor(this.h);
                    Intrinsics.checkNotNullExpressionValue(strEncryptWithXor3, "encryptWithXor(...)");
                    map4.put("sms_code_key", strEncryptWithXor3);
                    map4.put("mix_mode", ProfileManager.VERSION);
                    return map4;
                }
            }
            return map4;
        }
        LIZLLL("fail");
        LIZJ(1);
        return null;
    }
}
