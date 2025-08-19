package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.ug.guide.exp.ISwipeUpGuideDisplayExp202403;
import com.ss.android.ugc.aweme.ug.guide.exp.SwipeUpGuideDisplayExp202403Douyin;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D8T, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D8T implements InterfaceC1690430tyw {
    public final IBaseListFragmentPanel LIZ;
    public final DialogShowingManager LIZIZ;
    public final TransmitHandler LIZJ;
    public final C14FD LIZLLL;

    static {
        new Object() { // from class: X.1D8Z
        };
    }

    @Override // X.InterfaceC1690430tyw
    public final void LIZJ() {
        QmiHandler.removeCallbacks2(this.LIZJ, this.LIZLLL);
    }

    @Override // X.InterfaceC1690430tyw
    public final void LIZ() {
        this.LIZIZ.addOnLoginPanelShowingListener(new DialogShowingManager.OnGuideShowingListener() { // from class: X.1D8W
            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideShow() {
            }

            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideHide() {
                CrashlyticsWrapper.log(4, "SwipeUpGuideManager", "LoginPanelHide");
                this.a.LJIIL();
            }
        });
    }

    @Override // X.InterfaceC1690430tyw
    public final void LIZLLL() {
        this.LIZIZ.addOnSharePanelShowingListener(new DialogShowingManager.OnGuideShowingListener() { // from class: X.1D8Y
            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideShow() {
            }

            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideHide() {
                CrashlyticsWrapper.log(4, "SwipeUpGuideManager", "SharePanelHide");
                this.a.LJIIL();
            }
        });
    }

    @Override // X.InterfaceC1690430tyw
    public final void LJ() {
        this.LIZIZ.setOnPrivacyDialogStateChangeListener(new DialogShowingManager.OnGuideShowingListener() { // from class: X.1D8X
            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideShow() {
            }

            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideHide() {
                CrashlyticsWrapper.log(4, "SwipeUpGuideManager", "PrivacyDialogHide");
                this.a.LJIIIIZZ();
            }
        });
    }

    @Override // X.InterfaceC1690430tyw
    public final void LJFF() {
        this.LIZIZ.addOnCommentPanelShowingListener(new DialogShowingManager.OnGuideShowingListener() { // from class: X.1D8U
            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideShow() {
            }

            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideHide() {
                CrashlyticsWrapper.log(4, "SwipeUpGuideManager", "CommentPanelHide");
                this.a.LJIIL();
            }
        });
    }

    @Override // X.InterfaceC1690430tyw
    public final void LJI() {
        this.LIZIZ.addOnRecommondContactActivityShowingListener(new DialogShowingManager.OnGuideShowingListener() { // from class: X.1D8V
            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideShow() {
            }

            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideHide() {
                CrashlyticsWrapper.log(4, "SwipeUpGuideManager", "ContactActivityHide");
                this.a.LJIIL();
            }
        });
    }

    @Override // X.InterfaceC1690430tyw
    public final void LJIIJ() {
        CrashlyticsWrapper.log(4, "SwipeUpGuideManager", "PushNotificationDialogDismiss");
        LJIIIZ(0L);
    }

    @Override // X.InterfaceC1690430tyw
    public final boolean LJII() {
        if (LJIIJJI() && this.LIZ.getContext() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1690430tyw
    public final void LJIIIIZZ() {
        CrashlyticsWrapper.log(4, "SwipeUpGuideManager", "showSwipeUpGuide delay 1s");
        C2255051D8a.LIZ.getClass();
        LJIIIZ(1000L);
    }

    @Override // X.InterfaceC1690430tyw
    public final void a8() {
        if (LJIIJJI()) {
            CrashlyticsWrapper.log(4, "SwipeUpGuideManager", "showSwipeUpGuide onFeedRefresh");
            this.LIZ.showStrengthenGuideInternal(1);
        }
    }

    @Override // X.InterfaceC1690430tyw
    public final void LIZIZ() {
        CrashlyticsWrapper.log(4, "SwipeUpGuideManager", "showSwipeUpGuide delay 3s");
        IRelatedVideoService.Companion companion = IRelatedVideoService.Companion;
        if (companion.get().LJIIL()) {
            this.LIZJ.postDelayed(new Runnable() { // from class: X.14FE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ.showStrengthenGuideInternal(10);
                }
            }, PageSessionHandleDelay.DEFAULT);
            companion.get().LJIIIIZZ();
        }
    }

    public final void LJIIL() {
        if (LJIIJJI()) {
            CrashlyticsWrapper.log(4, "SwipeUpGuideManager", "showSwipeUpGuide immediately");
            this.LIZ.showStrengthenGuideInternal(0);
            C1700730uFY.LIZ.getClass();
            C1700730uFY.LIZ().edit().putBoolean("hasShowedSwipeUpGuideAfterVideoPlay", true).apply();
        }
    }

    public final boolean LJIIJJI() {
        ISwipeUpGuideDisplayExp202403 iSwipeUpGuideDisplayExp202403LIZ;
        if (!this.LIZIZ.isSwipeUpGuideShowing(true) && !this.LIZIZ.isSharePanelShowing(true) && !this.LIZIZ.isCommentPanelShowing(true) && !this.LIZIZ.isLoginPanelShowing(true) && !C2375009Cf.LIZ().getBoolean("hasSwipedUp", false)) {
            C2255051D8a.LIZ.getClass();
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if ((!((MainTabPreferences) HomeSpManager.getSP(appContextManager.getApplicationContext(), MainTabPreferences.class)).getShouldShowPrivacyPolicyDialog(true)) && C1700730uFY.LIZJ()) {
                C1345260l0D.LIZ.getClass();
                IBaseListFragmentPanel iBaseListFragmentPanel = this.LIZ;
                if (((iBaseListFragmentPanel instanceof BaseListFragmentPanel) && ((BaseListFragmentPanel) iBaseListFragmentPanel).isInMainPage()) || this.LIZ.getItemCount() - 1 != this.LIZ.getViewPager().getCurrentItem()) {
                    ShareDependService.LIZ.getClass();
                    if (C1081320e8V.LIZ().LJJIII()) {
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity instanceof FragmentActivity) {
                            C2209371BSi c2209371BSi = C2209211BRs.LIZ((FragmentActivity) currentActivity).f;
                            String str = (String) ((HashMap) C1147690frY.LIZIZ()).get(0);
                            if (str == null) {
                                str = "";
                            }
                            if (c2209371BSi.LIZJ(str)) {
                                C1700730uFY c1700730uFY = C1700730uFY.LIZ;
                                c1700730uFY.getClass();
                                boolean z = C1700730uFY.LIZ().getBoolean("swipeUpGuideIsNewUser", false);
                                boolean z2 = C1700730uFY.LIZ().getBoolean("swipeUpGuideIsNewUserRequestState", false);
                                c1700730uFY.getClass();
                                boolean z3 = C1700730uFY.LIZ().getBoolean("swipeUpGuideAfterDeviceRegister", false);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("group: 2, showSwipeUpGuideIsAfterDeviceRegister: ");
                                sb.append(z3);
                                sb.append(", requestState: ");
                                sb.append(z2);
                                sb.append(", isNewUser: ");
                                sb.append(z);
                                CrashlyticsWrapper.log(4, "SwipeUpGuideDelay", StringBuilderCache.release(sb));
                                if (z3 && (!z2 || z)) {
                                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISwipeUpGuideDisplayExp202403.class, false);
                                    if (serviceFromMap != null) {
                                        iSwipeUpGuideDisplayExp202403LIZ = (ISwipeUpGuideDisplayExp202403) serviceFromMap;
                                    } else {
                                        iSwipeUpGuideDisplayExp202403LIZ = SwipeUpGuideDisplayExp202403Douyin.LIZ();
                                    }
                                    if (iSwipeUpGuideDisplayExp202403LIZ.canShow() && !LocalTest.get().isOscarRun(appContextManager.getApplicationContext())) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC1690430tyw
    public final void LJIIIZ(long j) {
        C1345260l0D.LIZ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showSwipeUpGuide delay, delaytime: ");
        sb.append(j);
        sb.append(", shouldShow: ");
        sb.append(true);
        CrashlyticsWrapper.log(4, "SwipeUpGuideManager", StringBuilderCache.release(sb));
        this.LIZJ.postDelayed(this.LIZLLL, j);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.14FD] */
    public C1D8T(BaseListFragmentPanel panel, DialogShowingManager mDialogShowingManager) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(mDialogShowingManager, "mDialogShowingManager");
        this.LIZ = panel;
        this.LIZIZ = mDialogShowingManager;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SwipeUpGuideManager_<init>_handler");
        this.LIZJ = transmitHandler;
        this.LIZLLL = new Runnable() { // from class: X.14FD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Boolean boolValueOf;
                if (this.a.LJIIJJI()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("panel.context: ");
                    sb.append(this.a.LIZ.getContext());
                    CrashlyticsWrapper.log(4, "SwipeUpGuideManager", StringBuilderCache.release(sb));
                    if (this.a.LIZ.getContext() != null) {
                        boolean z = !C15IU.LJIIIIZZ(this.a.LIZ.getContext(), false);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("panel !is IFullFeedFragmentPanel: ");
                        sb2.append(!(this.a.LIZ instanceof InterfaceC1232210i3s));
                        sb2.append(", panel.viewPager.currentItem: ");
                        sb2.append(this.a.LIZ.getViewPager().getCurrentItem());
                        sb2.append(", pushPassed: ");
                        sb2.append(z);
                        CrashlyticsWrapper.log(4, "SwipeUpGuideManager", StringBuilderCache.release(sb2));
                        InterfaceC1690730tzQ interfaceC1690730tzQ = (InterfaceC1690730tzQ) GoldPendantService.INSTANCE.query(InterfaceC1690730tzQ.class);
                        if (interfaceC1690730tzQ != null) {
                            boolValueOf = Boolean.valueOf(interfaceC1690730tzQ.LJJJJZI());
                        } else {
                            boolValueOf = null;
                        }
                        IBaseListFragmentPanel iBaseListFragmentPanel = this.a.LIZ;
                        if ((!(iBaseListFragmentPanel instanceof InterfaceC1232210i3s) || iBaseListFragmentPanel.getViewPager().getCurrentItem() == 0) && z) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("showSwipeUpGuide by guideRunnableByVideoPlay, hasUploadStrokeTask:");
                            sb3.append(boolValueOf);
                            CrashlyticsWrapper.log(4, "SwipeUpGuideManager", StringBuilderCache.release(sb3));
                            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                this.a.LIZ.showStrengthenGuideInternal(11);
                            } else {
                                this.a.LIZ.showStrengthenGuideInternal(0);
                            }
                            C1700730uFY.LIZ.getClass();
                            C1700730uFY.LIZ().edit().putBoolean("hasShowedSwipeUpGuideAfterVideoPlay", true).apply();
                        }
                    }
                }
            }
        };
    }
}
