package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.deeplink.annotations.Owner;
import com.ss.android.ugc.aweme.deeplink.annotations.TestUrl;
import com.ss.android.ugc.aweme.deeplink.annotations.Title;
import com.ss.android.ugc.aweme.im.ImOuterPush;
import com.ss.android.ugc.aweme.im.NotificationOuterPush;
import com.ss.android.ugc.aweme.im.OuterPush;
import com.ss.android.ugc.aweme.im.PushType;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

@Owner("xingjiaming")
@TestUrl("snssdk1128://notification")
@Title("feed页消息tab")
/* renamed from: X.0Vi8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809290Vi8 extends AbstractC1270940j4L {
    public boolean LIZ;

    @Override // X.AbstractC1270940j4L
    public final String name() {
        return "HandleUrlCommand";
    }

    public static boolean LIZ(Uri uri) {
        String curSecUserId;
        if (!C809300Vi9.LIZ(uri) || !TextUtils.equals(ProfileManager.VERSION, uri.getQueryParameter("need_filter_uid"))) {
            return false;
        }
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            curSecUserId = iAccountUserServiceUserService.getCurSecUserId();
        } else {
            curSecUserId = null;
        }
        String queryParameter = uri.getQueryParameter("sec_target_uid");
        if (curSecUserId == null || curSecUserId.length() == 0 || queryParameter == null || queryParameter.length() == 0 || TextUtils.equals(curSecUserId, queryParameter)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1270940j4L
    public final boolean match(String host, String path) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        if (!Intrinsics.areEqual("notification", host) && !Intrinsics.areEqual("chat", host)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1270940j4L
    public final void handleUri(final Activity activity, final Uri uri, final boolean z) {
        final OuterPush outerPush;
        DeepLinkHandlerActivity deepLinkHandlerActivity;
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (LIZ(uri)) {
            if (!AppMonitor.INSTANCE.isAppHot()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(activity));
            }
            AccountProxyService.loginService().LJJI("shouldFilterUid true: 无法切换账号");
            return;
        }
        if (!this.LIZ) {
            if (AccountProxyService.loginService().LJJJIL(uri)) {
                if (!AppMonitor.INSTANCE.isAppHot()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(activity));
                }
                AccountProxyService.loginService().LJJI("小号 push,但是不需要切换账号,不做跳转.防止端上和服务端的实验读取不一致");
                return;
            }
            return;
        }
        this.LIZ = false;
        String queryParameter = uri.getQueryParameter("sec_target_uid");
        if (C809300Vi9.LIZ(uri)) {
            outerPush = ImOuterPush.INSTANCE;
        } else {
            outerPush = NotificationOuterPush.INSTANCE;
        }
        String curUserId = null;
        if (!AccountProxyService.loginService().LJIIZILJ(uri, outerPush)) {
            Toast toastMakeText = Toast.makeText(activity, "暂时无法切换账号", 0);
            toastMakeText.setGravity(17, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null) {
                curUserId = iAccountUserServiceUserService.getCurUserId();
            }
            eventMapBuilder.appendParam("from_account", curUserId);
            eventMapBuilder.appendParam("to_account", queryParameter);
            if (Intrinsics.areEqual(outerPush, ImOuterPush.INSTANCE)) {
                str = "message";
            } else {
                str = "interaction";
            }
            eventMapBuilder.appendParam("notice_type", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_multi_account_push", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.app.deprecated.DouyinAdsCommands", "com.ss.android.ugc.aweme.app.deprecated.DouyinAdsCommands$HandleUrlCommand", "mobClickMultiAccountPush", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/im/PushType;)V", "0");
            AccountProxyService.loginService().LJIIL(outerPush);
            return;
        }
        if ((activity instanceof DeepLinkHandlerActivity) && (deepLinkHandlerActivity = (DeepLinkHandlerActivity) activity) != null) {
            deepLinkHandlerActivity.e = true;
        }
        C0VQK c0vqk = new C0VQK() { // from class: X.0Vi7
            @Override // X.C0VQK
            public final void onSuccess() {
                if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                    AccountProxyService.loginService().LJJI("当前处于未成年人模式,停止跳转会话页");
                } else {
                    Intent intentUrlHandleManager_handleUrl = MainServiceImpl.createIMainServicebyMonsterPlugin(false).UrlHandleManager_handleUrl(activity, uri, z, true, (PushType) outerPush);
                    ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("站外 push startActivity, intent: ");
                    sb.append(intentUrlHandleManager_handleUrl);
                    iLoginServiceLoginService.LJJI(StringBuilderCache.release(sb));
                    if (intentUrlHandleManager_handleUrl != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intentUrlHandleManager_handleUrl);
                    }
                    if (Intrinsics.areEqual(outerPush, NotificationOuterPush.INSTANCE)) {
                        this.getClass();
                        HashMap map = new HashMap();
                        map.put("account_type", "interaction");
                        map.put("action_type", "click_multi_account_push");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_notice", map, "com.ss.android.ugc.aweme.app.deprecated.DouyinAdsCommands", "com.ss.android.ugc.aweme.app.deprecated.DouyinAdsCommands$HandleUrlCommand", "logInnerPushClickEvent", "()V", "0");
                    }
                }
                C809290Vi8 c809290Vi8 = this;
                Activity activity2 = activity;
                c809290Vi8.getClass();
                if (!activity2.isFinishing()) {
                    activity2.finish();
                }
                AccountProxyService.loginService().LJIIL(outerPush);
            }

            @Override // X.C0VQK
            public final void onError(Integer num, String str2) {
                if (!AppMonitor.INSTANCE.isAppHot()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(activity));
                    ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ISwitchCallback error: 冷启.errorCode:");
                    sb.append(num);
                    sb.append(".errorMsg:");
                    sb.append(str2);
                    iLoginServiceLoginService.LJJI(StringBuilderCache.release(sb));
                } else {
                    ILoginService iLoginServiceLoginService2 = AccountProxyService.loginService();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ISwitchCallback error: 热启.errorCode:");
                    sb2.append(num);
                    sb2.append(".errorMsg:");
                    sb2.append(str2);
                    iLoginServiceLoginService2.LJJI(StringBuilderCache.release(sb2));
                }
                C809290Vi8 c809290Vi8 = this;
                Activity activity2 = activity;
                c809290Vi8.getClass();
                Toast toastMakeText2 = Toast.makeText(activity2, "暂时无法切换账号", 0);
                toastMakeText2.setGravity(17, 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText2);
                C809290Vi8 c809290Vi82 = this;
                Activity activity3 = activity;
                c809290Vi82.getClass();
                if (!activity3.isFinishing()) {
                    activity3.finish();
                }
                AccountProxyService.loginService().LJIIL(outerPush);
            }
        };
        C809340ViD c809340ViD = new C809340ViD();
        c809340ViD.LIZ = queryParameter;
        Intrinsics.checkNotNullParameter(outerPush, "<set-?>");
        c809340ViD.LIZIZ = outerPush;
        c809340ViD.LIZJ = false;
        AccountProxyService.loginService().LJIIIZ(activity, new C809310ViA(c809340ViD), c0vqk);
    }

    @Override // X.AbstractC1270940j4L
    public final Intent buildIntent(Activity activity, Uri uri, String host, String path, String fromTokenType, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent((AbstractC1270940j4L) this, (Context) activity, uri, host, path, fromTokenType, z);
    }

    @Override // X.AbstractC1270940j4L
    public final Intent buildIntent(Context context, Uri uri, String host, String path, String fromTokenType, boolean z) {
        boolean zLJJJIL;
        PushType pushType;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
        if (LIZ(uri)) {
            return null;
        }
        ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开始账号切换检测,openurl = ");
        sb.append(uri);
        iLoginServiceLoginService.LJJI(StringBuilderCache.release(sb));
        if ((!C809300Vi9.LIZ(uri) || !C01AS.LIZ) && !C012U.LIZ) {
            AccountProxyService.loginService().LJJI("openurl 不匹配 或未命中实验");
            zLJJJIL = false;
        } else {
            zLJJJIL = AccountProxyService.loginService().LJJJIL(uri);
        }
        this.LIZ = zLJJJIL;
        if (C809300Vi9.LIZ(uri)) {
            pushType = ImOuterPush.INSTANCE;
        } else {
            pushType = NotificationOuterPush.INSTANCE;
        }
        if (this.LIZ || AccountProxyService.loginService().LJJJIL(uri)) {
            return null;
        }
        return MainServiceImpl.createIMainServicebyMonsterPlugin(false).UrlHandleManager_handleUrl(context, uri, z, false, pushType);
    }
}
