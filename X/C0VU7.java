package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.login.DYLoginActivity;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountPrivacyDialog;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.login.PushLoginActivity;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0VU7, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VU7 implements IInterceptor, InterfaceC1271760j5f {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "LoginRouterInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // X.InterfaceC1271760j5f
    public final boolean open(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        LIZ(null, null, url);
        return true;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        Uri uri;
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        return Intrinsics.areEqual("login", host);
    }

    @Override // X.InterfaceC1271760j5f
    public final boolean LIZIZ(Activity activity, String str) {
        LIZ(activity, null, str);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [X.0VU8] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        String queryParameter;
        String url;
        Uri uri;
        final Context applicationContext = context;
        String url2 = null;
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            queryParameter = uri.getQueryParameter("login_method");
        } else {
            queryParameter = null;
        }
        if (queryParameter != null && queryParameter.hashCode() == 768468843 && queryParameter.equals("pad_cast")) {
            Uri uri2 = routeIntent.getUri();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LoginRouterInterceptor startCastLogin uri=");
            sb.append(uri2);
            ToolsLogUtil.LIZ(StringBuilderCache.release(sb));
            if (uri2 != null) {
                if (applicationContext == null) {
                    applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                }
                String queryParameter2 = uri2.getQueryParameter("token");
                final String queryParameter3 = uri2.getQueryParameter("enter_from");
                final String str = "";
                if (queryParameter3 == null) {
                    queryParameter3 = "";
                }
                final String queryParameter4 = uri2.getQueryParameter("login_panel_type");
                if (queryParameter4 == null) {
                    queryParameter4 = "";
                }
                final String queryParameter5 = uri2.getQueryParameter("cast_from_device_type");
                if (queryParameter5 == null) {
                    queryParameter5 = "";
                }
                String queryParameter6 = uri2.getQueryParameter("cast_from_version");
                if (queryParameter6 != null) {
                    str = queryParameter6;
                }
                ToolsLogUtil.LIZ("LoginRouterInterceptor startTokenAuth");
                AccountProxyService.loginService().LJIILLIIL(queryParameter2, AccountProxyService.loginService().LJIJJ(true), new C0VID<User>() { // from class: X.0VU8
                    @Override // X.C0VID
                    public final void onResponse(User user) {
                        Intrinsics.checkNotNullParameter(user, "user");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("LoginRouterInterceptor tokenAuth onResponse user=");
                        sb2.append(user);
                        ToolsLogUtil.LIZ(StringBuilderCache.release(sb2));
                        Pair[] pairArr = new Pair[7];
                        pairArr[0] = TuplesKt.to("enter_from", queryParameter3);
                        pairArr[1] = TuplesKt.to("login_method", "pad_cast");
                        pairArr[2] = TuplesKt.to("login_panel_type", queryParameter4);
                        pairArr[3] = TuplesKt.to("cast_from_device_type", queryParameter5);
                        pairArr[4] = TuplesKt.to("cast_from_version", str);
                        pairArr[5] = TuplesKt.to("params_for_special", "uc_login");
                        String subChannel = AppContextManager.INSTANCE.getSubChannel();
                        if (subChannel == null) {
                            subChannel = "";
                        }
                        pairArr[6] = TuplesKt.to("sub_channel", subChannel);
                        C0V2E.LIZ("login_success", pairArr);
                        DmtToast.makeNeutralToast(applicationContext, "已成功在平板登录").show();
                        ServiceManager serviceManager = ServiceManager.get();
                        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                        ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class));
                        if (iLiveService != null) {
                            iLiveService.sentLoginSuccessEvent();
                        }
                    }

                    @Override // X.C0VID
                    public final void onError(int i, String str2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("LoginRouterInterceptor tokenAuth onError erorCode=");
                        sb2.append(i);
                        sb2.append(",errorMsg=");
                        sb2.append(str2);
                        ToolsLogUtil.LIZ(StringBuilderCache.release(sb2));
                        Pair[] pairArr = new Pair[8];
                        pairArr[0] = TuplesKt.to("enter_from", queryParameter3);
                        pairArr[1] = TuplesKt.to("login_method", "pad_cast");
                        pairArr[2] = TuplesKt.to("login_panel_type", queryParameter4);
                        pairArr[3] = TuplesKt.to("cast_from_device_type", queryParameter5);
                        pairArr[4] = TuplesKt.to("cast_from_version", str);
                        pairArr[5] = TuplesKt.to("error_code", Integer.valueOf(i));
                        if (str2 == null) {
                            str2 = "";
                        }
                        pairArr[6] = TuplesKt.to("fail_info", str2);
                        pairArr[7] = TuplesKt.to("params_for_special", "uc_login");
                        C0V2E.LIZ("login_failure", pairArr);
                        DmtToast.makeNeutralToast(applicationContext, "本次登录失败，请稍后重试").show();
                    }
                });
            }
            return true;
        }
        if (applicationContext instanceof Activity) {
            Activity activity = (Activity) applicationContext;
            if (routeIntent != null) {
                url2 = routeIntent.getUrl();
            }
            LIZIZ(activity, url2);
            return true;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            if (routeIntent != null) {
                url2 = routeIntent.getUrl();
            }
            LIZIZ(currentActivity, url2);
            return true;
        }
        if (routeIntent != null) {
            url = routeIntent.getUrl();
        } else {
            url = null;
        }
        LIZIZ(null, url);
        return true;
    }

    @Override // X.InterfaceC1271760j5f
    public final boolean LIZ(Activity activity, View view, String str) {
        HashMap map;
        boolean z;
        Object next;
        final Activity currentActivity = activity;
        final String queryParameter = Uri.parse(str).getQueryParameter("enter_from");
        if (Intrinsics.areEqual("push", queryParameter)) {
            Intent mainActivityIntent = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(currentActivity);
            Intent intent = new Intent(currentActivity, (Class<?>) PushLoginActivity.class);
            if (currentActivity != null && !AccountProxyService.userService().isLogin()) {
                if (AppMonitor.INSTANCE.isAppHot()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
                    return true;
                }
                currentActivity.startActivities(new Intent[]{mainActivityIntent, intent});
                return true;
            }
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            mainActivityIntent.setFlags(268435456);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(applicationContext, mainActivityIntent);
            return true;
        }
        final Bundle bundle = new Bundle();
        if (str != null && str.length() != 0) {
            Uri uri = Uri.parse(str);
            map = new HashMap();
            for (String str2 : uri.getQueryParameterNames()) {
                String queryParameter2 = uri.getQueryParameter(str2);
                if (queryParameter2 != null && queryParameter2.length() != 0) {
                    map.put(str2, queryParameter2);
                }
            }
        } else {
            map = new HashMap();
        }
        for (Map.Entry entry : map.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        String string = bundle.getString("platform");
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            List<C801390VPa> listLJFF = AccountProxyService.loginService().LJFF();
            Intrinsics.checkNotNullExpressionValue(listLJFF, "getAllSupportedLoginPlatform(...)");
            Iterator<T> it = listLJFF.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(string, ((C801390VPa) next).LIZIZ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            final C801390VPa c801390VPa = (C801390VPa) next;
            if (currentActivity != null && c801390VPa != null) {
                final String string2 = bundle.getString("enter_method", "");
                HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", bundle.getString("login_suggest_method", "")), TuplesKt.to("enter_from", queryParameter), TuplesKt.to("enter_method", string2));
                C806930VeK c806930VeK = new C806930VeK(null);
                c806930VeK.LIZ = C817760Vvn.LJFF(R.string.__res_0x7f1108be);
                c806930VeK.LIZIZ = AccountSpannableFactory.LJIIIZ(currentActivity, false, false, 30);
                C806930VeK.LIZ(c806930VeK, "", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.router.LoginRouterInterceptor$open$config$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        bundle.putString("setting_page", "feedback_faq_list_page");
                        bundle.putString("FORCE_LOGIN_METHOD", "THIRD_PARTY_LOGIN");
                        bundle.putBoolean("login_activity_without_anim", true);
                        ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                        IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
                        loginParamBuilder.setActivity(currentActivity);
                        loginParamBuilder.setEnterFrom(queryParameter);
                        loginParamBuilder.setEnterMethod(string2);
                        final Bundle bundle2 = bundle;
                        loginParamBuilder.LIZLLL = bundle2;
                        final Activity activity2 = currentActivity;
                        loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.0VET
                            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                            public final void onResult(int i, int i2, Object obj) {
                                BaseBundle baseBundle;
                                Activity activity3;
                                FragmentActivity fragmentActivity;
                                String string3;
                                if (Boolean.parseBoolean(bundle2.getString("back_to_feed_after_login"))) {
                                    Activity[] activityStack = ActivityStack.getActivityStack();
                                    Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
                                    int length = activityStack.length;
                                    int i3 = 0;
                                    while (true) {
                                        baseBundle = null;
                                        if (i3 < length) {
                                            activity3 = activityStack[i3];
                                            if (activity3 instanceof DYLoginActivity) {
                                                break;
                                            } else {
                                                i3++;
                                            }
                                        } else {
                                            activity3 = null;
                                            break;
                                        }
                                    }
                                    if (activity3 instanceof FragmentActivity) {
                                        fragmentActivity = (FragmentActivity) activity3;
                                    } else {
                                        fragmentActivity = null;
                                    }
                                    MediatorLiveData mediatorLiveDataLIZIZ = C0V6W.LIZIZ(fragmentActivity);
                                    if ((mediatorLiveDataLIZIZ == null || !Intrinsics.areEqual(mediatorLiveDataLIZIZ.getValue(), Boolean.TRUE)) && i == 1 && i2 == 1) {
                                        if (obj instanceof Bundle) {
                                            baseBundle = (BaseBundle) obj;
                                        }
                                        String str3 = "";
                                        if (baseBundle != null && (string3 = baseBundle.getString("mobile_phone_for_qq_login", "")) != null) {
                                            str3 = string3;
                                        }
                                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity2, "//main");
                                        smartRouteBuildRoute.withParam("mobile_phone_for_qq_login", str3);
                                        smartRouteBuildRoute.addFlags(268468224);
                                        smartRouteBuildRoute.open();
                                    }
                                }
                            }
                        });
                        iLoginServiceLoginService.LJJIJLIJ(loginParamBuilder.build(), c801390VPa);
                        return Unit.INSTANCE;
                    }
                });
                AccountPrivacyDialog accountPrivacyDialog = new AccountPrivacyDialog(currentActivity, AccountSpannableFactory.LJIIIZ(currentActivity, false, false, 30));
                accountPrivacyDialog.setCommonMocEventMap(mapHashMapOf);
                accountPrivacyDialog.positiveCallback(new ACListenerS16S0200000_2(c806930VeK, accountPrivacyDialog, 922));
                accountPrivacyDialog.negativeCallback(new ACListenerS40S0100000_2(accountPrivacyDialog, 3641));
                C0X1W.LIZJ(accountPrivacyDialog);
            }
            return true;
        }
        if (currentActivity == null) {
            currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        }
        AccountProxyService.showLogin(currentActivity, "h5", "", bundle);
        return true;
    }
}
