package X;

import Y.AComparatorS72S0000000_19;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import androidx.core.app.ActivityCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.logout.LogoutManager;
import com.ss.android.ugc.aweme.account.common.GlobalListener;
import com.ss.android.ugc.aweme.account.event.AccountEventCode;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.account.web.GetHistoryUserInfo;
import com.ss.android.ugc.aweme.account.web.LoginSuccessJsHelper;
import com.ss.android.ugc.aweme.account.web.bridge.LoginFromH5Method;
import com.ss.android.ugc.aweme.account.web.jsbridge.CarrierAuthTokenMethod;
import com.ss.android.ugc.aweme.account.web.jsbridge.CarrierMaskPhoneMethod;
import com.ss.android.ugc.aweme.account.web.jsbridge.CarrierTypeMethod;
import com.ss.android.ugc.aweme.account.web.jsbridge.LocalPhoneNoMethod;
import com.ss.android.ugc.aweme.account.web.jsbridge.ShowVcdAccountDialogMethod;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.secapi.ISecApi;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vcq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C806010Vcq implements InterfaceC803700VXx {
    public final Map<String, IJavaMethod> LIZ(final WeakReference<Context> contextWrf, final IESJsBridge iesJsBridge) {
        Intrinsics.checkNotNullParameter(contextWrf, "contextWrf");
        Intrinsics.checkNotNullParameter(iesJsBridge, "iesJsBridge");
        return MapsKt__MapsKt.hashMapOf(new Pair("sendVerifyCode", new C802130VRw(contextWrf, iesJsBridge)), new Pair("validateVerifyCode", new C0VSC(contextWrf, iesJsBridge)), new Pair("localPhoneNo", new LocalPhoneNoMethod(contextWrf, iesJsBridge)), new Pair("getUserInfoByCookie", new IJavaMethod(iesJsBridge) { // from class: X.0VL4
            public final IESJsBridge a;

            {
                Intrinsics.checkNotNullParameter(iesJsBridge, "bridge");
                this.a = iesJsBridge;
            }

            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2;
                int i;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Calling with params: ");
                String str = null;
                if (jsMsg != null) {
                    jSONObject2 = jsMsg.params;
                } else {
                    jSONObject2 = null;
                }
                sb.append(jSONObject2);
                StringBuilderCache.release(sb);
                LoginMethodManager.LIZ.getClass();
                List list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.take(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.sortedWith(CollectionsKt___CollectionsKt.asSequence(LoginMethodManager.LIZ()), new AComparatorS72S0000000_19(26)), AFLambdaS377S0000000_19.get$arr$(268)), AFLambdaS377S0000000_19.get$arr$(269)), 5));
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("response", new JSONArray(GsonUtil.toJson(list)));
                    i = 1;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.web.br.get71", "cal", "org/json/JSONException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                    i = 0;
                }
                jSONObject3.put("code", i);
                IESJsBridge iESJsBridge = this.a;
                if (jsMsg != null) {
                    str = jsMsg.callback_id;
                }
                iESJsBridge.invokeJsCallback(str, jSONObject3);
            }
        }), new Pair("getHistoryUserInfo", new IJavaMethod(iesJsBridge) { // from class: X.0VL5
            public final IESJsBridge a;

            {
                Intrinsics.checkNotNullParameter(iesJsBridge, "bridge");
                this.a = iesJsBridge;
            }

            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2;
                int iOptInt;
                JSONObject jSONObject3;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Calling with params: ");
                String str = null;
                if (jsMsg != null) {
                    jSONObject2 = jsMsg.params;
                } else {
                    jSONObject2 = null;
                }
                sb.append(jSONObject2);
                StringBuilderCache.release(sb);
                int i = 0;
                if (jsMsg != null && (jSONObject3 = jsMsg.params) != null) {
                    iOptInt = jSONObject3.optInt("limit", 0);
                } else {
                    iOptInt = 0;
                }
                List listLIZ = GetHistoryUserInfo.LIZ(iOptInt);
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("response", new JSONArray(GsonUtil.toJson(listLIZ)));
                    i = 1;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.web.br.get98", "cal", "org/json/JSONException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                }
                jSONObject4.put("code", i);
                IESJsBridge iESJsBridge = this.a;
                if (jsMsg != null) {
                    str = jsMsg.callback_id;
                }
                iESJsBridge.invokeJsCallback(str, jSONObject4);
            }
        }), new Pair("getVcdStatus", new IJavaMethod(iesJsBridge) { // from class: X.0Vcy
            public final IESJsBridge a;

            {
                Intrinsics.checkNotNullParameter(iesJsBridge, "bridge");
                this.a = iesJsBridge;
            }

            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
                String str;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("enabled", C400101aG.LIZIZ() ? 1 : 0);
                IESJsBridge iESJsBridge = this.a;
                if (jsMsg != null) {
                    str = jsMsg.callback_id;
                } else {
                    str = null;
                }
                iESJsBridge.invokeJsCallback(str, jSONObject2);
            }
        }), new Pair("distributeLoginStatus", new IJavaMethod(iesJsBridge) { // from class: X.0VJO
            {
                Intrinsics.checkNotNullParameter(iesJsBridge, "bridge");
            }

            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) {
                JSONObject jSONObject2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Calling with params: ");
                JSONObject jSONObject3 = null;
                if (jsMsg != null) {
                    jSONObject3 = jsMsg.params;
                }
                sb.append(jSONObject3);
                StringBuilderCache.release(sb);
                try {
                    if (jsMsg == null || (jSONObject2 = jsMsg.params) == null) {
                        jSONObject2 = new JSONObject();
                    }
                    C800460VLl.LJIILIIL(new C799710VIo("", jSONObject2).LIZIZ);
                    C800380VLd c800380VLdLJIILJJIL = C800460VLl.LJIILJJIL();
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("block_bind_phone", true);
                    c800380VLdLJIILJJIL.getClass();
                    C800380VLd.LIZ(bundle);
                    GlobalListener.LIZ(5);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.web.br.not44", "cal", "org/json/JSONException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                }
            }
        }), new Pair("loginFromH5", new LoginFromH5Method(iesJsBridge)), new Pair("switchAccount", new IJavaMethod(contextWrf, iesJsBridge) { // from class: X.0VSF
            public final WeakReference<Context> a;

            {
                Intrinsics.checkNotNullParameter(contextWrf, "contextRef");
                Intrinsics.checkNotNullParameter(iesJsBridge, "bridge");
                this.a = contextWrf;
            }

            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) throws Throwable {
                String string;
                JSONObject jSONObject2;
                if (jsMsg != null && (jSONObject2 = jsMsg.params) != null) {
                    string = JSONObjectProtectorUtils.getString(jSONObject2, "verify_ticket");
                } else {
                    string = null;
                }
                Keva.getRepo("auth_third_app_info").storeString("login_ticket", string);
                Context context = this.a.get();
                if (context != null && (context instanceof Activity)) {
                    ActivityCompat.finishAffinity((Activity) context);
                    LogoutManager.inst().logout("auth_bind_conflict_logout", "auth_bind_conflict_logout");
                }
            }
        }), new Pair("rebindMobile", new C806020Vcr(contextWrf, iesJsBridge)), new Pair("setPassword", new C805980Vcn(contextWrf, iesJsBridge)), new Pair("bindMobile", new C806030Vcs(contextWrf, iesJsBridge)), TuplesKt.to("reusedMobileLogin", new BaseCommonJavaMethod(contextWrf, iesJsBridge) { // from class: X.0Vcu
            public final WeakReference<Context> a;

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(iesJsBridge);
                Intrinsics.checkNotNullParameter(contextWrf, "context");
                Intrinsics.checkNotNullParameter(iesJsBridge, "jsBridge");
                this.a = contextWrf;
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                String strOptString;
                boolean zOptBoolean;
                Context context;
                if (jSONObject == null || (strOptString = jSONObject.optString("verify_ticket")) == null) {
                    strOptString = "";
                }
                if (jSONObject != null) {
                    zOptBoolean = jSONObject.optBoolean("verify_result");
                } else {
                    zOptBoolean = false;
                }
                Bundle bundle = new Bundle();
                bundle.putString("verify_ticket", strOptString);
                bundle.putBoolean("verify_result", zOptBoolean);
                Intent intent = new Intent("aweme.account.broadcast.REUSED_MOBILE_LOGIN");
                intent.putExtras(bundle);
                WeakReference<Context> weakReference = this.a;
                if (weakReference != null && (context = weakReference.get()) != null) {
                    LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
                }
                if (iReturn != null) {
                    iReturn.onSuccess(null);
                }
            }
        }), TuplesKt.to("loginSuccessCallback", new BaseCommonJavaMethod(contextWrf, iesJsBridge) { // from class: X.0Vcx
            public final LoginSuccessJsHelper a;

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
                this.a.LIZIZ(jSONObject, new InterfaceC537170KvI() { // from class: X.0Vd0
                    @Override // X.InterfaceC537170KvI
                    public final void onFailed(int i, String str, Object obj) {
                    }

                    @Override // X.InterfaceC537170KvI
                    public final void onRawSuccess(JSONObject jSONObject2) {
                        BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                        if (iReturn2 != null) {
                            iReturn2.onRawSuccess(jSONObject2);
                        }
                    }

                    @Override // X.InterfaceC537170KvI
                    public final void onSuccess(Object obj) {
                        BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                        if (iReturn2 != null) {
                            iReturn2.onSuccess(obj);
                        }
                    }

                    @Override // X.InterfaceC537170KvI
                    public final void onFailed(int i, String str) {
                        BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                        if (iReturn2 != null) {
                            iReturn2.onFailed(i, str);
                        }
                    }

                    @Override // X.InterfaceC537170KvI
                    public final void onSuccess(Object obj, int i, String str) {
                        BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                        if (iReturn2 != null) {
                            iReturn2.onSuccess(obj, i, str);
                        }
                    }
                });
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(iesJsBridge);
                Intrinsics.checkNotNullParameter(contextWrf, "context");
                Intrinsics.checkNotNullParameter(iesJsBridge, "jsBridge");
                this.a = new LoginSuccessJsHelper();
            }
        }), TuplesKt.to("getCarrierType", new CarrierTypeMethod(contextWrf, iesJsBridge)), TuplesKt.to("openMultiAccountPage", new BaseCommonJavaMethod(contextWrf, iesJsBridge) { // from class: X.0Vcw
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(iesJsBridge);
                Intrinsics.checkNotNullParameter(contextWrf, "context");
                Intrinsics.checkNotNullParameter(iesJsBridge, "jsBridge");
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                String strOptString;
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    ILoginService iLoginServiceLJ = C800460VLl.LJ();
                    String strOptString2 = null;
                    if (jSONObject != null) {
                        strOptString = jSONObject.optString("enter_from", "OpenMultiAccountPageMethod");
                        strOptString2 = jSONObject.optString("enter_method", "OpenMultiAccountPageMethod");
                    } else {
                        strOptString = null;
                    }
                    iLoginServiceLJ.LJJIFFI(currentActivity, strOptString, strOptString2);
                    if (iReturn != null) {
                        iReturn.onSuccess(0);
                    }
                }
            }
        }), TuplesKt.to("popCaptcha", new BaseCommonJavaMethod(contextWrf, iesJsBridge) { // from class: X.0Vcv
            public static final Set<Integer> a = SetsKt__SetsKt.setOf((Object[]) new Integer[]{1104, 1105});

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(iesJsBridge);
                Intrinsics.checkNotNullParameter(contextWrf, "context");
                Intrinsics.checkNotNullParameter(iesJsBridge, "jsBridge");
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
                Integer numValueOf = null;
                if (jSONObject != null) {
                    numValueOf = Integer.valueOf(jSONObject.optInt("type"));
                }
                if (CollectionsKt___CollectionsKt.contains(a, numValueOf) && numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity == null) {
                        return;
                    }
                    SecApiImpl.LIZ().popCaptcha(currentActivity, iIntValue, new C825810WKy() { // from class: X.0Vcz
                        @Override // X.C825810WKy
                        public final void onResult(boolean z, int i) {
                            if (z) {
                                BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                                if (iReturn2 != null) {
                                    iReturn2.onSuccess(0);
                                    return;
                                }
                                return;
                            }
                            BaseCommonJavaMethod.IReturn iReturn3 = iReturn;
                            if (iReturn3 == null) {
                                return;
                            }
                            iReturn3.onFailed(i, "failed");
                        }
                    });
                    return;
                }
                if (iReturn != null) {
                    iReturn.onFailed(1, "Invalid error code");
                }
            }
        }), TuplesKt.to("getCarrierAuthToken", new CarrierAuthTokenMethod(contextWrf, iesJsBridge)), TuplesKt.to("getCarrierMaskPhone", new CarrierMaskPhoneMethod(contextWrf, iesJsBridge)), TuplesKt.to("showVcdAuthAccountPopup", new ShowVcdAccountDialogMethod(contextWrf, iesJsBridge)), TuplesKt.to("bindThirdPart", new BaseCommonJavaMethod(contextWrf, iesJsBridge) { // from class: X.0VdE
            public final WeakReference<Context> a;

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            {
                super(iesJsBridge);
                this.a = contextWrf;
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
                String strOptString;
                boolean z;
                Context context = null;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("platform", "");
                } else {
                    strOptString = null;
                }
                if (strOptString != null && strOptString.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    if (iReturn != null) {
                        iReturn.onFailed(1, "Invalid params, there is no platform");
                    }
                    AccountLog.LIZJ("bindThirdPart", "Invalid params, there is no platform");
                    return;
                }
                WeakReference<Context> weakReference = this.a;
                if (weakReference != null) {
                    context = weakReference.get();
                }
                if (context instanceof IActivityResult) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("set activity result with platform");
                    sb.append(strOptString);
                    sb.append("  context is ");
                    sb.append(Reflection.getOrCreateKotlinClass(context.getClass()).getQualifiedName());
                    AccountLog.LIZJ("bindThirdPart", StringBuilderCache.release(sb));
                    ((IActivityResult) context).setActivityResultListener(new ActivityResultListener() { // from class: X.0VdG
                        @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
                        public final boolean onActivityResult(int i, int i2, Intent intent) throws JSONException {
                            BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                            if (iReturn2 != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                if (i2 == -1) {
                                    jSONObject2.put("err_code", 0);
                                } else if (intent != null && intent.hasExtra("error_code")) {
                                    jSONObject2.put("err_code", intent.getIntExtra("error_code", 3));
                                } else {
                                    jSONObject2.put("err_code", 3);
                                }
                                if (intent != null && intent.hasExtra("show_tip")) {
                                    jSONObject2.put("err_msg", intent.getStringExtra("show_tip"));
                                }
                                iReturn2.onSuccess(jSONObject2, 1, "JSB_SUCCESS");
                            }
                            return true;
                        }
                    });
                    if (context instanceof Activity) {
                        Intent intentLJI = ((C0VMG) AccountProxyService.bindService()).LJI(context);
                        intentLJI.putExtra("platform", strOptString);
                        intentLJI.putExtra("is_login", false);
                        intentLJI.putExtra("is_only_fetch_token", false);
                        intentLJI.putExtra("show_toast_or_dialog", false);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("start activity with platform");
                        sb2.append(strOptString);
                        AccountLog.LIZJ("bindThirdPart", StringBuilderCache.release(sb2));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) context, intentLJI, 10000);
                        return;
                    }
                    AccountLog.LIZJ("bindThirdPart", "start activity failed with not activity");
                    return;
                }
                if (context != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("JSB_FAIL with platform:");
                    sb3.append(strOptString);
                    sb3.append(" context is ");
                    sb3.append(Reflection.getOrCreateKotlinClass(context.getClass()).getQualifiedName());
                    AccountLog.LIZJ("bindThirdPart", StringBuilderCache.release(sb3));
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("JSB_FAIL with platform:");
                    sb4.append(strOptString);
                    sb4.append(" context is null");
                    AccountLog.LIZJ("bindThirdPart", StringBuilderCache.release(sb4));
                }
                if (iReturn != null) {
                    iReturn.onFailed(0, "JSB_FAIL");
                }
            }
        }), TuplesKt.to("popTuringVerifyView", new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0VdK
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject params, final BaseCommonJavaMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                JSONObject jSONObjectOptJSONObject = params.optJSONObject("decision");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = null;
                }
                if (jSONObjectOptJSONObject == null) {
                    if (iReturn != null) {
                        iReturn.onFailed(-1, "decision is empty");
                        return;
                    }
                    return;
                }
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == null) {
                    if (iReturn != null) {
                        iReturn.onFailed(-1, "no host activity");
                    }
                } else {
                    ISecApi iSecApiLIZ = SecApiImpl.LIZ();
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    iSecApiLIZ.popCaptchaV2(currentActivity, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, new C825810WKy() { // from class: X.0VdL
                        @Override // X.C825810WKy
                        public final void onResult(boolean z, int i) throws JSONException {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", i);
                            jSONObject.put("success", z);
                            BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                            if (iReturn2 != null) {
                                iReturn2.onSuccess(jSONObject, 1, "success");
                            }
                        }
                    });
                }
            }
        }), TuplesKt.to("qa_verify_success", new BaseCommonJavaMethod(contextWrf, iesJsBridge) { // from class: X.0Vct
            public final WeakReference<Context> a;

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(iesJsBridge);
                Intrinsics.checkNotNullParameter(contextWrf, "context");
                this.a = contextWrf;
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                int iHashCode;
                WebView webView;
                if (jSONObject != null) {
                    C800130VKe.LIZ(new C800980VNl(AccountEventCode.GENERAL_NOTIFY_FINISH_QA_VERIFY, jSONObject.optString("verify_ticket")));
                }
                Context context = this.a.get();
                if (context != null && (context instanceof Activity)) {
                    Activity activity = (Activity) context;
                    if (!activity.isFinishing()) {
                        if (context instanceof AppMonitor.IHomeActivity) {
                            IESJsBridge iESJsBridge = this.mJsBridge;
                            if (iESJsBridge != null && (webView = iESJsBridge.getWebView()) != null) {
                                iHashCode = webView.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            EventBusWrapper.post(new C0US5(iHashCode));
                            return;
                        }
                        activity.finish();
                    }
                }
            }
        }));
    }
}
