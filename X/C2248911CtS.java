package X;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.keva.Keva;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.landing.component.MPFFamiliarEnterComponent;
import com.ss.android.ugc.aweme.familiar.landing.component.MPFFamiliarTabAbilityComponent;
import com.ss.android.ugc.aweme.familiar.landing.component.MPFFamiliarTabClickComponent;
import com.ss.android.ugc.aweme.familiar.landing.component.MPFFamiliarTabLandingComponent;
import com.ss.android.ugc.aweme.familiar.landing.component.MPFFeedFamiliarAbilityComponent;
import com.ss.android.ugc.aweme.familiar.landing.component.MPFHotLaunchEnterFamiliarComponent;
import com.ss.android.ugc.aweme.familiar.pitaya.FamiliarPitayaInnerPush;
import com.ss.android.ugc.aweme.familiar.pitaya.FamiliarPitayaSnackBar;
import com.ss.android.ugc.aweme.familiar.pitaya.FamiliarRecommendPitayaEntranceLabel;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CtS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248911CtS implements IFamiliarLandingService {
    public static final C2248911CtS LIZ = new C2248911CtS();

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService
    public final boolean enableFeedNonVideoCard() {
        boolean z = C3207016c.LIZ;
        return C3207016c.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService
    public final BaseComponent<ViewModel> getMPFFamiliarEnterComponent() {
        return new MPFFamiliarEnterComponent();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService
    public final BaseComponent<ViewModel> getMPFFamiliarTabAbilityComponent() {
        return new MPFFamiliarTabAbilityComponent();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService
    public final BaseComponent<ViewModel> getMPFFamiliarTabClickComponent() {
        return new MPFFamiliarTabClickComponent();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService
    public final BaseComponent<ViewModel> getMPFFamiliarTabLandingComponent() {
        return new MPFFamiliarTabLandingComponent();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService
    public final BaseComponent<ViewModel> getMPFFeedFamiliarAbilityComponent() {
        return new MPFFeedFamiliarAbilityComponent();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService
    public final BaseComponent<ViewModel> getMPFHotLaunchEnterFamiliarComponent() {
        return new MPFHotLaunchEnterFamiliarComponent();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService
    public final String getLandingFamiliarTypeForPitaya() {
        FamiliarPitayaSnackBar.LIZ.getClass();
        return String.valueOf(FamiliarPitayaSnackBar.LIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService
    public final void backToFamiliarFromDetail() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(topActivity, "aweme://main");
        smartRouteBuildRoute.withParam("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "FAMILIAR");
        smartRouteBuildRoute.withParam("route_cid", "FamiliarLandingService_backToFamiliarFromDetail");
        smartRouteBuildRoute.addFlags(67108864);
        smartRouteBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService
    public final boolean isLandingFamiliarTab() {
        if (AccountProxyService.userService().getCurUser().getPublishLandingTab() == 3 || !FamiliarTabService.INSTANCE.baseService().haveFamiliarTab()) {
            return false;
        }
        return !AccountProxyService.userService().getCurUser().isHasEverOver1KFans();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService
    public final void registerFamiliarPitayaCenter() {
        if (!C1025350cgE.LIZ) {
            C1025350cgE.LIZ("registerMessageHandler: SnackBar");
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0cgD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PitayaCoreFactory.getCore(C1025350cgE.LIZIZ).registerMessageHandler("familiar_tab_landing_snack_bar", FamiliarPitayaSnackBar.FamiliarSnackBarMessageHandler.INSTANCE);
                }
            });
            if (FamiliarTabService.INSTANCE.baseService().haveFamiliarTab()) {
                C1025350cgE.LIZ("registerMessageHandler: InnerPush");
                ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.1CtU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PitayaCoreFactory.getCore(C1025350cgE.LIZIZ).registerMessageHandler("innerpush_universal_trigger_native_features", FamiliarPitayaInnerPush.FamiliarInnerPushMessageHandler.INSTANCE);
                    }
                });
            }
            C1025350cgE.LIZ("registerMessageHandler: FamiliarRecommend");
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.1CtT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PitayaCoreFactory.getCore(C1025350cgE.LIZIZ).registerMessageHandler("familiar_recommend_entrance_label", FamiliarRecommendPitayaEntranceLabel.FamiliarRecommendEntranceMessageHandler.INSTANCE);
                }
            });
            C1025350cgE.LIZ = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService
    public final void updateLastFamiliarDotCount(long j) {
        FamiliarPitayaSnackBar.LIZ.getClass();
        FamiliarPitayaSnackBar.LJ = (int) j;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService
    public final boolean checkActivityShown(String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Keva keva = C1295060jhF.LIZ;
        return C1295060jhF.LIZ.getStringSet("key_profile_hint_shown_activity_ids", new LinkedHashSet()).contains(activityId);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService
    public final void setProfileActivityAsShown(String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Keva keva = C1295060jhF.LIZ;
        if (activityId.length() != 0) {
            Keva keva2 = C1295060jhF.LIZ;
            Set<String> stringSet = keva2.getStringSet("key_profile_hint_shown_activity_ids", new LinkedHashSet());
            stringSet.add(activityId);
            keva2.storeStringSet("key_profile_hint_shown_activity_ids", stringSet);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService
    public final void changeToFamiliar(FragmentActivity activity, TabRouteConfig tabRouteConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tabRouteConfig, "tabRouteConfig");
        C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
        if (iMPFPageAbility != null) {
            iMPFPageAbility.Qc0();
        }
        C0M1D.LIZ(activity).GW("FAMILIAR", tabRouteConfig);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService
    public final String getFamiliarTabLandingTitleDes(FragmentActivity fragmentActivity, String str) throws Resources.NotFoundException {
        InterfaceC2253951D3u interfaceC2253951D3uLJIJJLI = FamiliarTabService.INSTANCE.dotService().LJIJJLI();
        if (interfaceC2253951D3uLJIJJLI != null && interfaceC2253951D3uLJIJJLI.ZU() && interfaceC2253951D3uLJIJJLI.vB() > 0) {
            String string = C817760Vvn.LJ().getString(R.string.__res_0x7f112de7, Integer.valueOf(interfaceC2253951D3uLJIJJLI.vB()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarLandingService
    public final void landToFamiliar(String str, String str2, TabRouteConfig tabRouteConfig, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(tabRouteConfig, "tabRouteConfig");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Bundle bundle = new Bundle();
        C1BQP.LJI(tabRouteConfig, bundle);
        bundle.putString("tabid", "homepage_familiar");
        bundle.putString("enter_from", str);
        bundle.putString("enter_method", str2);
        InterfaceC1146810fq8 homeRouteAbility = EzHomePage.INSTANCE.getHomeRouteAbility();
        if (homeRouteAbility != null) {
            homeRouteAbility.z81(bundle, activity);
        }
    }
}
