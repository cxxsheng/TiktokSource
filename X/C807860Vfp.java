package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizlogic.login.feedbutton.BottomLoginGuideActionSettings;
import com.ss.android.ugc.aweme.bizlogic.login.feedbutton.LoginGuideButtonKeva;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.DateUtils;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vfp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807860Vfp {
    public static final Set<String> LIZ;
    public static final Set<String> LIZIZ;
    public static boolean LIZJ;

    static {
        Lazy lazy = LoginGuideButtonKeva.LIZ;
        Set<String> setLIZJ = AnonymousClass1851.LIZJ();
        Intrinsics.checkNotNullExpressionValue(setLIZJ, "newConcurrentHashSet(...)");
        LIZ = setLIZJ;
        Set<String> setLIZJ2 = AnonymousClass1851.LIZJ();
        Intrinsics.checkNotNullExpressionValue(setLIZJ2, "newConcurrentHashSet(...)");
        LIZIZ = setLIZJ2;
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0Vfq
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "LoginGuideButtonManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i == 3) {
                    Set<String> set = C807860Vfp.LIZ;
                    C807860Vfp.LIZ("退出登录,markLogout");
                    LoginGuideButtonKeva.LIZ().storeInt("key_last_logout_day", DateUtils.LIZIZ(System.currentTimeMillis()));
                    C807860Vfp.LIZJ = false;
                }
            }
        });
    }

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        CrashlyticsWrapper.log(4, "LoginGuideButton", msg);
    }

    public static void LIZIZ(String str, boolean z) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        if (z) {
            str2 = "homepage_hot_item_finish";
        } else {
            str2 = "homepage_hot_item";
        }
        eventMapBuilderNewBuilder.appendParam("trigger_scene", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bizlogic.login.feedbutton.LoginGuideButtonManager", "com.ss.android.ugc.aweme.bizlogic.login.feedbutton.LoginGuideButtonManager", "mobButtonEvent", "(Ljava/lang/String;Z)V", "0");
    }

    public static boolean LIZJ(Aweme aweme, String str, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        if (SettingsManager.getInstance().getBooleanValue("feed_login_btn_for_test", false)) {
            return true;
        }
        C784110Uic c784110Uic = BottomActionReverseConfig.LIZ;
        if (BottomActionReverseConfig.LIZIZ(aweme, 14, str, "log_in_guidance")) {
            LIZ("LoginGuideButtonManager.shouldShowButton: 命中主框架反转实验");
            return false;
        }
        if (AccountProxyService.loginService().LJJIJ()) {
            LIZ("命中强制引导规避策略");
            return false;
        }
        if (!C1381380lwT.LIZ()) {
            LIZ("LoginGuideButtonManager.shouldShowButton: isPrivacyCheckPassed");
            return false;
        }
        if (aweme != null && !aweme.isAd() && !aweme.isLive()) {
            String aid = aweme.getAid();
            if (aid != null && aid.length() != 0) {
                Intrinsics.checkNotNullParameter(aid, "aid");
                if (LIZ.contains(aid)) {
                    LIZ("LoginGuideButtonManager.shouldShowButton: 属于已消费视频");
                    return false;
                }
                if (AccountProxyService.userService().isLogin()) {
                    LIZ("LoginGuideButtonManager.shouldShowButton: 已登录");
                    return false;
                }
                if (!LIZJ) {
                    LIZ("LoginGuideButtonManager.shouldShowButton: 登录弹窗任务执行中");
                    return false;
                }
                int iLIZIZ = DateUtils.LIZIZ(System.currentTimeMillis());
                if (iLIZIZ - LoginGuideButtonKeva.LIZ().getInt("key_last_logout_day", 0) < 1) {
                    LIZ("LoginGuideButtonManager.shouldShowButton: 当日登出");
                    return false;
                }
                if (LIZIZ.contains(aid)) {
                    LIZ("LoginGuideButtonManager.shouldShowButton: 该视频已判断过展示 button,直接展示");
                    return true;
                }
                Keva kevaLIZ = LoginGuideButtonKeva.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LoginGuideButtonKeva.LIZIZ());
                sb.append("_vv");
                if (kevaLIZ.getInt(StringBuilderCache.release(sb), 0) < 0) {
                    LIZ("LoginGuideButtonManager.shouldShowButton: vv 条件不符");
                    return false;
                }
                Keva kevaLIZ2 = LoginGuideButtonKeva.LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(LoginGuideButtonKeva.LIZIZ());
                sb2.append("_show_times");
                int i = kevaLIZ2.getInt(StringBuilderCache.release(sb2), 0);
                Lazy lazy = BottomLoginGuideActionSettings.LIZIZ;
                if (i >= ((C807880Vfr) lazy.getValue()).LIZJ()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                Keva kevaLIZ3 = LoginGuideButtonKeva.LIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(LoginGuideButtonKeva.LIZIZ());
                sb3.append("_play_complete_show_times");
                if (kevaLIZ3.getInt(StringBuilderCache.release(sb3), 0) >= ((C807880Vfr) lazy.getValue()).LIZ()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z2) {
                    if (z3 && z4) {
                        LIZ("LoginGuideButtonManager.shouldShowButton: 当日开播和完播展示次数均已达最大值");
                        return false;
                    }
                } else {
                    if (z3 && !z) {
                        LIZ("LoginGuideButtonManager.shouldShowButton: 当日开播展示次数已达最大值");
                        return false;
                    }
                    if (z4 && z) {
                        LIZ("LoginGuideButtonManager.shouldShowButton: 当日完播展示次数已达最大值");
                        return false;
                    }
                }
                if (LoginGuideButtonKeva.LIZ().getInt("show_times", 0) >= ((C807880Vfr) lazy.getValue()).LIZIZ()) {
                    if (iLIZIZ - LoginGuideButtonKeva.LIZ().getInt("key_last_show_day", 0) < ((C807880Vfr) lazy.getValue()).LIZLLL()) {
                        LIZ("LoginGuideButtonManager.shouldShowButton: 连续 m 次曝光不点击，n 天内不再出");
                        return false;
                    }
                    LoginGuideButtonKeva.LIZ().erase("show_times");
                }
                return true;
            }
            LIZ("LoginGuideButtonManager.shouldShowButton: aid.isNullOrEmpty");
            return false;
        }
        LIZ("LoginGuideButtonManager.shouldShowButton: ad or live");
        return false;
    }
}
