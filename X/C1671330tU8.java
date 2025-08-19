package X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.absettings.SearchLongPressPanelExp;
import com.ss.android.ugc.aweme.experiment.OfflineABConfig;
import com.ss.android.ugc.aweme.feed.long_press.ab.LongPressPanelLaunchOpt;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab.LongPressPlayControlModalExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelCleanModeExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.subscene.LongPressPanelSubSceneEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogAnchorConfig;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogMobBean;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.settings.SplashAdClickEventSettings;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tU8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671330tU8 {
    public static final C1671330tU8 LIZ = new C1671330tU8();

    public static void LIZ(C1671340tU9 launchParams) {
        FragmentActivity fragmentActivity;
        Fragment fragment;
        InterfaceC1671360tUB interfaceC1671360tUB;
        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
        Context context = launchParams.LIZ;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) topActivity;
            } else {
                fragmentActivity = null;
            }
        }
        if (fragmentActivity == null) {
            FeedCommonLogger.LIZ.e("FeedLongPressHelper", "onLongPressAweme but activity is null", null);
            return;
        }
        Aweme aweme = launchParams.LJIIIZ;
        if (aweme == null) {
            FeedCommonLogger.LIZ.e("FeedLongPressHelper", "shouldOpenLongPressPanel but aweme is null", null);
            return;
        }
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            FeedCommonLogger.LIZ.i("FeedLongPressHelper", "shouldOpenLongPressPanel but !isUserAgreePrivacyPolicy is null");
            return;
        }
        if (StringUtils.equal(launchParams.LIZLLL, "offline_mode") && OfflineABConfig.LIZ() != 1 && OfflineABConfig.LIZ() != 2) {
            FeedCommonLogger.LIZ.i("FeedLongPressHelper", "shouldOpenLongPressPanel but OfflineABConfig");
            return;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            ComplianceServiceProvider.businessService().showExitGuestModeDialog(fragmentActivity);
            FeedCommonLogger.LIZ.i("FeedLongPressHelper", "shouldOpenLongPressPanel but isGuestMode");
            return;
        }
        if (SplashAdClickEventSettings.LIZ()) {
            SplashAdServices.LIZ().LIZIZ();
        }
        if (aweme.isDisableLongPressDialog()) {
            FeedCommonLogger.LIZ.i("FeedLongPressHelper", "shouldOpenLongPressPanel but isDisableLongPressDialog");
            return;
        }
        if (aweme.getAwemeType() != 133 && aweme.getAwemeType() != 134) {
            if (C1ISK.LIZIZ.LJIILLIIL(aweme)) {
                MomentService.INSTANCE.LJJJI().LIZLLL();
            }
            Lazy lazy = LongPressPlayControlModalExp.LIZ;
            if (LongPressPlayControlModalExp.LIZ(launchParams.LIZLLL) && (fragment = launchParams.LIZJ) != null && (interfaceC1671360tUB = (InterfaceC1671360tUB) C1328480kZ9.LIZ(fragment).getAbility(InterfaceC1671360tUB.class)) != null && interfaceC1671360tUB.LLZZ(launchParams.LIZLLL, launchParams.LJI)) {
                FeedCommonLogger.LIZ.i("FeedLongPressHelper", "onLongPressAweme but enterPlayControlModal");
                return;
            } else {
                LIZIZ(fragmentActivity, launchParams);
                return;
            }
        }
        FeedCommonLogger.LIZ.i("FeedLongPressHelper", "shouldOpenLongPressPanel but VIDEO_COMMENT or IMAGE_COMMENT");
    }

    public static void LIZIZ(final FragmentActivity activity, C1671340tU9 launchParams) {
        String str;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String searchId;
        String fromGroupId;
        String searchKeyword;
        String searchResultId;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        String imChatType;
        String previousPage;
        String tabName;
        String previousPage2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
        Aweme aweme = launchParams.LJIIIZ;
        if (aweme == null) {
            return;
        }
        String str2 = launchParams.LJI;
        String str3 = launchParams.LIZLLL;
        LongPressDialogAnchorConfig longPressDialogAnchorConfigLIZ = C1669770tRc.LIZ(true);
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openLongPressPanel ");
        sb.append(aweme.getAid());
        sb.append(" by ");
        sb.append(str2);
        sb.append(" in ");
        sb.append(str3);
        feedCommonLogger.i("FeedLongPressHelper", StringBuilderCache.release(sb));
        C1351460lAD c1351460lAD = new C1351460lAD(launchParams.LJIIIIZZ, launchParams.LJIIJJI, activity.hashCode(), launchParams.LJIIL, 0, true);
        c1351460lAD.LJIIJ = "long_press";
        if (((Number) LongPressPanelCleanModeExp.LIZ.getValue()).intValue() != 0) {
            c1351460lAD.LJII = true;
            launchParams.LJIIJ = true;
        }
        c1351460lAD.LJIIJJI = aweme;
        c1351460lAD.LJIIIIZZ = System.currentTimeMillis();
        c1351460lAD.LJIIL = longPressDialogAnchorConfigLIZ;
        c1351460lAD.LJIILIIL = str2;
        if (((Boolean) LongPressPanelLaunchOpt.LIZ.getValue()).booleanValue()) {
            c1351460lAD.LJIILJJIL = false;
            String str4 = "";
            if (activity instanceof IMainActivity) {
                final boolean z = launchParams.LJIIJ;
                DialogInterface.OnDismissListener onDismissListener = new DialogInterface.OnDismissListener() { // from class: X.0tUA
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        FeedCommonLogger.LIZ.i("FeedLongPressHelper", "openLongPressPanelInMainActivity onDismiss");
                        C1351460lAD c1351460lAD2 = new C1351460lAD(false, 1, activity.hashCode());
                        c1351460lAD2.LJII = z;
                        EventBusWrapper.post(c1351460lAD2);
                    }
                };
                LongPressPanelParams longPressPanelParams = new LongPressPanelParams();
                longPressPanelParams.setAweme(launchParams.LJIIIZ);
                longPressPanelParams.setEnterFrom(launchParams.LIZLLL);
                FeedParam feedParam = launchParams.LJ;
                if (feedParam != null && (previousPage2 = feedParam.getPreviousPage()) != null) {
                    str4 = previousPage2;
                }
                longPressPanelParams.d = str4;
                longPressPanelParams.T = C1669770tRc.LIZ(true);
                longPressPanelParams.f9890O = System.currentTimeMillis();
                longPressPanelParams.e = launchParams.LJI;
                longPressPanelParams.l = onDismissListener;
                boolean zLaunch = LongPressPanelLauncher.launch(launchParams.LIZIZ, longPressPanelParams, (InterfaceC2238708j8<C21629419e5>) null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("openLongPressPanelInMainActivity launchResult: ");
                sb2.append(zLaunch);
                feedCommonLogger.i("FeedLongPressHelper", StringBuilderCache.release(sb2));
            } else {
                Aweme aweme2 = launchParams.LJIIIZ;
                if (aweme2 != null) {
                    LongPressPanelParams longPressPanelParams2 = new LongPressPanelParams();
                    if (Intrinsics.areEqual("general_search", launchParams.LIZLLL)) {
                        str = "search_result_all_video";
                    } else if (!Intrinsics.areEqual("search_result", launchParams.LIZLLL) && (!Intrinsics.areEqual("search_experience", launchParams.LIZLLL) || !SearchLongPressPanelExp.LIZ())) {
                        str = "";
                    } else {
                        str = "search_result_video_video";
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if ((Intrinsics.areEqual("general_search", launchParams.LIZLLL) || Intrinsics.areEqual("search_result", launchParams.LIZLLL) || Intrinsics.areEqual("search_experience", launchParams.LIZLLL)) && (SearchLongPressPanelExp.LIZ() || LPPFunctionConfig.LIZIZ())) {
                        LongPressPanelSubSceneEnum longPressPanelSubSceneEnum = LongPressPanelSubSceneEnum.SEARCH_INNER;
                        JSONObject searchParamsFromPipeline = EventTrackingUtils.getSearchParamsFromPipeline(launchParams.LJIIIZ, activity);
                        linkedHashMap.put("is_inner", ProfileManager.VERSION);
                        if (searchParamsFromPipeline == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(searchParamsFromPipeline)) == null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                        }
                        linkedHashMap.put("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        if (longPressPanelSubSceneEnum != null) {
                            longPressPanelParams2.LJIIJ(longPressPanelSubSceneEnum);
                        }
                    }
                    LongPressDialogMobBean longPressDialogMobBean = new LongPressDialogMobBean(0);
                    FeedParam feedParam2 = launchParams.LJ;
                    if (feedParam2 != null) {
                        searchId = feedParam2.getSearchId();
                    } else {
                        searchId = null;
                    }
                    longPressDialogMobBean.LJII(searchId);
                    FeedParam feedParam3 = launchParams.LJ;
                    if (feedParam3 != null) {
                        fromGroupId = feedParam3.getFromGroupId();
                    } else {
                        fromGroupId = null;
                    }
                    longPressDialogMobBean.LJI(fromGroupId);
                    FeedParam feedParam4 = launchParams.LJ;
                    if (feedParam4 != null) {
                        searchKeyword = feedParam4.getSearchKeyword();
                    } else {
                        searchKeyword = null;
                    }
                    longPressDialogMobBean.LJIIIIZZ(searchKeyword);
                    FeedParam feedParam5 = launchParams.LJ;
                    if (feedParam5 != null) {
                        searchResultId = feedParam5.getSearchResultId();
                    } else {
                        searchResultId = null;
                    }
                    longPressDialogMobBean.LJIIIZ(searchResultId);
                    if (aweme2.getOtherParam("extra_key_im_filter_group_chat") != null) {
                        Object otherParam = aweme2.getOtherParam("extra_key_im_filter_group_chat");
                        Intrinsics.checkNotNullExpressionValue(otherParam, "getOtherParam(...)");
                        zBooleanValue = ((Boolean) otherParam).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    if (aweme2.getOtherParam("extra_key_filter_im_share") != null) {
                        Object otherParam2 = aweme2.getOtherParam("extra_key_filter_im_share");
                        Intrinsics.checkNotNullExpressionValue(otherParam2, "getOtherParam(...)");
                        zBooleanValue2 = ((Boolean) otherParam2).booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                    Bundle bundle = new Bundle();
                    FeedParam feedParam6 = launchParams.LJ;
                    if (feedParam6 != null) {
                        imChatType = feedParam6.getImChatType();
                    } else {
                        imChatType = null;
                    }
                    bundle.putString("chat_type", imChatType);
                    DialogInterface.OnDismissListener onDismissListener2 = new DialogInterface.OnDismissListener() { // from class: X.0tzf
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            DetailFeedManager.LIZ.getClass();
                            DetailFeedManager.LIZ().exitDislikeMode(activity, true);
                        }
                    };
                    longPressPanelParams2.setAweme(launchParams.LJIIIZ);
                    longPressPanelParams2.setOriginEnterMethod("long_press");
                    longPressPanelParams2.setEnterFrom(launchParams.LIZLLL);
                    FeedParam feedParam7 = launchParams.LJ;
                    if (feedParam7 == null || (previousPage = feedParam7.getPreviousPage()) == null) {
                        previousPage = "";
                    }
                    longPressPanelParams2.d = previousPage;
                    String str5 = launchParams.LJFF;
                    Intrinsics.checkNotNullParameter(str5, "<set-?>");
                    longPressPanelParams2.h = str5;
                    longPressPanelParams2.i = str;
                    longPressPanelParams2.f9889J = linkedHashMap;
                    FeedParam feedParam8 = launchParams.LJ;
                    if (feedParam8 != null) {
                        tabName = feedParam8.getTabName();
                    } else {
                        tabName = null;
                    }
                    longPressPanelParams2.f9894t = tabName;
                    longPressPanelParams2.T = C1669770tRc.LIZ(true);
                    longPressPanelParams2.L = zBooleanValue2;
                    longPressPanelParams2.setExtras(bundle);
                    longPressPanelParams2.K = zBooleanValue;
                    longPressPanelParams2.f9890O = System.currentTimeMillis();
                    longPressPanelParams2.e = launchParams.LJI;
                    longPressPanelParams2.l = onDismissListener2;
                    boolean zLaunch2 = LongPressPanelLauncher.launch(launchParams.LIZIZ, longPressPanelParams2, (InterfaceC2238708j8<C21629419e5>) null);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("openLongPressPanelInMainActivity launchResult: ");
                    sb3.append(zLaunch2);
                    feedCommonLogger.i("FeedLongPressHelper", StringBuilderCache.release(sb3));
                }
            }
        }
        EventBusWrapper.post(c1351460lAD);
        InterfaceC1671370tUC interfaceC1671370tUC = launchParams.LJIILIIL;
        if (interfaceC1671370tUC != null) {
            interfaceC1671370tUC.callback();
        }
    }
}
