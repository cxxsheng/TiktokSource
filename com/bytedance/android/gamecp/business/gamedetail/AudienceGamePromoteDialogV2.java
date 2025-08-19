package com.bytedance.android.gamecp.business.gamedetail;

import X.AbstractC19659211p5;
import X.AbstractC19661011pN;
import X.AbstractC19664411pv;
import X.C0WPQ;
import X.C1478570oTE;
import X.C1674880tZr;
import X.C1753206n1;
import X.C1884310z1e;
import X.C19545111Sc;
import X.C19599911fW;
import X.C19600411fb;
import X.C19601211fj;
import X.C19610911hI;
import X.C19619511ig;
import X.C19620711is;
import X.C19622211j7;
import X.C19622311j8;
import X.C19622611jB;
import X.C19624811jX;
import X.C19626511jo;
import X.C19626811jr;
import X.C19630411kR;
import X.C19632511km;
import X.C19633011kr;
import X.C19634111l2;
import X.C19634211l3;
import X.C19643211mV;
import X.C19643311mW;
import X.C19654111oG;
import X.C19654211oH;
import X.C19655911oY;
import X.C19660911pM;
import X.C19661111pO;
import X.C19661311pQ;
import X.C19661711pU;
import X.C19662011pX;
import X.C19662611pd;
import X.C19663011ph;
import X.C19663511pm;
import X.C19667711qS;
import X.C19667811qT;
import X.C19667911qU;
import X.C19669711qm;
import X.C19671711r6;
import X.C19673711rQ;
import X.C19674411rX;
import X.C19676111ro;
import X.C19681511sg;
import X.C19681911sk;
import X.C19682011sl;
import X.C2422409Ul;
import X.C646030PFm;
import X.C826900WPd;
import X.C968410bCO;
import X.C968430bCQ;
import X.C968490bCW;
import X.C968500bCX;
import X.C968510bCY;
import X.InterfaceC1674890tZs;
import X.InterfaceC19606011gV;
import X.InterfaceC19618211iT;
import X.InterfaceC19641011m9;
import X.InterfaceC19660811pL;
import X.InterfaceC19661911pW;
import X.InterfaceC19669011qf;
import X.InterfaceC19673611rP;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS126S0100000_39;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.android.gamecp.base.gamedetail.ShowType;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.GamePlatformType;
import com.bytedance.android.gamecp.business.download.recovery.DisasterRecoveryManager;
import com.bytedance.android.gamecp.business.gamedetail.AudienceGamePromoteDialogV2;
import com.bytedance.android.gamecp.business.gamedetail.asyncinflate.GameAsyncInflate;
import com.bytedance.android.gamecp.business.gamedetail.component.announcement.GameAnnouncementWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV6;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.GameBasicInfoComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.GameBasicInfoComponentV3;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.GameBasicInfoComponentV4;
import com.bytedance.android.gamecp.business.gamedetail.component.betaapply.download.BetaApplyDownloadButtonComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.betaapply.signup.BetaApplySignUpButtonComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.bottombar.BottomContainerWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.cloudplaybutton.CloudPlayButtonComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.comment.GameCommentComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betadownload.NewBetaDownloadComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betasignupbutton.NewBetaSignUpComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.buybutton.NewBuyComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.cloudgameplaybutton.NewCloudPlayComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.commentbutton.NewCommentComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.downloadbutton.NewDownloadComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.minigameplaybutton.NewMiniGameComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.reservebutton.NewReserveComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.downloadbutton.DownloadButtonComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.fansgroup.AudiencePlayGroupComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.floating.FloatingWindowComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.interactionplay.InteractionPlayEntranceComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.intro.GameIntroComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist.ColListComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist.loadmore.BottomLoadingComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.lynx.GameDetailLynxWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.mapplay.MapPlayEntranceLayerComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.minigamebar.MiniGameBarComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.minigameplay.MiniGamePlayLaunchButtonComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.nav.NavTabComponentV4;
import com.bytedance.android.gamecp.business.gamedetail.component.officialaccount.GameOfficialAccountComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameBasicInfoComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameBasicInfoComponentV3;
import com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.OrderButtonComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.relativebiggame.RelativeBigGameWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.relativeminigame.RelativeMiniGameWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldComponentV3;
import com.bytedance.android.gamecp.business.gamedetail.component.tab.GameTabComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.teamplayentrance.TeamPlayEntranceLayerComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.betaapply.download.TitleBetaApplyDownloadButtonComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.betaapply.signup.TitleBetaApplySignUpButtonComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.downloadbtn.TitleBetaTestDownloadBtnComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.downloadbtn.TitleDownloadBtnComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.info.TitleBarInfoComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.minigame.TitleMiniGameButtonComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.miniplay.TitleMiniPlayButtonComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.reserverbtn.TitleReserveButtonComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.score.TitleScoreInfoComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.topheadcol.TopHeadColComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.twoactionbutton.TwoActionButtonComponent;
import com.bytedance.android.gamecp.business.gamedetail.page.PageBuilder;
import com.bytedance.android.gamecp.business.gamedetail.page.root.AudienceGameRootReduerKt;
import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPageRequestEffect;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedParentRecyclerView;
import com.bytedance.android.gamecp.business.hybrid.GameDetailHybridCardPool;
import com.bytedance.android.gamecp.business.hybrid.GameDetailLynxConfigProvider;
import com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.ui.RoundRectLayoutV2;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.common.whiteboxtest.GamecpWhiteBoxTester;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.service.IHostLiveService;
import com.bytedance.android.gamecp.host_api.service.IHostMonitorService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.AndroidLifeCycleEffect;
import com.bytedance.ies.sve_core.PureViewImplDelegate;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public class AudienceGamePromoteDialogV2 extends BottomSheetDialogFragment {
    public static final C19643311mW Companion = new C19643311mW();
    public static String lastShowFmpTrackId;
    public final Lazy audienceGameRootPage$delegate;
    public BottomSheetBehavior<FrameLayout> behavior;
    public PureWidget<C19669711qm> bottomContainerWidget;
    public int currentOrientation;
    public WidgetEffect gameDetailPageRequestEffect;
    public boolean hasDialogInHalfScreenState;
    public boolean hasInitBottomSheet;
    public final Lazy landScapeHideNavigation$delegate;
    public Disposable liveEndDispose;
    public final C19660911pM mComponentFactory;
    public View mContainerView;
    public InterfaceC19669011qf mDismissListener;
    public C19633011kr mGameDetailRequest;
    public InterfaceC19661911pW pageAccessoryProcessor;
    public int screenHeightDp;
    public int screenWidthDp;
    public C19661711pU scrollControlEffect;
    public View trackView;
    public int gameStage = C19663511pm.LJIIIZ;
    public final Lazy mGameDetailStrategy$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 67));

    @JvmStatic
    public static final AudienceGamePromoteDialogV2 newInstance(Bundle bundle) {
        Companion.getClass();
        return C19643311mW.LIZ(bundle);
    }

    public final void setOnDismissListener(InterfaceC19669011qf interfaceC19669011qf) {
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        doDismissInternal();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        doDismissInternal();
    }

    public final boolean getHasDialogInHalfScreenState() {
        return this.hasDialogInHalfScreenState;
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        return super.getContext();
    }

    private final boolean getLandScapeHideNavigation() {
        return ((Boolean) this.landScapeHideNavigation$delegate.getValue()).booleanValue();
    }

    private final AbstractC19661011pN getMGameDetailStrategy() {
        return (AbstractC19661011pN) this.mGameDetailStrategy$delegate.getValue();
    }

    public final C19663011ph getAudienceGameRootPage() {
        return (C19663011ph) this.audienceGameRootPage$delegate.getValue();
    }

    private final String getFmpTrackId() {
        String strLIZIZ;
        Bundle arguments = getArguments();
        if (arguments == null || (strLIZIZ = C19622311j8.LIZIZ(arguments, "fmp_track_id")) == null) {
            return "";
        }
        return strLIZIZ;
    }

    private final boolean isFullScreenLaunch() {
        String string;
        String strLIZIZ;
        Bundle arguments = getArguments();
        if (arguments != null && (strLIZIZ = C19622311j8.LIZIZ(arguments, "is_fullscreen")) != null) {
            string = StringsKt__StringsKt.trim((CharSequence) strLIZIZ).toString();
        } else {
            string = null;
        }
        return Intrinsics.areEqual(string, ProfileManager.VERSION);
    }

    private final void doDismissInternal() {
        try {
            InterfaceC19661911pW interfaceC19661911pW = this.pageAccessoryProcessor;
            if (interfaceC19661911pW != null) {
                BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.behavior;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.getState();
                }
                interfaceC19661911pW.LIZLLL();
            }
            C19673711rQ.LIZLLL(this).Yk1(new C19674411rX<Object>() { // from class: X.11pe
            }, new InterfaceC19618211iT() { // from class: X.11pg
            });
            getParentFragmentManager();
            super.dismissAllowingStateLoss();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.aud28", "doDismissInternal", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Dialog dialog;
        Window window2;
        super.onStop();
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.isAttachedToWindow() && (dialog = getDialog()) != null && (window2 = dialog.getWindow()) != null) {
            window2.setWindowAnimations(0);
        }
    }

    private final void finishActivity() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (Intrinsics.areEqual(activity.getClass(), HostProxy.getHostService().getLiveService().LJLJLJ())) {
                activity.finish();
                return;
            }
            return;
        }
        Activity[] activityStack = HostProxy.getHostService().getHostAppService().getActivityStack();
        if (activityStack == null) {
            activityStack = new Activity[0];
        }
        for (Activity activity2 : activityStack) {
            if (activity2 != null && Intrinsics.areEqual(activity2.getClass(), HostProxy.getHostService().getLiveService().LJLJLJ())) {
                activity2.finish();
                return;
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.behavior;
        if (bottomSheetBehavior != null && bottomSheetBehavior.getState() == 4) {
            onDialogHoverStateChange(4);
        } else {
            onDialogHoverStateChange(5);
        }
        finishActivity();
        IHostMonitorService iHostMonitorService = C19655911oY.LIZ;
        if (iHostMonitorService != null) {
            iHostMonitorService.LLIIIILZ("gamecp_game_detail_page");
            iHostMonitorService.LJJLIIIJLJLI();
            iHostMonitorService.LJJIJLIJ();
            iHostMonitorService.clear();
        }
        C19655911oY.LIZIZ = null;
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null) {
            interfaceC19606011gV.onDetailPageDestroy();
        }
        FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
        FMPMonitorTracker.LIZ.LJIILLIIL(getFmpTrackId(), "exit_early");
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        boolean z;
        super.onPause();
        InterfaceC19661911pW interfaceC19661911pW = this.pageAccessoryProcessor;
        if (interfaceC19661911pW != null) {
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.behavior;
            if (bottomSheetBehavior != null && 3 == bottomSheetBehavior.getState()) {
                z = true;
            } else {
                z = false;
            }
            interfaceC19661911pW.LIZ(z);
        }
        FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
        FMPMonitorTracker.LIZJ(getFmpTrackId(), true);
        InterfaceC19641011m9 interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class);
        if (interfaceC19641011m9 != null) {
            interfaceC19641011m9.sendJsEventToEventCenter("gameDetailPageVisibilityChange", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("visible", Boolean.FALSE)));
        }
        C19655911oY.LIZJ("gamecp_game_detail_page");
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Window window;
        InterfaceC19606011gV interfaceC19606011gV;
        InterfaceC19673611rP interfaceC19673611rP = getAudienceGameRootPage().LIZIZ;
        if (interfaceC19673611rP != null) {
            interfaceC19673611rP.sendIntent(C19620711is.LIZ);
        }
        super.onResume();
        IHostMonitorService iHostMonitorService = C19655911oY.LIZ;
        Dialog dialog = getDialog();
        String strLIZIZ = null;
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        C19655911oY.LIZIZ = new WeakReference<>(window);
        C19655911oY.LIZIZ("gamecp_game_detail_page");
        IHostLiveService liveService = HostProxy.getHostService().getLiveService();
        HashMap<String, String> map = new HashMap<>();
        map.put("enter_from", "");
        map.put("promote_game_id", "");
        map.put("promote_game_name", "");
        map.put("promote_scene", "");
        map.put("order", "");
        map.put("label", "");
        liveService.setLiveLogData(map);
        Bundle arguments = getArguments();
        if (arguments != null) {
            strLIZIZ = C19622311j8.LIZIZ(arguments, "promote_scene");
        }
        boolean z = false;
        if (Intrinsics.areEqual(strLIZIZ, "0") && (interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class)) != null) {
            interfaceC19606011gV.setGameDetailDismissed(false);
        }
        InterfaceC19661911pW interfaceC19661911pW = this.pageAccessoryProcessor;
        if (interfaceC19661911pW != null) {
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.behavior;
            if (bottomSheetBehavior != null && 3 == bottomSheetBehavior.getState()) {
                z = true;
            }
            interfaceC19661911pW.onResume(z);
        }
        InterfaceC19641011m9 interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class);
        if (interfaceC19641011m9 != null) {
            interfaceC19641011m9.sendJsEventToEventCenter("gameDetailPageVisibilityChange", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("visible", Boolean.TRUE)));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Context context;
        Activity activity;
        Context context2;
        BottomSheetDialog bottomSheetDialog;
        Activity activity2;
        ContextWrapper contextWrapper;
        try {
            super.onStart();
            Dialog dialog = getDialog();
            Context baseContext = null;
            if (dialog != null) {
                context = dialog.getContext();
            } else {
                context = null;
            }
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (activity != null && activity.isFinishing()) {
                dismiss();
                return;
            }
            Dialog dialog2 = getDialog();
            if (dialog2 != null) {
                context2 = dialog2.getContext();
            } else {
                context2 = null;
            }
            if ((context2 instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context2) != null) {
                baseContext = contextWrapper.getBaseContext();
            }
            if ((baseContext instanceof Activity) && (activity2 = (Activity) baseContext) != null && activity2.isFinishing()) {
                dismiss();
                return;
            }
            Dialog dialog3 = getDialog();
            if ((dialog3 instanceof BottomSheetDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog3) != null) {
                initBottomSheet(bottomSheetDialog);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.aud28", "ost", "java/lang/Exception", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(e);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            GameCPLogger.LIZIZ("gameDetail-onStart exception", stackTraceString);
            C19610911hI.LIZLLL("gameDetail-onStart", e);
            C19655911oY.LIZ(e, "gameDetail-onStart");
        }
    }

    public AudienceGamePromoteDialogV2() {
        GameDetailComponent<? extends DetailPageViewItemProps> audienceStrategyComponentV3;
        GameDetailComponent<? extends DetailPageViewItemProps> audienceStrategyComponent;
        final C19660911pM c19660911pM = new C19660911pM(null);
        c19660911pM.LJI(3, new GameTabComponent(c19660911pM));
        c19660911pM.LJI(5, new GameBasicInfoComponent());
        c19660911pM.LJI(34, new GameBasicInfoComponentV3());
        c19660911pM.LJI(41, new GameBasicInfoComponentV4());
        c19660911pM.LJI(56, new GameDetailComponent<C19681911sk>() { // from class: X.11se
            /* JADX WARN: Removed duplicated region for block: B:47:0x00db A[PHI: r8
              0x00db: PHI (r8v2 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String) binds: [B:19:0x003f, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.InterfaceC673990QPa LIZLLL(boolean r27, int r28, org.json.JSONObject r29) {
                /*
                    Method dump skipped, instructions count: 245
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19681311se.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
            }

            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final PureWidget<C19681911sk> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19681911sk>, Unit> function1) {
                C19619511ig c19619511ig;
                InterfaceC19618611iX interfaceC19618611iX = this.LJI;
                if (interfaceC19618611iX instanceof C19619511ig) {
                    c19619511ig = (C19619511ig) interfaceC19618611iX;
                } else {
                    c19619511ig = null;
                }
                return new AudienceGameDetailInfoWidgetV5(c19619511ig);
            }
        });
        c19660911pM.LJI(57, new GameDetailComponent<C19682011sl>() { // from class: X.11sf
            /* JADX WARN: Removed duplicated region for block: B:59:0x0102 A[PHI: r25
              0x0102: PHI (r25v2 java.lang.String) = (r25v0 java.lang.String), (r25v3 java.lang.String) binds: [B:26:0x005c, B:24:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.InterfaceC673990QPa LIZLLL(boolean r36, int r37, org.json.JSONObject r38) {
                /*
                    Method dump skipped, instructions count: 369
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19681411sf.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
            }

            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final PureWidget<C19682011sl> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19682011sl>, Unit> function1) {
                C19619511ig c19619511ig;
                InterfaceC19618611iX interfaceC19618611iX = this.LJI;
                if (interfaceC19618611iX instanceof C19619511ig) {
                    c19619511ig = (C19619511ig) interfaceC19618611iX;
                } else {
                    c19619511ig = null;
                }
                return new AudienceGameDetailInfoWidgetV6(c19619511ig, c19664911q0);
            }
        });
        c19660911pM.LJI(42, new TopHeadColComponent(c19660911pM));
        c19660911pM.LJI(9, new DownloadButtonComponent());
        c19660911pM.LJI(22, new GameDetailComponent<C19630411kR>() { // from class: X.11kI
            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
                final String strLIZIZ;
                final C19630611kT c19630611kT;
                final C19619111ic c19619111ic;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
                if (jSONObject != null) {
                    strLIZIZ = C19643411mX.LIZIZ(jSONObject);
                } else {
                    strLIZIZ = "";
                }
                final C19626811jr c19626811jr = null;
                if (jSONObject != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("style");
                    if (jSONObjectOptJSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    c19630611kT = (C19630611kT) C637502Ty.LJII(C19630611kT.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject2 != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
                    }
                    c19619111ic = (C19619111ic) C637502Ty.LJII(C19619111ic.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                } else {
                    c19630611kT = null;
                    c19619111ic = null;
                }
                InterfaceC19618611iX interfaceC19618611iX = this.LJII;
                if (interfaceC19618611iX instanceof C19626811jr) {
                    c19626811jr = (C19626811jr) interfaceC19618611iX;
                }
                return new C19624211jR(strLIZIZ, c19619111ic, c19630611kT, c19626811jr) { // from class: X.11kR
                    public final String LJII;
                    public final C19619111ic LJIIIIZZ;
                    public final C19630611kT LJIIIZ;
                    public final C19626811jr LJIIJ;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C19630411kR)) {
                            return false;
                        }
                        C19630411kR c19630411kR = (C19630411kR) obj;
                        return Intrinsics.areEqual(this.LJII, c19630411kR.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19630411kR.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19630411kR.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19630411kR.LJIIJ);
                    }

                    public final int hashCode() {
                        int iHashCode = this.LJII.hashCode() * 31;
                        C19619111ic c19619111ic2 = this.LJIIIIZZ;
                        int iHashCode2 = (iHashCode + (c19619111ic2 == null ? 0 : c19619111ic2.hashCode())) * 31;
                        C19630611kT c19630611kT2 = this.LJIIIZ;
                        int iHashCode3 = (iHashCode2 + (c19630611kT2 == null ? 0 : c19630611kT2.hashCode())) * 31;
                        C19626811jr c19626811jr2 = this.LJIIJ;
                        return iHashCode3 + (c19626811jr2 != null ? c19626811jr2.hashCode() : 0);
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("GameBetaTestDownloadButtonItemProps(buttonID=");
                        sb.append(this.LJII);
                        sb.append(", buttonData=");
                        sb.append(this.LJIIIIZZ);
                        sb.append(", buttonStyle=");
                        sb.append(this.LJIIIZ);
                        sb.append(", buttonCommonData=");
                        sb.append(this.LJIIJ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(strLIZIZ, 22, c19619111ic, c19630611kT, c19626811jr, null);
                        Intrinsics.checkNotNullParameter(strLIZIZ, "buttonID");
                        this.LJII = strLIZIZ;
                        this.LJIIIIZZ = c19619111ic;
                        this.LJIIIZ = c19630611kT;
                        this.LJIIJ = c19626811jr;
                    }
                };
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0018 A[PHI: r3
              0x0018: PHI (r3v3 X.11jO) = (r3v0 X.11jO), (r3v4 X.11jO) binds: [B:10:0x0016, B:8:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:13:0x001c A[PHI: r3
              0x001c: PHI (r3v2 X.11jO) = (r3v0 X.11jO), (r3v3 X.11jO) binds: [B:10:0x0016, B:12:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.bytedance.ies.sve_core.PureWidget<X.C19630411kR> LIZ(X.C19664911q0 r8, com.bytedance.ies.sve_list.SVEAdapter<com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, ?> r9, androidx.fragment.app.FragmentManager r10, kotlin.jvm.functions.Function1<? super com.bytedance.ies.sve_core.PureWidget<X.C19630411kR>, kotlin.Unit> r11) {
                /*
                    r7 = this;
                    X.11iX r6 = r7.LJII
                    boolean r0 = r6 instanceof X.C19626811jr
                    if (r0 == 0) goto L2f
                    X.11jr r6 = (X.C19626811jr) r6
                L8:
                    X.11jL r5 = new X.11jL
                    r4 = 0
                    if (r8 == 0) goto L11
                    X.11jO r3 = r8.LJII
                    if (r3 != 0) goto L18
                L11:
                    X.11jO r3 = new X.11jO
                    r3.<init>(r4)
                    if (r8 == 0) goto L1c
                L18:
                    X.11kK r2 = r8.LJIIIZ
                    if (r2 != 0) goto L21
                L1c:
                    X.11kK r2 = new X.11kK
                    r2.<init>(r4)
                L21:
                    if (r6 == 0) goto L2b
                    boolean r1 = r6.LJII()
                    r0 = 1
                    if (r1 != r0) goto L2b
                    r4 = 1
                L2b:
                    r5.<init>(r3, r6, r2, r4)
                    return r5
                L2f:
                    r6 = 0
                    goto L8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19629511kI.LIZ(X.11q0, com.bytedance.ies.sve_list.SVEAdapter, androidx.fragment.app.FragmentManager, kotlin.jvm.functions.Function1):com.bytedance.ies.sve_core.PureWidget");
            }
        });
        c19660911pM.LJI(0, new GameIntroComponent());
        c19660911pM.LJI(1, new AbstractC19659211p5<C19654111oG>(c19660911pM) { // from class: X.11oH
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c19660911pM, "lynx_card");
                Intrinsics.checkNotNullParameter(c19660911pM, "componentFactory");
            }

            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
                String strOptString;
                int iOptInt;
                double dOptDouble;
                JSONObject jSONObjectOptJSONObject;
                String strOptString2;
                C19619511ig c19619511ig;
                C19626811jr c19626811jr;
                String str;
                String str2;
                String str3;
                String str4;
                String str5;
                int i2;
                String str6;
                String str7;
                boolean z2;
                JSONObject jSONObject2;
                JSONObject jSONObjectOptJSONObject2;
                if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data")) != null) {
                    strOptString = jSONObjectOptJSONObject2.optString("name");
                } else {
                    strOptString = null;
                    if (jSONObject == null) {
                        iOptInt = 0;
                        dOptDouble = 0.0d;
                    }
                    C785300UkX c785300UkX = new C785300UkX(iOptInt, dOptDouble);
                    if (jSONObject == null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("metadata")) != null && (strOptString2 = jSONObjectOptJSONObject.optString("schema")) != null) {
                        InterfaceC19618611iX interfaceC19618611iX = this.LJI;
                        if (interfaceC19618611iX instanceof C19619511ig) {
                            c19619511ig = (C19619511ig) interfaceC19618611iX;
                        } else {
                            c19619511ig = null;
                        }
                        InterfaceC19618611iX interfaceC19618611iX2 = this.LJII;
                        if (interfaceC19618611iX2 instanceof C19626811jr) {
                            c19626811jr = (C19626811jr) interfaceC19618611iX2;
                        } else {
                            c19626811jr = null;
                        }
                        String strLIZIZ = C19643411mX.LIZIZ(jSONObject);
                        String strLIZJ = C19643411mX.LIZJ(jSONObject);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        if (c19626811jr == null || (str = c19626811jr.LJFF) == null) {
                            str = "";
                        }
                        if (c19619511ig != null) {
                            str2 = c19619511ig.LIZLLL;
                            str3 = c19619511ig.LIZ;
                            str4 = c19619511ig.LIZIZ;
                            str5 = c19619511ig.LJI;
                            i2 = c19619511ig.LJIIJ;
                            str6 = c19619511ig.LJ;
                            str7 = c19619511ig.LJIIL;
                        } else {
                            str2 = null;
                            str3 = null;
                            str4 = null;
                            str5 = null;
                            i2 = 0;
                            str6 = null;
                            str7 = null;
                        }
                        if (c19626811jr != null) {
                            z2 = c19626811jr.LJI;
                        } else {
                            z2 = false;
                        }
                        return new C19654111oG(strLIZIZ, strLIZJ, strOptString2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str, str2, str3, strOptString, str4, str5, i2, str6, str7, c785300UkX, z2);
                    }
                    return null;
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("style");
                if (jSONObjectOptJSONObject3 == null || (jSONObject2 = jSONObjectOptJSONObject3.optJSONObject("layout")) == null) {
                    jSONObject2 = new JSONObject();
                }
                iOptInt = jSONObject2.optInt("height");
                dOptDouble = jSONObject2.optDouble("aspect_ratio");
                C785300UkX c785300UkX2 = new C785300UkX(iOptInt, dOptDouble);
                return jSONObject == null ? null : null;
            }

            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final PureWidget<C19654111oG> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19654111oG>, Unit> function1) {
                C19619511ig c19619511ig;
                InterfaceC19618611iX interfaceC19618611iX = this.LJI;
                String str = null;
                if (interfaceC19618611iX instanceof C19619511ig) {
                    c19619511ig = (C19619511ig) interfaceC19618611iX;
                } else {
                    c19619511ig = null;
                }
                C19654111oG c19654111oG = (C19654111oG) this.LJ;
                if (c19654111oG != null) {
                    str = c19654111oG.LIZIZ;
                }
                return new GameDetailLynxWidget(c19619511ig, c19664911q0, str);
            }
        });
        c19660911pM.LJI(2, new GameCommentComponent());
        c19660911pM.LJI(12, new GameDetailComponent<C19626511jo>() { // from class: X.11kJ
            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                C19626811jr c19626811jr = null;
                if (jSONObject != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    C19626611jp c19626611jp = (C19626611jp) C637502Ty.LJII(C19626611jp.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    if (c19626611jp != null) {
                        String strLIZIZ = C19643411mX.LIZIZ(jSONObject);
                        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
                        if (interfaceC19618611iX instanceof C19626811jr) {
                            c19626811jr = (C19626811jr) interfaceC19618611iX;
                        }
                        return new C19626511jo(strLIZIZ, c19626811jr, c19626611jp);
                    }
                }
                return null;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0017  */
            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.bytedance.ies.sve_core.PureWidget<X.C19626511jo> LIZ(X.C19664911q0 r4, com.bytedance.ies.sve_list.SVEAdapter<com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, ?> r5, androidx.fragment.app.FragmentManager r6, kotlin.jvm.functions.Function1<? super com.bytedance.ies.sve_core.PureWidget<X.C19626511jo>, kotlin.Unit> r7) {
                /*
                    r3 = this;
                    X.11iX r1 = r3.LJII
                    boolean r0 = r1 instanceof X.C19626811jr
                    if (r0 == 0) goto L19
                    X.11jr r1 = (X.C19626811jr) r1
                L8:
                    com.bytedance.android.gamecp.business.gamedetail.component.securityinfo.GameDetailSecurityInfoWidget r2 = new com.bytedance.android.gamecp.business.gamedetail.component.securityinfo.GameDetailSecurityInfoWidget
                    if (r1 == 0) goto L17
                    boolean r1 = r1.LJII()
                    r0 = 1
                    if (r1 != r0) goto L17
                L13:
                    r2.<init>(r0)
                    return r2
                L17:
                    r0 = 0
                    goto L13
                L19:
                    r1 = 0
                    goto L8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19629611kJ.LIZ(X.11q0, com.bytedance.ies.sve_list.SVEAdapter, androidx.fragment.app.FragmentManager, kotlin.jvm.functions.Function1):com.bytedance.ies.sve_core.PureWidget");
            }
        });
        c19660911pM.LJI(4, new OrderGameBasicInfoComponent());
        c19660911pM.LJI(36, new OrderGameBasicInfoComponentV3());
        c19660911pM.LJI(7, new AudiencePlayGroupComponent());
        c19660911pM.LJI(8, new OrderButtonComponent());
        c19660911pM.LJI(10, new GameDetailComponent<C968430bCQ>() { // from class: X.11m4
            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
                String strLIZIZ;
                if (jSONObject != null) {
                    strLIZIZ = C19643411mX.LIZIZ(jSONObject);
                } else {
                    strLIZIZ = "";
                }
                C826990WPm c826990WPm = null;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                if (jSONObject != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    }
                    c826990WPm = (C826990WPm) C637502Ty.LJII(C826990WPm.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                return new C968430bCQ(c826990WPm, strLIZIZ);
            }

            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final PureWidget<C968430bCQ> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C968430bCQ>, Unit> function1) {
                C19626811jr c19626811jr;
                InterfaceC19618611iX interfaceC19618611iX = this.LJII;
                if (interfaceC19618611iX instanceof C19626811jr) {
                    c19626811jr = (C19626811jr) interfaceC19618611iX;
                } else {
                    c19626811jr = null;
                }
                boolean z = false;
                if (c19626811jr != null && c19626811jr.LJII()) {
                    z = true;
                }
                return new GameAnnouncementWidget(z);
            }
        });
        c19660911pM.LJI(11, new GameOfficialAccountComponent());
        c19660911pM.LJI(17, new GameDetailComponent<C19624811jX>() { // from class: X.11kG
            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                List<C19626411jn> listLIZ;
                C19626411jn c19626411jn;
                C19626811jr c19626811jr = null;
                if (jSONObject != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    C01ND c01nd = (C01ND) C637502Ty.LJII(C01ND.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    if (c01nd != null && (listLIZ = c01nd.LIZ()) != null && (c19626411jn = (C19626411jn) CollectionsKt___CollectionsKt.first((List) listLIZ)) != null) {
                        String strLIZIZ = C19643411mX.LIZIZ(jSONObject);
                        C19619011ib c19619011ibLIZ = c19626411jn.LIZ();
                        String strLIZIZ2 = c19626411jn.LIZIZ();
                        String strLIZJ = c19626411jn.LIZJ();
                        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
                        if (interfaceC19618611iX instanceof C19626811jr) {
                            c19626811jr = (C19626811jr) interfaceC19618611iX;
                        }
                        return new C19624811jX(strLIZIZ, c19619011ibLIZ, strLIZIZ2, strLIZJ, c19626811jr);
                    }
                }
                return null;
            }

            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final PureWidget<C19624811jX> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19624811jX>, Unit> function1) {
                C19602811fz c19602811fz;
                C19649911na c19649911na;
                if (c19664911q0 == null || (c19649911na = c19664911q0.LIZ) == null || (c19602811fz = c19649911na.LIZLLL) == null) {
                    c19602811fz = new C19602811fz(0, 0, 0, 0, NitaOptAB.OPEN_ALL);
                }
                return new RelativeBigGameWidget(c19602811fz);
            }
        });
        c19660911pM.LJI(18, new GameDetailComponent<C968410bCO>() { // from class: X.11kH
            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final void LJFF(PureWidget<C968410bCO> pureWidget, JSONObject jSONObject) {
                String strLIZ;
                C968060bBp c968060bBpLIZJ;
                String strLIZIZ;
                C968060bBp c968060bBpLIZJ2;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                List<C968380bCL> listLIZ;
                if (pureWidget != null) {
                    boolean z = this.LJI instanceof C19619511ig;
                    C968380bCL c968380bCL = null;
                    if (jSONObject != null) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        if (jSONObjectOptJSONObject != null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                        }
                        C01NE c01ne = (C01NE) C637502Ty.LJII(C01NE.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        if (c01ne != null && (listLIZ = c01ne.LIZ()) != null) {
                            c968380bCL = (C968380bCL) CollectionsKt___CollectionsKt.first((List) listLIZ);
                        }
                    }
                    GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pureWidget.contentView, R.id.cfg);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("mp_button_type", "side_launch");
                    String str = "";
                    if (c968380bCL == null || (c968060bBpLIZJ2 = c968380bCL.LIZJ()) == null || (strLIZ = c968060bBpLIZJ2.LIZ()) == null) {
                        strLIZ = "";
                    }
                    pairArr[1] = TuplesKt.to("current_game_id", strLIZ);
                    pairArr[2] = TuplesKt.to("current_game_type", GamePlatformType.MINI_GAME.toTrackString());
                    if (c968380bCL != null && (c968060bBpLIZJ = c968380bCL.LIZJ()) != null && (strLIZIZ = c968060bBpLIZJ.LIZIZ()) != null) {
                        str = strLIZIZ;
                    }
                    pairArr[3] = TuplesKt.to("current_game_name", str);
                    GamecpTracker.LJIIZILJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "promote_detail_launch", MapsKt__MapsKt.mapOf(pairArr), new TrackRegisterStrategy() { // from class: X.11kL
                        @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                        public final int getAutoReportStrategy() {
                            return 5;
                        }

                        @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                        public final C11H5 getGPTrackShowConfig() {
                            return new C11H5(true, 2);
                        }
                    }, false, 48);
                }
            }

            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                List<C968380bCL> listLIZ;
                C968380bCL c968380bCL;
                if (jSONObject == null) {
                    return null;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                C01NE c01ne = (C01NE) C637502Ty.LJII(C01NE.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                if (c01ne == null || (listLIZ = c01ne.LIZ()) == null || (c968380bCL = (C968380bCL) CollectionsKt___CollectionsKt.first((List) listLIZ)) == null) {
                    return null;
                }
                return new C968410bCO(C19643411mX.LIZIZ(jSONObject), c968380bCL.LIZJ(), c968380bCL.LIZ(), c968380bCL.LIZIZ());
            }

            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final PureWidget<C968410bCO> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C968410bCO>, Unit> function1) {
                C19602811fz c19602811fz;
                C19649911na c19649911na;
                if (c19664911q0 == null || (c19649911na = c19664911q0.LIZ) == null || (c19602811fz = c19649911na.LIZLLL) == null) {
                    c19602811fz = new C19602811fz(0, 0, 0, 0, NitaOptAB.OPEN_ALL);
                }
                return new RelativeMiniGameWidget(c19602811fz, function1);
            }
        });
        InterfaceC19660811pL interfaceC19660811pL = (InterfaceC19660811pL) C646030PFm.LIZ(InterfaceC19660811pL.class);
        if (interfaceC19660811pL != null && (audienceStrategyComponent = interfaceC19660811pL.getAudienceStrategyComponent()) != null) {
            c19660911pM.LJI(15, audienceStrategyComponent);
        }
        InterfaceC19660811pL interfaceC19660811pL2 = (InterfaceC19660811pL) C646030PFm.LIZ(InterfaceC19660811pL.class);
        if (interfaceC19660811pL2 != null && (audienceStrategyComponentV3 = interfaceC19660811pL2.getAudienceStrategyComponentV3()) != null) {
            c19660911pM.LJI(35, audienceStrategyComponentV3);
        }
        c19660911pM.LJI(19, new TwoActionButtonComponent(c19660911pM));
        c19660911pM.LJI(20, new CloudPlayButtonComponent());
        c19660911pM.LJI(16, new MiniGameBarComponent());
        c19660911pM.LJI(21, new MiniGamePlayLaunchButtonComponent());
        c19660911pM.LJI(23, new ScaffoldComponent(c19660911pM, "scaffold"));
        c19660911pM.LJI(33, new ScaffoldComponentV3(c19660911pM));
        c19660911pM.LJI(24, new TitleBarInfoComponent());
        c19660911pM.LJI(25, new TitleDownloadBtnComponent());
        c19660911pM.LJI(31, new TitleBetaTestDownloadBtnComponent());
        c19660911pM.LJI(26, new TitleReserveButtonComponent());
        c19660911pM.LJI(27, new TitleScoreInfoComponent());
        c19660911pM.LJI(28, new TitleMiniGameButtonComponent());
        c19660911pM.LJI(29, new TitleMiniPlayButtonComponent());
        c19660911pM.LJI(100, new AbstractC19664411pv<C968510bCY>(c19660911pM) { // from class: X.11qU
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c19660911pM, "row");
                Intrinsics.checkNotNullParameter(c19660911pM, "componentFactory");
            }

            @Override // X.AbstractC19664411pv
            public final DetailPageViewItemProps LJI(JSONObject jSONObject) {
                String strLIZIZ;
                String strLIZJ = "";
                if (jSONObject == null) {
                    strLIZIZ = "";
                } else {
                    strLIZIZ = C19643411mX.LIZIZ(jSONObject);
                    strLIZJ = C19643411mX.LIZJ(jSONObject);
                }
                C968540bCb c968540bCb = null;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                if (jSONObject != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    }
                    c968540bCb = (C968540bCb) C637502Ty.LJII(C968540bCb.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                return new DetailPageViewItemProps(strLIZIZ, strLIZJ, c968540bCb) { // from class: X.0bCY
                    public final String LIZ;
                    public final String LIZIZ;
                    public final C968540bCb LIZJ;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C968510bCY)) {
                            return false;
                        }
                        C968510bCY c968510bCY = (C968510bCY) obj;
                        return Intrinsics.areEqual(this.LIZ, c968510bCY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968510bCY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968510bCY.LIZJ);
                    }

                    public final int hashCode() {
                        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
                        C968540bCb c968540bCb2 = this.LIZJ;
                        return iHashCode + (c968540bCb2 == null ? 0 : c968540bCb2.hashCode());
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("RowAttrProps(ID=");
                        sb.append(this.LIZ);
                        sb.append(", componentId=");
                        sb.append(this.LIZIZ);
                        sb.append(", attr=");
                        sb.append(this.LIZJ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
                    public final String LIZ() {
                        return this.LIZIZ;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
                    public final String getId() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
                    public final int getType() {
                        if (TextUtils.isEmpty(this.LIZIZ)) {
                            return 100;
                        }
                        return LIZ().hashCode();
                    }

                    @Override // X.InterfaceC19673111rK
                    public final boolean LIZIZ(InterfaceC19673111rK item) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        return Intrinsics.areEqual(item, this);
                    }

                    {
                        Intrinsics.checkNotNullParameter(strLIZIZ, "ID");
                        Intrinsics.checkNotNullParameter(strLIZJ, "componentId");
                        this.LIZ = strLIZIZ;
                        this.LIZIZ = strLIZJ;
                        this.LIZJ = c968540bCb;
                    }
                };
            }

            @Override // X.AbstractC19664411pv
            public final LayoutWidget<C968510bCY> LJII(final List<? extends PureWidget<DetailPageViewItemProps>> childWidgets, final C19660911pM componentFactory, final C19664911q0 childStyle) {
                Intrinsics.checkNotNullParameter(childWidgets, "childWidgets");
                Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
                Intrinsics.checkNotNullParameter(childStyle, "childStyle");
                return new LayoutWidget<C968510bCY>(childWidgets, componentFactory, childStyle) { // from class: X.11qZ
                    public LinearLayout o;
                    public View p;

                    @Override // com.bytedance.ies.sdk.widgets.Widget
                    public final int getLayoutId() {
                        return R.layout.__res_0x7f0d144a;
                    }

                    @Override // com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
                    public final void onMount() {
                        super.onMount();
                    }

                    @Override // com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
                    public final void onUnMount() {
                        super.onUnMount();
                    }

                    @Override // com.bytedance.ies.sdk.widgets.Widget
                    public final View getLayoutView() {
                        if (this.p == null) {
                            Context context = this.context;
                            Intrinsics.checkNotNullExpressionValue(context, "context");
                            this.p = C823010WAe.LIZ(context, R.layout.__res_0x7f0d144a);
                        }
                        return this.p;
                    }

                    @Override // com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget, X.InterfaceC19672311rC
                    public final /* bridge */ /* synthetic */ void J4(InterfaceC673990QPa interfaceC673990QPa) {
                        J4((C19665511q6) interfaceC673990QPa);
                    }

                    @Override // com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget
                    /* renamed from: Ch */
                    public final void J4(C19665511q6<C968510bCY> props) {
                        Intrinsics.checkNotNullParameter(props, "props");
                        super.J4(props);
                    }

                    @Override // com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget
                    public final void Ah(List<? extends FrameLayout> itemContainers) {
                        Intrinsics.checkNotNullParameter(itemContainers, "itemContainers");
                        this.o = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ogg);
                        for (FrameLayout frameLayout : itemContainers) {
                            LinearLayout linearLayout = this.o;
                            if (linearLayout != null) {
                                linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(-2, -2));
                            }
                        }
                    }

                    @Override // com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget
                    public final void Bh(List<? extends FrameLayout> itemContainers, List<C19665011q1> layoutProps) {
                        float fLJI;
                        int iLIZJ;
                        Intrinsics.checkNotNullParameter(itemContainers, "itemContainers");
                        Intrinsics.checkNotNullParameter(layoutProps, "layoutProps");
                        int iLJ = -1;
                        int i = 0;
                        for (Object obj : layoutProps) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            C19665011q1 c19665011q1 = (C19665011q1) obj;
                            ViewGroup viewGroup = (ViewGroup) ((ArrayList) itemContainers).get(i);
                            UtilityKotlinExtentionsKt.LIZ(viewGroup);
                            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                            if (c19665011q1.LJI() > 0.0f) {
                                fLJI = c19665011q1.LJI();
                            } else {
                                fLJI = 0.0f;
                            }
                            layoutParams2.weight = fLJI;
                            if (fLJI > 0.0f) {
                                viewGroup.getLayoutParams().width = 0;
                            }
                            if (c19665011q1.LIZLLL() > 0) {
                                if (iLJ > 0) {
                                    if (iLJ >= c19665011q1.LIZLLL()) {
                                        iLIZJ = 0;
                                    } else {
                                        iLIZJ = UtilityKotlinExtentionsKt.LIZJ(c19665011q1.LIZLLL() - iLJ);
                                    }
                                    C19670511qu.LJFF(viewGroup, iLIZJ);
                                } else {
                                    C19670511qu.LJFF(viewGroup, UtilityKotlinExtentionsKt.LIZJ(c19665011q1.LIZLLL()));
                                }
                            }
                            if (c19665011q1.LJFF() > 0) {
                                C19670511qu.LJII(UtilityKotlinExtentionsKt.LIZJ(c19665011q1.LJFF()), viewGroup);
                            }
                            if (c19665011q1.LJ() > 0) {
                                C19670511qu.LJI(viewGroup, UtilityKotlinExtentionsKt.LIZJ(c19665011q1.LJ()));
                            }
                            if (c19665011q1.LIZJ() > 0) {
                                C19670511qu.LJ(viewGroup, UtilityKotlinExtentionsKt.LIZJ(c19665011q1.LIZJ()));
                            }
                            iLJ = c19665011q1.LJ();
                            if (c19665011q1.LJFF() <= 0 && c19665011q1.LIZJ() <= 0) {
                                layoutParams2.gravity = 16;
                            }
                            i = i2;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(childWidgets, componentFactory, childStyle);
                        Intrinsics.checkNotNullParameter(childWidgets, "childWidgets");
                        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
                        Intrinsics.checkNotNullParameter(childStyle, "childStyle");
                    }
                };
            }
        });
        c19660911pM.LJI(101, new ColListComponent(c19660911pM));
        c19660911pM.LJI(30, new BottomLoadingComponent());
        c19660911pM.LJI(102, new AbstractC19664411pv<C968490bCW>(c19660911pM) { // from class: X.11qS
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c19660911pM, "col");
                Intrinsics.checkNotNullParameter(c19660911pM, "componentFactory");
            }

            @Override // X.AbstractC19664411pv
            public final DetailPageViewItemProps LJI(JSONObject jSONObject) {
                String strLIZIZ;
                String strLIZJ = "";
                if (jSONObject == null) {
                    strLIZIZ = "";
                } else {
                    strLIZIZ = C19643411mX.LIZIZ(jSONObject);
                    strLIZJ = C19643411mX.LIZJ(jSONObject);
                }
                C968520bCZ c968520bCZ = null;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                if (jSONObject != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    }
                    c968520bCZ = (C968520bCZ) C637502Ty.LJII(C968520bCZ.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                return new DetailPageViewItemProps(strLIZIZ, strLIZJ, c968520bCZ) { // from class: X.0bCW
                    public final String LIZ;
                    public final String LIZIZ;
                    public final C968520bCZ LIZJ;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C968490bCW)) {
                            return false;
                        }
                        C968490bCW c968490bCW = (C968490bCW) obj;
                        return Intrinsics.areEqual(this.LIZ, c968490bCW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968490bCW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968490bCW.LIZJ);
                    }

                    public final int hashCode() {
                        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
                        C968520bCZ c968520bCZ2 = this.LIZJ;
                        return iHashCode + (c968520bCZ2 == null ? 0 : c968520bCZ2.hashCode());
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ColAttrProps(ID=");
                        sb.append(this.LIZ);
                        sb.append(", componentId=");
                        sb.append(this.LIZIZ);
                        sb.append(", attr=");
                        sb.append(this.LIZJ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
                    public final String LIZ() {
                        return this.LIZIZ;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
                    public final String getId() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
                    public final int getType() {
                        if (TextUtils.isEmpty(this.LIZIZ)) {
                            return 102;
                        }
                        return LIZ().hashCode();
                    }

                    @Override // X.InterfaceC19673111rK
                    public final boolean LIZIZ(InterfaceC19673111rK item) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        return Intrinsics.areEqual(item, this);
                    }

                    {
                        Intrinsics.checkNotNullParameter(strLIZIZ, "ID");
                        Intrinsics.checkNotNullParameter(strLIZJ, "componentId");
                        this.LIZ = strLIZIZ;
                        this.LIZIZ = strLIZJ;
                        this.LIZJ = c968520bCZ;
                    }
                };
            }

            @Override // X.AbstractC19664411pv
            public final LayoutWidget<C968490bCW> LJII(final List<? extends PureWidget<DetailPageViewItemProps>> childWidgets, final C19660911pM componentFactory, final C19664911q0 childStyle) {
                Intrinsics.checkNotNullParameter(childWidgets, "childWidgets");
                Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
                Intrinsics.checkNotNullParameter(childStyle, "childStyle");
                return new LayoutWidget<C968490bCW>(childWidgets, componentFactory, childStyle) { // from class: X.11qY
                    public LinearLayout o;
                    public View p;

                    @Override // com.bytedance.ies.sdk.widgets.Widget
                    public final int getLayoutId() {
                        return R.layout.__res_0x7f0d1434;
                    }

                    @Override // com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
                    public final void onMount() {
                        super.onMount();
                    }

                    @Override // com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
                    public final void onUnMount() {
                        super.onUnMount();
                    }

                    @Override // com.bytedance.ies.sdk.widgets.Widget
                    public final View getLayoutView() {
                        if (this.p == null) {
                            Context context = this.context;
                            Intrinsics.checkNotNullExpressionValue(context, "context");
                            this.p = C823010WAe.LIZ(context, R.layout.__res_0x7f0d1434);
                        }
                        return this.p;
                    }

                    @Override // com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget, X.InterfaceC19672311rC
                    public final /* bridge */ /* synthetic */ void J4(InterfaceC673990QPa interfaceC673990QPa) {
                        J4((C19665511q6) interfaceC673990QPa);
                    }

                    @Override // com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget
                    /* renamed from: Ch */
                    public final void J4(C19665511q6<C968490bCW> props) {
                        Intrinsics.checkNotNullParameter(props, "props");
                        super.J4(props);
                    }

                    @Override // com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget
                    public final void Ah(List<? extends FrameLayout> itemContainers) {
                        Intrinsics.checkNotNullParameter(itemContainers, "itemContainers");
                        this.o = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.n___res_0x7f0a5fcd);
                        for (FrameLayout frameLayout : itemContainers) {
                            LinearLayout linearLayout = this.o;
                            if (linearLayout != null) {
                                linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(-1, -2));
                            }
                        }
                    }

                    @Override // com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget
                    public final void Bh(List<? extends FrameLayout> itemContainers, List<C19665011q1> layoutProps) {
                        float fLJI;
                        int iLIZJ;
                        Intrinsics.checkNotNullParameter(itemContainers, "itemContainers");
                        Intrinsics.checkNotNullParameter(layoutProps, "layoutProps");
                        int iLIZJ2 = -1;
                        int i = 0;
                        for (Object obj : layoutProps) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            C19665011q1 c19665011q1 = (C19665011q1) obj;
                            View view = (View) ((ArrayList) itemContainers).get(i);
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                            if (c19665011q1.LJI() > 0.0f) {
                                fLJI = c19665011q1.LJI();
                            } else {
                                fLJI = 0.0f;
                            }
                            layoutParams2.weight = fLJI;
                            if (fLJI > 0.0f) {
                                view.getLayoutParams().height = 0;
                            }
                            if (c19665011q1.LJFF() > 0) {
                                if (iLIZJ2 > 0) {
                                    if (iLIZJ2 >= c19665011q1.LJFF()) {
                                        iLIZJ = 0;
                                    } else {
                                        iLIZJ = UtilityKotlinExtentionsKt.LIZJ(c19665011q1.LJFF() - iLIZJ2);
                                    }
                                    C19670511qu.LJII(iLIZJ, view);
                                } else {
                                    C19670511qu.LJII(UtilityKotlinExtentionsKt.LIZJ(c19665011q1.LJFF()), view);
                                }
                            }
                            if (c19665011q1.LIZJ() > 0) {
                                C19670511qu.LJ(view, UtilityKotlinExtentionsKt.LIZJ(c19665011q1.LIZJ()));
                            }
                            if (c19665011q1.LIZLLL() > 0) {
                                C19670511qu.LJFF(view, UtilityKotlinExtentionsKt.LIZJ(c19665011q1.LIZLLL()));
                            }
                            if (c19665011q1.LJ() > 0) {
                                C19670511qu.LJI(view, UtilityKotlinExtentionsKt.LIZJ(c19665011q1.LJ()));
                            }
                            iLIZJ2 = c19665011q1.LIZJ();
                            if (c19665011q1.LIZLLL() <= 0 && c19665011q1.LJ() <= 0) {
                                layoutParams2.gravity = 16;
                            }
                            i = i2;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(childWidgets, componentFactory, childStyle);
                        Intrinsics.checkNotNullParameter(childWidgets, "childWidgets");
                        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
                        Intrinsics.checkNotNullParameter(childStyle, "childStyle");
                    }
                };
            }
        });
        c19660911pM.LJI(103, new AbstractC19664411pv<C968500bCX>(c19660911pM) { // from class: X.11qT
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c19660911pM, "col_v5");
                Intrinsics.checkNotNullParameter(c19660911pM, "componentFactory");
            }

            @Override // X.AbstractC19664411pv
            public final DetailPageViewItemProps LJI(JSONObject jSONObject) {
                String strLIZIZ;
                String strLIZJ = "";
                if (jSONObject == null) {
                    strLIZIZ = "";
                } else {
                    strLIZIZ = C19643411mX.LIZIZ(jSONObject);
                    strLIZJ = C19643411mX.LIZJ(jSONObject);
                }
                C968530bCa c968530bCa = null;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                if (jSONObject != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    }
                    c968530bCa = (C968530bCa) C637502Ty.LJII(C968530bCa.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                return new DetailPageViewItemProps(strLIZIZ, strLIZJ, c968530bCa) { // from class: X.0bCX
                    public final String LIZ;
                    public final String LIZIZ;
                    public final C968530bCa LIZJ;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C968500bCX)) {
                            return false;
                        }
                        C968500bCX c968500bCX = (C968500bCX) obj;
                        return Intrinsics.areEqual(this.LIZ, c968500bCX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968500bCX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968500bCX.LIZJ);
                    }

                    public final int hashCode() {
                        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
                        C968530bCa c968530bCa2 = this.LIZJ;
                        return iHashCode + (c968530bCa2 == null ? 0 : c968530bCa2.hashCode());
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ColAttrPropsV5(ID=");
                        sb.append(this.LIZ);
                        sb.append(", componentId=");
                        sb.append(this.LIZIZ);
                        sb.append(", attr=");
                        sb.append(this.LIZJ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
                    public final String LIZ() {
                        return this.LIZIZ;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
                    public final String getId() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
                    public final int getType() {
                        if (TextUtils.isEmpty(this.LIZIZ)) {
                            return 103;
                        }
                        return LIZ().hashCode();
                    }

                    @Override // X.InterfaceC19673111rK
                    public final boolean LIZIZ(InterfaceC19673111rK item) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        return Intrinsics.areEqual(item, this);
                    }

                    {
                        Intrinsics.checkNotNullParameter(strLIZIZ, "ID");
                        Intrinsics.checkNotNullParameter(strLIZJ, "componentId");
                        this.LIZ = strLIZIZ;
                        this.LIZIZ = strLIZJ;
                        this.LIZJ = c968530bCa;
                    }
                };
            }

            @Override // X.AbstractC19664411pv
            public final LayoutWidget<C968500bCX> LJII(final List<? extends PureWidget<DetailPageViewItemProps>> childWidgets, final C19660911pM componentFactory, final C19664911q0 childStyle) {
                Intrinsics.checkNotNullParameter(childWidgets, "childWidgets");
                Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
                Intrinsics.checkNotNullParameter(childStyle, "childStyle");
                return new LayoutWidget<C968500bCX>(childWidgets, componentFactory, childStyle) { // from class: X.11qa
                    public LinearLayout o;
                    public View p;

                    @Override // com.bytedance.ies.sdk.widgets.Widget
                    public final int getLayoutId() {
                        return R.layout.__res_0x7f0d1434;
                    }

                    @Override // com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
                    public final void onMount() {
                        super.onMount();
                    }

                    @Override // com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
                    public final void onUnMount() {
                        super.onUnMount();
                    }

                    @Override // com.bytedance.ies.sdk.widgets.Widget
                    public final View getLayoutView() {
                        if (this.p == null) {
                            Context context = this.context;
                            Intrinsics.checkNotNullExpressionValue(context, "context");
                            this.p = C823010WAe.LIZ(context, R.layout.__res_0x7f0d1434);
                        }
                        return this.p;
                    }

                    @Override // com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget, X.InterfaceC19672311rC
                    public final /* bridge */ /* synthetic */ void J4(InterfaceC673990QPa interfaceC673990QPa) {
                        J4((C19665511q6) interfaceC673990QPa);
                    }

                    @Override // com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget
                    /* renamed from: Ch */
                    public final void J4(C19665511q6<C968500bCX> props) {
                        Intrinsics.checkNotNullParameter(props, "props");
                        super.J4(props);
                    }

                    @Override // com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget
                    public final void Ah(List<? extends FrameLayout> itemContainers) {
                        Intrinsics.checkNotNullParameter(itemContainers, "itemContainers");
                        this.o = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.n___res_0x7f0a5fcd);
                        for (FrameLayout frameLayout : itemContainers) {
                            LinearLayout linearLayout = this.o;
                            if (linearLayout != null) {
                                linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(-1, -2));
                            }
                        }
                    }

                    @Override // com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget
                    public final void Bh(List<? extends FrameLayout> itemContainers, List<C19665011q1> layoutProps) {
                        float fLJI;
                        Intrinsics.checkNotNullParameter(itemContainers, "itemContainers");
                        Intrinsics.checkNotNullParameter(layoutProps, "layoutProps");
                        int i = 0;
                        for (Object obj : layoutProps) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            C19665011q1 c19665011q1 = (C19665011q1) obj;
                            View view = (View) ((ArrayList) itemContainers).get(i);
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                            if (c19665011q1.LJI() > 0.0f) {
                                fLJI = c19665011q1.LJI();
                            } else {
                                fLJI = 0.0f;
                            }
                            layoutParams2.weight = fLJI;
                            if (fLJI > 0.0f) {
                                view.getLayoutParams().height = 0;
                            }
                            if (c19665011q1.LJFF() != 0) {
                                C19670511qu.LJII(UtilityKotlinExtentionsKt.LIZJ(c19665011q1.LJFF()), view);
                            }
                            if (c19665011q1.LIZJ() != 0) {
                                C19670511qu.LJ(view, UtilityKotlinExtentionsKt.LIZJ(c19665011q1.LIZJ()));
                            }
                            if (c19665011q1.LIZLLL() != 0) {
                                C19670511qu.LJFF(view, UtilityKotlinExtentionsKt.LIZJ(c19665011q1.LIZLLL()));
                            }
                            if (c19665011q1.LJ() != 0) {
                                C19670511qu.LJI(view, UtilityKotlinExtentionsKt.LIZJ(c19665011q1.LJ()));
                            }
                            i = i2;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(childWidgets, componentFactory, childStyle);
                        Intrinsics.checkNotNullParameter(childWidgets, "childWidgets");
                        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
                        Intrinsics.checkNotNullParameter(childStyle, "childStyle");
                    }
                };
            }
        });
        c19660911pM.LJI(37, new BetaApplySignUpButtonComponent());
        c19660911pM.LJI(38, new TitleBetaApplySignUpButtonComponent());
        c19660911pM.LJI(39, new BetaApplyDownloadButtonComponent());
        c19660911pM.LJI(40, new TitleBetaApplyDownloadButtonComponent());
        c19660911pM.LJI(32, new NavBarComponent(c19660911pM));
        c19660911pM.LJI(51, new NavTabComponentV4(c19660911pM));
        c19660911pM.LJ.put("lynx_card", C19654211oH.class);
        c19660911pM.LJ.put("row", C19667911qU.class);
        c19660911pM.LJ.put("col", C19667711qS.class);
        c19660911pM.LJ.put("col_v5", C19667811qT.class);
        c19660911pM.LJI(48, new NewReserveComponent());
        c19660911pM.LJI(47, new NewBuyComponent());
        c19660911pM.LJI(45, new NewMiniGameComponent());
        c19660911pM.LJI(46, new NewCommentComponent());
        c19660911pM.LJI(43, new NewBetaDownloadComponent());
        c19660911pM.LJI(49, new NewDownloadComponent());
        c19660911pM.LJI(44, new NewCloudPlayComponent());
        c19660911pM.LJI(50, new NewBetaSignUpComponent());
        c19660911pM.LJI(55, new FloatingWindowComponent());
        c19660911pM.LJI(52, new TeamPlayEntranceLayerComponent());
        c19660911pM.LJI(53, new MapPlayEntranceLayerComponent());
        c19660911pM.LJI(54, new InteractionPlayEntranceComponent());
        this.mComponentFactory = c19660911pM;
        this.audienceGameRootPage$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(54));
        this.landScapeHideNavigation$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(55));
        this.currentOrientation = -1;
    }

    public final void setHasDialogInHalfScreenState(boolean z) {
        this.hasDialogInHalfScreenState = z;
    }

    private final void updateConfiguration(Configuration configuration) {
        if (configuration == null) {
            return;
        }
        this.currentOrientation = configuration.orientation;
        this.screenWidthDp = configuration.screenWidthDp;
        this.screenHeightDp = configuration.screenHeightDp;
    }

    public final void setIsInPreviewExp(int i) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putInt("is_in_preview_exp", i);
        }
    }

    private final boolean isConfigurationChange(Configuration configuration) {
        if (configuration == null || configuration.orientation != this.currentOrientation || configuration.screenWidthDp != this.screenWidthDp || configuration.screenHeightDp != this.screenHeightDp) {
            return true;
        }
        return false;
    }

    public final Map<String, String> getTrackAttr(boolean z) {
        String str;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_fullscreen", str));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBundle("arguments", getArguments());
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        InterfaceC19661911pW interfaceC19661911pW = this.pageAccessoryProcessor;
        if (interfaceC19661911pW != null) {
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.behavior;
            boolean z2 = false;
            if (bottomSheetBehavior != null && 3 == bottomSheetBehavior.getState()) {
                z2 = true;
            }
            interfaceC19661911pW.onResume(z2);
        }
    }

    private final void waitViewAddInViewTree(final View view) {
        String strLIZIZ;
        Bundle arguments = getArguments();
        if (arguments != null) {
            strLIZIZ = C19622311j8.LIZIZ(arguments, "is_fullscreen");
        } else {
            strLIZIZ = null;
        }
        final boolean zAreEqual = Intrinsics.areEqual(strLIZIZ, ProfileManager.VERSION);
        if (!view.isAttachedToWindow() && view.getParent() == null) {
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.11pc
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.a.initTrackView(view);
                    if (zAreEqual) {
                        AudienceGamePromoteDialogV2 audienceGamePromoteDialogV2 = this.a;
                        audienceGamePromoteDialogV2.sendFullscreenEvent(audienceGamePromoteDialogV2.trackView);
                    }
                }
            });
            return;
        }
        initTrackView(view);
        if (!zAreEqual) {
            return;
        }
        sendFullscreenEvent(this.trackView);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        if (C19662011pX.LIZ() && (window = dialogOnCreateDialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setTag("not_adapt");
        }
        getMGameDetailStrategy().LIZIZ(dialogOnCreateDialog);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.11pa
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                if (dialogInterface != null) {
                    this.a.initBottomSheet((BottomSheetDialog) dialogInterface);
                }
            }
        });
        return dialogOnCreateDialog;
    }

    public final void onDialogHoverStateChange(int i) {
        int iLJII = 0;
        switch (i) {
            case 1:
            case 3:
                iLJII = (int) C19545111Sc.LIZ();
                break;
            case 2:
            case 6:
                iLJII = C826900WPd.LJII();
                break;
        }
        HostProxy.getHostService().getLiveService().fullDialogHoverStateChange(i, iLJII, hashCode());
    }

    public final void sendFullscreenEvent(View view) {
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJJIFFI(view, "dygame_result_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("product_type", "promote_detail_fullscreen"), TuplesKt.to("attr", C1753206n1.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("full_reason", Integer.valueOf(this.hasDialogInHalfScreenState ? 1 : 0)))))));
    }

    private final void initPageAccessoryProcessor(Dialog dialog) {
        if (dialog == null) {
            return;
        }
        View rootView = this.trackView;
        FrameLayout frameLayout = null;
        if (!(rootView instanceof FrameLayout)) {
            View view = getView();
            if (view != null) {
                rootView = view.getRootView();
            } else {
                rootView = null;
            }
        }
        if (getMGameDetailStrategy().LIZIZ.LJI().LIZ != ShowType.FLOAT) {
            if (rootView instanceof FrameLayout) {
                frameLayout = (FrameLayout) rootView;
            }
            this.pageAccessoryProcessor = new PageVideoAndLiveProcessor(this, frameLayout, getArguments(), true, true);
        }
        dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.11pZ
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i != 4 || (keyEvent != null && keyEvent.getRepeatCount() > 0)) {
                    return false;
                }
                this.a.dismissAllowingStateLoss();
                return true;
            }
        });
        View viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 88));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    private final void whiteBoxSceneChange(boolean z) {
        String strLIZIZ;
        Bundle arguments = getArguments();
        if (arguments == null || (strLIZIZ = C19622311j8.LIZIZ(arguments, "promote_scene")) == null) {
            strLIZIZ = "0";
        }
        if (Intrinsics.areEqual(strLIZIZ, "0")) {
            return;
        }
        switch (strLIZIZ.hashCode()) {
            case 48:
                strLIZIZ.equals("0");
                break;
            case 49:
                if (!strLIZIZ.equals(ProfileManager.VERSION)) {
                }
                break;
            case 50:
                if (!strLIZIZ.equals("2")) {
                }
                break;
            case 51:
                if (!strLIZIZ.equals("3")) {
                }
                break;
        }
        if (z) {
            Lazy<GamecpWhiteBoxTester> lazy = GamecpWhiteBoxTester.LIZIZ;
            C19601211fj.LIZ().getClass();
        } else {
            Lazy<GamecpWhiteBoxTester> lazy2 = GamecpWhiteBoxTester.LIZIZ;
            C19601211fj.LIZ().getClass();
        }
    }

    private final void adapterFoldFloatTypeIfNeed(FrameLayout frameLayout) {
        ViewGroup viewGroup;
        if (getMGameDetailStrategy().LIZIZ.LJI().LIZ == ShowType.NORMAL) {
            return;
        }
        ViewParent parent = frameLayout.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            FrameLayout frameLayout2 = new FrameLayout(frameLayout.getContext());
            frameLayout2.setFitsSystemWindows(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, frameLayout.getLayoutParams());
            viewGroup.addView(frameLayout2);
            View view = new View(frameLayout.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 87));
            frameLayout2.addView(view);
            C19661111pO c19661111pOLJI = getMGameDetailStrategy().LIZIZ.LJI();
            RoundRectLayoutV2 roundRectLayoutV2 = new RoundRectLayoutV2(frameLayout.getContext(), null);
            roundRectLayoutV2.LIZ(c19661111pOLJI.LIZLLL, c19661111pOLJI.LJFF, c19661111pOLJI.LJ, c19661111pOLJI.LJI);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(c19661111pOLJI.LIZIZ, c19661111pOLJI.LIZJ);
            layoutParams.gravity = c19661111pOLJI.LJIIJJI;
            layoutParams.leftMargin = c19661111pOLJI.LJII;
            layoutParams.topMargin = c19661111pOLJI.LJIIIIZZ;
            layoutParams.rightMargin = c19661111pOLJI.LJIIIZ;
            layoutParams.bottomMargin = c19661111pOLJI.LJIIJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundRectLayoutV2, layoutParams);
            frameLayout2.addView(roundRectLayoutV2);
            UtilsKt.LIZJ(frameLayout);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
            roundRectLayoutV2.addView(frameLayout);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initBottomSheet(com.google.android.material.bottomsheet.BottomSheetDialog r18) {
        /*
            r17 = this;
            r8 = r17
            boolean r0 = r8.hasInitBottomSheet
            if (r0 == 0) goto L7
            return
        L7:
            r14 = 1
            r8.hasInitBottomSheet = r14
            r0 = 2131370403(0x7f0a21a3, float:1.8360812E38)
            r7 = r18
            android.view.View r12 = r7.findViewById(r0)
            android.widget.FrameLayout r12 = (android.widget.FrameLayout) r12
            if (r12 == 0) goto Lcb
            X.11pN r0 = r8.getMGameDetailStrategy()
            X.11pd r10 = r0.LIZJ(r12)
            r8.initBottomContainer(r12, r10)
            android.view.ViewGroup$LayoutParams r0 = r10.LIZLLL
            if (r0 != 0) goto L2a
            android.view.ViewGroup$LayoutParams r0 = r12.getLayoutParams()
        L2a:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r12, r0)
            kotlin.jvm.internal.Ref$BooleanRef r6 = new kotlin.jvm.internal.Ref$BooleanRef
            r6.<init>()
            int r11 = r10.LIZ
            boolean r2 = r10.LIZJ
            android.os.Bundle r1 = r8.getArguments()
            r13 = 0
            if (r1 == 0) goto Le9
            java.lang.String r0 = "is_fullscreen"
            java.lang.String r1 = X.C19622311j8.LIZIZ(r1, r0)
        L43:
            java.lang.String r0 = "1"
            boolean r16 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            boolean r15 = X.C835770Wjk.LIZ()
            r9 = 0
            r5 = 3
            if (r16 != 0) goto Le0
            X.11pN r0 = r8.getMGameDetailStrategy()
            X.11pz r0 = r0.LIZIZ
            X.11pO r0 = r0.LJI()
            com.bytedance.android.gamecp.base.gamedetail.ShowType r1 = r0.LIZ
            com.bytedance.android.gamecp.base.gamedetail.ShowType r0 = com.bytedance.android.gamecp.base.gamedetail.ShowType.FLOAT
            if (r1 == r0) goto Le0
            r8.onDialogHoverStateChange(r14)
            r4 = 4
        L65:
            kotlin.jvm.internal.Ref$BooleanRef r3 = new kotlin.jvm.internal.Ref$BooleanRef
            r3.<init>()
            r3.element = r14
            X.11pN r0 = r8.getMGameDetailStrategy()
            X.11pz r0 = r0.LIZIZ
            X.11pO r0 = r0.LJI()
            com.bytedance.android.gamecp.base.gamedetail.ShowType r1 = r0.LIZ
            com.bytedance.android.gamecp.base.gamedetail.ShowType r0 = com.bytedance.android.gamecp.base.gamedetail.ShowType.FLOAT
            if (r1 != r0) goto L81
            int r11 = r10.LIZ
            r3.element = r9
            r2 = 0
        L81:
            if (r16 == 0) goto Lde
            android.os.Bundle r1 = r8.getArguments()
            if (r1 == 0) goto L8f
            java.lang.String r0 = "can_halfscreen"
            java.lang.String r13 = X.C19622311j8.LIZIZ(r1, r0)
        L8f:
            java.lang.String r0 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)
            if (r0 == 0) goto Lde
            if (r15 == 0) goto Lda
            X.C826900WPd.LJII()
            X.C0WTU.LIZLLL()
        L9f:
            r3.element = r9
        La1:
            com.google.android.material.bottomsheet.BottomSheetBehavior r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.from(r12)
            r2.setPeekHeight(r11)
            r2.setHideable(r9)
            if (r4 != r5) goto Lb0
            r2.setState(r4)
        Lb0:
            android.app.Dialog r0 = r8.getDialog()
            if (r0 == 0) goto Lc1
            android.view.Window r1 = r0.getWindow()
            if (r1 == 0) goto Lc1
            int r0 = r10.LIZIZ
            r1.setGravity(r0)
        Lc1:
            X.11pV r0 = new X.11pV
            r0.<init>()
            r2.setBottomSheetCallback(r0)
            r8.behavior = r2
        Lcb:
            r0 = 2131399045(0x7f0a9185, float:1.8418904E38)
            android.view.View r1 = r7.findViewById(r0)
            if (r1 == 0) goto Ld9
            X.11pf r0 = new android.view.View.OnTouchListener() { // from class: X.11pf
                static {
                    /*
                        X.11pf r0 = new X.11pf
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.11pf) X.11pf.a X.11pf
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnTouchListenerC19662811pf.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnTouchListenerC19662811pf.<init>():void");
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(android.view.View r2, android.view.MotionEvent r3) {
                    /*
                        r1 = this;
                        r2.performClick()
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnTouchListenerC19662811pf.onTouch(android.view.View, android.view.MotionEvent):boolean");
                }
            }
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(r1, r0)
        Ld9:
            return
        Lda:
            X.C826900WPd.LJII()
            goto L9f
        Lde:
            r9 = r2
            goto La1
        Le0:
            r6.element = r14
            r0 = 6
            r8.onDialogHoverStateChange(r0)
            r4 = 3
            goto L65
        Le9:
            r1 = r13
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.AudienceGamePromoteDialogV2.initBottomSheet(com.google.android.material.bottomsheet.BottomSheetDialog):void");
    }

    public final void initTrackView(View view) {
        GameDetailPageRequestEffect gameDetailPageRequestEffect;
        ViewParent parent;
        View viewFindViewById = null;
        try {
            Dialog dialog = getDialog();
            if (dialog != null) {
                viewFindViewById = dialog.findViewById(R.id.ehu);
            }
            this.trackView = viewFindViewById;
            if (viewFindViewById != null && (parent = viewFindViewById.getParent()) != null && getContext() != null && (parent instanceof CoordinatorLayout) && ((CoordinatorLayout) parent).getParent() != null && (((CoordinatorLayout) parent).getParent() instanceof FrameLayout)) {
                ViewParent parent2 = parent.getParent();
                Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.widget.FrameLayout");
                this.trackView = (FrameLayout) parent2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.aud28", "intrav", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            GameCPLogger.LIZIZ("AudienceGameOrderDialog", message);
        }
        if (this.trackView == null) {
            this.trackView = view.getRootView();
        }
        if (this.trackView == null) {
            this.trackView = view;
        }
        WidgetEffect widgetEffect = this.gameDetailPageRequestEffect;
        if ((widgetEffect instanceof GameDetailPageRequestEffect) && (gameDetailPageRequestEffect = (GameDetailPageRequestEffect) widgetEffect) != null) {
            gameDetailPageRequestEffect.i = this.trackView;
            gameDetailPageRequestEffect.j = this;
            gameDetailPageRequestEffect.LJIIJ();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        try {
            if (C19643211mV.LIZIZ(getContext()) && isConfigurationChange(newConfig)) {
                dismiss();
                GamePromoteDetailDialogManager gamePromoteDetailDialogManager = GamePromoteDetailDialogManager.LIZ;
                gamePromoteDetailDialogManager.getClass();
                boolean z = false;
                GamePromoteDetailDialogManager.LIZIZ(false);
                if (((C19619511ig) C19673711rQ.LJ(this, C19634211l3.LIZIZ)).LJIIJ == 1) {
                    return;
                }
                if (newConfig.orientation == this.currentOrientation && (newConfig.screenWidthDp != this.screenWidthDp || newConfig.screenHeightDp != this.screenHeightDp)) {
                    return;
                }
                updateConfiguration(newConfig);
                Bundle arguments = getArguments();
                if (arguments != null) {
                    Integer numLIZ = C19622311j8.LIZ(null, "game_stage", arguments);
                    int i = C19663511pm.LJIIIIZZ;
                    if (numLIZ != null && numLIZ.intValue() == i) {
                        z = true;
                    }
                }
                Context context = getContext();
                Bundle arguments2 = getArguments();
                gamePromoteDetailDialogManager.getClass();
                GamePromoteDetailDialogManager.LIZLLL(context, arguments2, z);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.aud28", "ocon22cha1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String strLIZIZ;
        Room roomLIZJ;
        Integer numLIZ;
        super.onCreate(bundle);
        updateConfiguration(C826900WPd.LJI().getConfiguration());
        if (bundle != null) {
            setArguments(bundle.getBundle("arguments"));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreate restore savedInstanceState = ");
            sb.append(getArguments());
            GameCPLogger.LIZJ("AudienceGameOrderDialog", StringBuilderCache.release(sb));
            Bundle arguments = getArguments();
            if ((arguments == null || (numLIZ = C19622311j8.LIZ(null, "promote_scene", arguments)) == null || numLIZ.intValue() == 0) && ((roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ()) == null || roomLIZJ.getId() == 0)) {
                dismiss();
                return;
            }
        }
        AbstractC19661011pN mGameDetailStrategy = getMGameDetailStrategy();
        getDialog();
        mGameDetailStrategy.LIZIZ.getClass();
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (strLIZIZ = C19622311j8.LIZIZ(arguments2, "status_bar_mode")) == null) {
            strLIZIZ = "0";
        }
        getMGameDetailStrategy().LIZ(this, strLIZIZ);
        FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
        FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), getFmpTrackId(), "ui_begin", "ui_duration", false);
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null) {
            interfaceC19606011gV.onDetailPageCreate();
        }
    }

    private final void showMainPage(C19619511ig c19619511ig) {
        Window window;
        String str = c19619511ig.LIZ;
        String str2 = c19619511ig.LJJIJ;
        if (str != null && Intrinsics.areEqual(str, C1884310z1e.LIZ) && str2 != null) {
            FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
            FMPMonitorTracker.LIZ(fMPMonitorTracker, str2, "preload_icon", C1884310z1e.LIZLLL, true, 16);
            FMPMonitorTracker.LIZ(fMPMonitorTracker, str2, "preload_intro", C1884310z1e.LJ, true, 16);
            FMPMonitorTracker.LIZ(fMPMonitorTracker, str2, "preload_intro_count", C1884310z1e.LJFF, true, 16);
        }
        this.gameStage = c19619511ig.LJIJ.getType();
        boolean zAreEqual = Intrinsics.areEqual(c19619511ig.LJJ, ProfileManager.VERSION);
        boolean zAreEqual2 = Intrinsics.areEqual(c19619511ig.LJJI, ProfileManager.VERSION);
        InterfaceC19660811pL interfaceC19660811pL = (InterfaceC19660811pL) C646030PFm.LIZ(InterfaceC19660811pL.class);
        if (interfaceC19660811pL != null) {
            interfaceC19660811pL.bindState(this);
        }
        PageBuilder pageBuilder = new PageBuilder();
        PageBuilder.LJ(pageBuilder, getAudienceGameRootPage());
        C19674411rX<C19661311pQ> state = C2422409Ul.LIZ();
        C19661311pQ c19661311pQ = new C19661311pQ(0);
        Function2<C19661311pQ, InterfaceC19618211iT, C19661311pQ> function2 = AudienceGameRootReduerKt.LIZIZ;
        Intrinsics.checkNotNullParameter(state, "state");
        pageBuilder.LIZ = state;
        pageBuilder.LIZIZ = c19661311pQ;
        pageBuilder.LIZJ = function2;
        C19634211l3 constant = C19634211l3.LIZIZ;
        Intrinsics.checkNotNullParameter(constant, "constant");
        pageBuilder.LIZLLL = constant;
        pageBuilder.LJ = c19619511ig;
        pageBuilder.LIZ(this.mComponentFactory);
        AbstractC19661011pN mGameDetailStrategy = getMGameDetailStrategy();
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        Dialog dialog = getDialog();
        Window window2 = null;
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        pageBuilder.LJI(mGameDetailStrategy.LIZLLL(context, window, zAreEqual, zAreEqual2));
        WidgetEffect gameDetailPageRequestEffect = this.gameDetailPageRequestEffect;
        if (gameDetailPageRequestEffect == null) {
            gameDetailPageRequestEffect = new GameDetailPageRequestEffect(C19673711rQ.LIZLLL(this), getArguments(), this.mGameDetailRequest, this);
        }
        pageBuilder.LIZJ(gameDetailPageRequestEffect);
        pageBuilder.LIZJ(new C19622611jB(getContext(), c19619511ig.LJJIJ, C19673711rQ.LIZLLL(this)));
        Store storeLIZLLL = C19673711rQ.LIZLLL(this);
        String str3 = c19619511ig.LJJIJ;
        if (str3 == null) {
            str3 = "";
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            window2 = dialog2.getWindow();
        }
        pageBuilder.LIZJ(new C19671711r6(storeLIZLLL, str3, window2));
        final Store storeLIZLLL2 = C19673711rQ.LIZLLL(this);
        pageBuilder.LIZJ(new WidgetEffect(storeLIZLLL2) { // from class: X.11iU
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(storeLIZLLL2);
                Intrinsics.checkNotNullParameter(storeLIZLLL2, "store");
            }

            @Override // X.InterfaceC19675411rh
            public final void LIZ(InterfaceC19618211iT action) {
                String str4;
                String str5;
                Intrinsics.checkNotNullParameter(action, "action");
                if (Intrinsics.areEqual(action, C19620211in.LIZ)) {
                    DisasterRecoveryManager.LJII.incrementAndGet();
                    return;
                }
                if (Intrinsics.areEqual(action, C19620511iq.LIZ)) {
                    C19619511ig c19619511ig2 = (C19619511ig) useConstant(C19634211l3.LIZIZ);
                    if (c19619511ig2.LJIIJ == 0) {
                        str5 = c19619511ig2.LJ;
                    } else {
                        str5 = c19619511ig2.LJIIL;
                    }
                    boolean z = C19597111f4.LIZ;
                    String str6 = c19619511ig2.LIZ;
                    if (!C19597111f4.LIZ || str5 == null || str5.length() == 0 || str6 == null || str6.length() == 0) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str5);
                    sb.append('_');
                    sb.append(str6);
                    C19597611f9 c19597611f9LIZIZ = C19597111f4.LIZIZ(StringBuilderCache.release(sb));
                    c19597611f9LIZIZ.LJIIJ = true;
                    c19597611f9LIZIZ.LJIIJJI = SystemClock.elapsedRealtime();
                    return;
                }
                if (Intrinsics.areEqual(action, C19620411ip.LIZ)) {
                    C19619511ig c19619511ig3 = (C19619511ig) useConstant(C19634211l3.LIZIZ);
                    if (c19619511ig3.LJIIJ == 0) {
                        str4 = c19619511ig3.LJ;
                    } else {
                        str4 = c19619511ig3.LJIIL;
                    }
                    boolean z2 = C19597111f4.LIZ;
                    String str7 = c19619511ig3.LIZ;
                    if (!C19597111f4.LIZ || str4 == null || str4.length() == 0 || str7 == null || str7.length() == 0) {
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str4);
                    sb2.append('_');
                    sb2.append(str7);
                    C19597611f9 c19597611f9LIZIZ2 = C19597111f4.LIZIZ(StringBuilderCache.release(sb2));
                    c19597611f9LIZIZ2.LJIIJ = false;
                    if (c19597611f9LIZIZ2.LIZ == 0 || c19597611f9LIZIZ2.LJIIJJI == 0) {
                        return;
                    }
                    c19597611f9LIZIZ2.LJIIL += SystemClock.elapsedRealtime() - c19597611f9LIZIZ2.LJIIJJI;
                    c19597611f9LIZIZ2.LJIIJJI = 0L;
                    return;
                }
                if (!Intrinsics.areEqual(action, C19620311io.LIZ)) {
                    return;
                }
                DisasterRecoveryManager.LJII.decrementAndGet();
            }
        });
        pageBuilder.LIZJ(new C19676111ro(C19673711rQ.LIZLLL(this), getArguments()));
        pageBuilder.LJFF(this);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Disposable disposable;
        boolean z;
        Bundle arguments;
        String strLIZIZ;
        InterfaceC19606011gV interfaceC19606011gV;
        Integer numLIZ;
        Integer numLIZ2;
        InterfaceC19660811pL interfaceC19660811pL;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        try {
            FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
            boolean z2 = false;
            FMPMonitorTracker.LIZJ(getFmpTrackId(), false);
            InterfaceC19661911pW interfaceC19661911pW = this.pageAccessoryProcessor;
            if (interfaceC19661911pW != null) {
                BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.behavior;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.getState();
                }
                interfaceC19661911pW.onDismiss();
            }
            Disposable disposable2 = this.liveEndDispose;
            if ((disposable2 == null || !disposable2.isDisposed()) && (disposable = this.liveEndDispose) != null) {
                disposable.dispose();
            }
            getMGameDetailStrategy().LJ(getDialog());
            C19600411fb.LIZIZ();
            C19634211l3 c19634211l3 = C19634211l3.LIZIZ;
            String str = ((C19619511ig) C19673711rQ.LJ(this, c19634211l3)).LIZ;
            if (str != null && (interfaceC19660811pL = (InterfaceC19660811pL) C646030PFm.LIZ(InterfaceC19660811pL.class)) != null) {
                interfaceC19660811pL.clearStrategyMonitor(str);
            }
            whiteBoxSceneChange(false);
            C19619511ig c19619511ig = (C19619511ig) C19673711rQ.LJ(this, c19634211l3);
            if (c19619511ig.LJIIJ == 0) {
                if (HostProxy.getHostService().getLiveService().isLivePlayerClientMute()) {
                    HostProxy.getHostService().getLiveService().unMuteLivePlayerClient();
                }
                InterfaceC19606011gV interfaceC19606011gV2 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                if (interfaceC19606011gV2 != null) {
                    interfaceC19606011gV2.setGameDetailDismissed(true);
                }
            }
            Context context = getContext();
            String str2 = c19619511ig.LIZ;
            if (!GameDetailLynxConfigProvider.LIZ()) {
                GameDetailHybridCardPool.LIZ(context, str2);
            }
            C19681511sg c19681511sgLJ = ((C19626811jr) C19673711rQ.LJ(this, C19634111l2.LIZIZ)).LJ();
            if (c19681511sgLJ != null) {
                UtilityKotlinExtentionsKt.LJI(500L, false, false, new ALambdaS870S0100000_39(c19681511sgLJ, 68));
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null && (numLIZ2 = C19622311j8.LIZ(0, "is_livecell_report", arguments2)) != null && numLIZ2.intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            Bundle arguments3 = getArguments();
            if (arguments3 != null && (numLIZ = C19622311j8.LIZ(0, "is_in_preview_exp", arguments3)) != null && numLIZ.intValue() == 1) {
                z2 = true;
            }
            Unit unit = null;
            if (z && z2 && (arguments = getArguments()) != null && (strLIZIZ = C19622311j8.LIZIZ(arguments, "room_id")) != null && (interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class)) != null) {
                interfaceC19606011gV.excExitRoomActionBySetting(strLIZIZ);
            }
            String str3 = c19619511ig.LJIIL;
            if (str3 != null) {
                InterfaceC1674890tZs.LIZ.getClass();
                C1674880tZr.LIZIZ.remove(str3);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.aud28", "odis", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (C0WPQ.LIZJ("AudienceGameOrderDialog")) {
            FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
            FMPMonitorTracker.LIZJ(getFmpTrackId(), true);
            return;
        }
        super.show(manager, str);
        C19600411fb.LIZ();
        this.mGameDetailRequest = C19632511km.LIZIZ(getArguments());
        String str2 = lastShowFmpTrackId;
        if (str2 != null) {
            FMPMonitorTracker fMPMonitorTracker2 = FMPMonitorTracker.LIZ;
            FMPMonitorTracker.LIZJ(str2, true);
        }
        lastShowFmpTrackId = getFmpTrackId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initBottomContainer(FrameLayout frameLayout, C19662611pd c19662611pd) {
        ViewParent parent;
        if (this.bottomContainerWidget == null && (parent = frameLayout.getParent()) != 0 && getContext() != null && (parent instanceof CoordinatorLayout)) {
            View view = (View) parent;
            if (view.getParent() != null && (view.getParent() instanceof FrameLayout) && 1 != 0) {
                ViewParent parent2 = parent.getParent();
                Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.widget.FrameLayout");
                FrameLayout frameLayout2 = (FrameLayout) parent2;
                adapterFoldFloatTypeIfNeed(frameLayout2);
                C19660911pM c19660911pM = this.mComponentFactory;
                ALambdaS923S0100000_39 aLambdaS923S0100000_39 = new ALambdaS923S0100000_39(this, 53);
                ViewGroup.LayoutParams layoutParams = c19662611pd.LJ;
                if (!(layoutParams instanceof FrameLayout.LayoutParams)) {
                    layoutParams = null;
                }
                PureViewImplDelegate pureViewImplDelegate = new BottomContainerWidget(c19660911pM, aLambdaS923S0100000_39, layoutParams).b;
                pureViewImplDelegate.LIZIZ(frameLayout2, this, null);
                this.bottomContainerWidget = pureViewImplDelegate.LLZLI();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.11pU] */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = getContext();
        if (context != null) {
            GameAsyncInflate.AsyncInflaterImpl.InflateTransactionImpl inflateTransactionImplR11 = GameAsyncInflate.LIZ(context).r11();
            inflateTransactionImplR11.LIZ(R.layout.__res_0x7f0d143b);
            inflateTransactionImplR11.LIZ(R.layout.__res_0x7f0d143f);
            inflateTransactionImplR11.LIZ(R.layout.__res_0x7f0d13d5);
            inflateTransactionImplR11.LIZ(R.layout.__res_0x7f0d1434);
            inflateTransactionImplR11.LIZ(R.layout.__res_0x7f0d13cf);
            inflateTransactionImplR11.LIZ(R.layout.__res_0x7f0d13d0);
            inflateTransactionImplR11.LIZ(R.layout.__res_0x7f0d1431);
            inflateTransactionImplR11.LIZ(R.layout.__res_0x7f0d144a);
            inflateTransactionImplR11.LIZ(R.layout.__res_0x7f0d1397);
            inflateTransactionImplR11.LIZ(R.layout.__res_0x7f0d13d9);
            inflateTransactionImplR11.LIZ(R.layout.__res_0x7f0d1358);
            inflateTransactionImplR11.LIZ(R.layout.__res_0x7f0d1406);
            inflateTransactionImplR11.LIZ(R.layout.__res_0x7f0d1435);
            inflateTransactionImplR11.LIZ(R.layout.__res_0x7f0d13dd);
            inflateTransactionImplR11.LIZ(R.layout.__res_0x7f0d13d4);
            inflateTransactionImplR11.LIZ(R.layout.__res_0x7f0d1443);
            inflateTransactionImplR11.LIZ(R.layout.__res_0x7f0d13f2);
            inflateTransactionImplR11.LIZ(R.layout.__res_0x7f0d13fa);
            inflateTransactionImplR11.LIZIZ();
        }
        C19619511ig c19619511igLIZ = C19622211j7.LIZ(getArguments(), true);
        getMGameDetailStrategy().onViewCreated(view);
        initPageAccessoryProcessor(getDialog());
        InterfaceC19661911pW interfaceC19661911pW = this.pageAccessoryProcessor;
        if (interfaceC19661911pW != null) {
            interfaceC19661911pW.LIZIZ(isFullScreenLaunch());
        }
        super.onViewCreated(view, bundle);
        this.mContainerView = view;
        this.mComponentFactory.LIZ = getChildFragmentManager();
        this.gameDetailPageRequestEffect = new GameDetailPageRequestEffect(C19673711rQ.LIZLLL(this), getArguments(), this.mGameDetailRequest, this);
        final Store storeLIZLLL = C19673711rQ.LIZLLL(this);
        final ALambdaS870S0100000_39 aLambdaS870S0100000_39 = new ALambdaS870S0100000_39(this, 69);
        final ALambdaS870S0100000_39 aLambdaS870S0100000_392 = new ALambdaS870S0100000_39(this, 70);
        this.scrollControlEffect = new AndroidLifeCycleEffect(storeLIZLLL, aLambdaS870S0100000_39, aLambdaS870S0100000_392) { // from class: X.11pU
            public final Function0<BottomSheetBehavior<?>> c;
            public final Function0<NestedParentRecyclerView> d;

            @Override // X.InterfaceC19675411rh
            public final void LIZ(InterfaceC19618211iT action) {
                RecyclerView.Adapter adapter;
                int itemCount;
                Intrinsics.checkNotNullParameter(action, "action");
                if (action instanceof C1758360vkV) {
                    Function0<Unit> function0 = ((C1758360vkV) action).LIZ;
                    BottomSheetBehavior<?> bottomSheetBehaviorInvoke = this.c.invoke();
                    if (bottomSheetBehaviorInvoke != null && bottomSheetBehaviorInvoke.getState() != 3) {
                        bottomSheetBehaviorInvoke.setState(3);
                        this.b.Yk1(C19625611jf.LIZ(), new C19666411qF(2));
                    }
                    final NestedParentRecyclerView nestedParentRecyclerViewInvoke = this.d.invoke();
                    NestedParentRecyclerView nestedParentRecyclerViewInvoke2 = this.d.invoke();
                    if (nestedParentRecyclerViewInvoke2 != null && (adapter = nestedParentRecyclerViewInvoke2.getAdapter()) != null && (itemCount = adapter.getItemCount()) > 0) {
                        int i = 0;
                        while (true) {
                            if (adapter.getItemViewType(i) == 32) {
                                Integer numValueOf = Integer.valueOf(i);
                                if (numValueOf != null) {
                                    final int iIntValue = numValueOf.intValue();
                                    if (nestedParentRecyclerViewInvoke != null) {
                                        TimonTransmit.android_view_View_post(nestedParentRecyclerViewInvoke, new Runnable() { // from class: X.11pb
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                nestedParentRecyclerViewInvoke.smoothScrollToPosition(iIntValue);
                                            }
                                        });
                                    }
                                }
                            } else {
                                i++;
                                if (i >= itemCount) {
                                    break;
                                }
                            }
                        }
                    }
                    function0.invoke();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(storeLIZLLL);
                Intrinsics.checkNotNullParameter(storeLIZLLL, "store");
                Intrinsics.checkNotNullParameter(aLambdaS870S0100000_39, "bottomSheetBehaviourProvider");
                Intrinsics.checkNotNullParameter(aLambdaS870S0100000_392, "parentRecyclerViewProvider");
                this.c = aLambdaS870S0100000_39;
                this.d = aLambdaS870S0100000_392;
            }
        };
        whiteBoxSceneChange(true);
        waitViewAddInViewTree(view);
        showMainPage(c19619511igLIZ);
        C19661711pU c19661711pU = this.scrollControlEffect;
        if (c19661711pU != null) {
            C19673711rQ.LIZ(this, c19661711pU);
        }
        final Store storeLIZLLL2 = C19673711rQ.LIZLLL(this);
        C19673711rQ.LIZ(this, new AndroidLifeCycleEffect(storeLIZLLL2) { // from class: X.11pT
            @Override // X.InterfaceC19675411rh
            public final void LIZ(InterfaceC19618211iT action) {
                Intrinsics.checkNotNullParameter(action, "action");
                if (action instanceof C1758370vkW) {
                    PureWidget<C19669711qm> pureWidget = this.c.bottomContainerWidget;
                    if ((pureWidget instanceof BottomContainerWidget) && pureWidget != null) {
                        pureWidget.sendIntent(new C1758370vkW(((C1758370vkW) action).LIZ, false));
                    }
                }
            }
        });
        this.liveEndDispose = C1478570oTE.LIZ().LIZJ(C19599911fW.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 54), 28));
        InterfaceC19660811pL interfaceC19660811pL = (InterfaceC19660811pL) C646030PFm.LIZ(InterfaceC19660811pL.class);
        if (interfaceC19660811pL != null) {
            interfaceC19660811pL.setStrategyPhotoConfig();
        }
        IHostMonitorService iHostMonitorService = C19655911oY.LIZ;
        Dialog dialog = getDialog();
        Window window2 = null;
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        C19655911oY.LIZIZ = new WeakReference<>(window);
        IHostMonitorService iHostMonitorService2 = C19655911oY.LIZ;
        if (iHostMonitorService2 != null) {
            WeakReference<Window> weakReference = C19655911oY.LIZIZ;
            if (weakReference != null) {
                window2 = weakReference.get();
            }
            iHostMonitorService2.LLIIJLIL(window2, "gamecp_game_detail_page");
            iHostMonitorService2.LLIIIZ();
            iHostMonitorService2.LJJLJLI();
        }
        FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
        FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), getFmpTrackId(), "ui_begin");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d13c9, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
