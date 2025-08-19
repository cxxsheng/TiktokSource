package com.bytedance.android.live.broadcastgame.openplatform.feature_panel.view.in_live;

import X.AbstractC1462600o3T;
import X.C04YA;
import X.C06BI;
import X.C071K;
import X.C07BA;
import X.C1424180n3V;
import X.C1462260o2v;
import X.C1462570o3Q;
import X.C1463060o4D;
import X.C1463070o4E;
import X.C1463260o4X;
import X.C1463270o4Y;
import X.C1465660o8P;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1673506aA;
import X.C183P;
import X.C18485075s;
import X.C2359291HGy;
import X.C637580Osr;
import X.InterfaceC1162204Zt;
import X.InterfaceC1461790o2A;
import X.InterfaceC212643183i;
import Y.AConsumerS117S0100000_30;
import Y.AObjectS167S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.LiveOpenFeaturePanelViewModel;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveOpenFeatureChooseFragment extends LiveBottomSheetDialogFragment {
    public static final C1462260o2v Companion = new Object() { // from class: X.0o2v
    };
    public static boolean isXplayPreloadTriggered;
    public Disposable dismissDisposable;
    public AbstractC1462600o3T mChooseListFragment;
    public LiveOpenFeaturePanelViewModel mFeaturePanelViewModel;
    public C04YA mSearchFragment;
    public DialogInterface.OnDismissListener onDismissListener;
    public CompositeDisposable cd = new CompositeDisposable();
    public final C1462570o3Q fragmentLifecycleCallbacks = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0o3Q
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDetached(FragmentManager fm, Fragment f) {
            AbstractC1462600o3T abstractC1462600o3T;
            View view;
            View view2;
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            C04YA c04ya = this.a.mSearchFragment;
            if (c04ya != null && f.getId() == c04ya.getId() && (abstractC1462600o3T = this.a.mChooseListFragment) != null && abstractC1462600o3T.getView() != null) {
                AbstractC1462600o3T abstractC1462600o3T2 = this.a.mChooseListFragment;
                if (abstractC1462600o3T2 != null && (view2 = abstractC1462600o3T2.getView()) != null) {
                    view2.setImportantForAccessibility(1);
                }
                AbstractC1462600o3T abstractC1462600o3T3 = this.a.mChooseListFragment;
                if (abstractC1462600o3T3 != null && (view = abstractC1462600o3T3.getView()) != null) {
                    view.sendAccessibilityEvent(8);
                }
            }
        }
    };

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public String getDegradeTag() {
        return "interact_panel";
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/broadcastgame/openplatform/feature_panel/view/in_live/LiveOpenFeatureChooseFragment";
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveOpenFeatureChooseFragment";
    }

    @JvmStatic
    public static final LiveOpenFeatureChooseFragment newInstance() {
        Companion.getClass();
        return new LiveOpenFeatureChooseFragment();
    }

    private final void preloadXplay() {
        if (!isXplayPreloadTriggered) {
            isXplayPreloadTriggered = true;
            C1465660o8P.LIZIZ.LIZIZ();
        }
    }

    public final boolean disableDragDown() {
        LiveOpenFeaturePanelViewModel liveOpenFeaturePanelViewModel = this.mFeaturePanelViewModel;
        if (liveOpenFeaturePanelViewModel != null) {
            return liveOpenFeaturePanelViewModel.E;
        }
        return true;
    }

    public final int getCurrentScene() {
        return ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
    }

    private final void initFeatureListFragment() {
        if (this.mChooseListFragment == null) {
            this.mChooseListFragment = new C1463260o4X();
        }
        AbstractC1462600o3T abstractC1462600o3T = this.mChooseListFragment;
        if (abstractC1462600o3T != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            if (getChildFragmentManager().findFragmentByTag(C1463260o4X.class.getName()) == null) {
                fragmentTransactionBeginTransaction.add(R.id.ica, abstractC1462600o3T, C1463260o4X.class.getName());
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }

    private final void initFeatureListFragmentV3() {
        if (this.mChooseListFragment == null) {
            this.mChooseListFragment = new C1463270o4Y();
        }
        AbstractC1462600o3T abstractC1462600o3T = this.mChooseListFragment;
        if (abstractC1462600o3T != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            if (getChildFragmentManager().findFragmentByTag(C1463270o4Y.class.getName()) == null) {
                fragmentTransactionBeginTransaction.add(R.id.ica, abstractC1462600o3T, C1463270o4Y.class.getName());
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }

    private final void initLiveDataObserver() {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        LiveOpenFeaturePanelViewModel liveOpenFeaturePanelViewModel = this.mFeaturePanelViewModel;
        if (liveOpenFeaturePanelViewModel != null && (nextLiveData2 = liveOpenFeaturePanelViewModel.e) != null) {
            nextLiveData2.observe(this, new AObjectS167S0100000_30(this, 37));
        }
        LiveOpenFeaturePanelViewModel liveOpenFeaturePanelViewModel2 = this.mFeaturePanelViewModel;
        if (liveOpenFeaturePanelViewModel2 != null && (nextLiveData = liveOpenFeaturePanelViewModel2.i) != null) {
            nextLiveData.observe(this, new AObjectS167S0100000_30(this, 38));
        }
    }

    private final void initViewModel() {
        LiveOpenFeaturePanelViewModel liveOpenFeaturePanelViewModel;
        if (this.mFeaturePanelViewModel == null) {
            if (getActivity() != null) {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                liveOpenFeaturePanelViewModel = (LiveOpenFeaturePanelViewModel) ViewModelProviders.of(activity).get(LiveOpenFeaturePanelViewModel.class);
            } else {
                liveOpenFeaturePanelViewModel = (LiveOpenFeaturePanelViewModel) ViewModelProviders.of(this).get(LiveOpenFeaturePanelViewModel.class);
            }
            this.mFeaturePanelViewModel = liveOpenFeaturePanelViewModel;
        }
    }

    private final void reportMoreItemClk() {
        C2359291HGy.LIZLLL().sendLog("livesdk_live_function_panel_more_program_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("event_page", "interact_panel")), Room.class);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C1424180n3V c1424180n3V = C1424180n3V.LIZ;
        if (c1424180n3V.getValue().LIZIZ()) {
            this.cd.clear();
            Disposable disposable = this.dismissDisposable;
            if (disposable != null) {
                disposable.dispose();
            }
            if (c1424180n3V.getValue().LIZ()) {
                getChildFragmentManager().unregisterFragmentLifecycleCallbacks(this.fragmentLifecycleCallbacks);
            }
        }
    }

    public final void openSearchFragment() {
        FragmentTransaction fragmentTransactionBeginTransaction;
        AbstractC1462600o3T abstractC1462600o3T;
        View view;
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (childFragmentManager != null) {
            fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        } else {
            fragmentTransactionBeginTransaction = null;
        }
        C1463060o4D c1463060o4D = new C1463060o4D();
        this.mSearchFragment = c1463060o4D;
        C1424180n3V c1424180n3V = C1424180n3V.LIZ;
        if (c1424180n3V.getValue().LJFF()) {
            if (fragmentTransactionBeginTransaction != null) {
                fragmentTransactionBeginTransaction.add(R.id.ica, c1463060o4D);
            }
        } else if (fragmentTransactionBeginTransaction != null) {
            fragmentTransactionBeginTransaction.replace(R.id.ica, c1463060o4D);
            fragmentTransactionBeginTransaction.addToBackStack(null);
        }
        if (c1424180n3V.getValue().LIZ()) {
            AbstractC1462600o3T abstractC1462600o3T2 = this.mChooseListFragment;
            if (abstractC1462600o3T2 != null && abstractC1462600o3T2.getView() != null && (abstractC1462600o3T = this.mChooseListFragment) != null && (view = abstractC1462600o3T.getView()) != null) {
                view.setImportantForAccessibility(4);
            }
            if (c1463060o4D.getView() != null) {
                View view2 = c1463060o4D.getView();
                if (view2 != null) {
                    view2.setImportantForAccessibility(1);
                }
                View view3 = c1463060o4D.getView();
                if (view3 != null) {
                    view3.sendAccessibilityEvent(8);
                }
            }
        }
        if (fragmentTransactionBeginTransaction != null) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    public final void openSearchFragmentV3() {
        FragmentTransaction fragmentTransactionBeginTransaction;
        AbstractC1462600o3T abstractC1462600o3T;
        View view;
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (childFragmentManager != null) {
            fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        } else {
            fragmentTransactionBeginTransaction = null;
        }
        C1463070o4E c1463070o4E = new C1463070o4E();
        this.mSearchFragment = c1463070o4E;
        C1424180n3V c1424180n3V = C1424180n3V.LIZ;
        if (c1424180n3V.getValue().LJFF()) {
            if (fragmentTransactionBeginTransaction != null) {
                fragmentTransactionBeginTransaction.add(R.id.ica, c1463070o4E);
            }
        } else if (fragmentTransactionBeginTransaction != null) {
            fragmentTransactionBeginTransaction.replace(R.id.ica, c1463070o4E);
            fragmentTransactionBeginTransaction.addToBackStack(null);
        }
        if (c1424180n3V.getValue().LIZ()) {
            AbstractC1462600o3T abstractC1462600o3T2 = this.mChooseListFragment;
            if (abstractC1462600o3T2 != null && abstractC1462600o3T2.getView() != null && (abstractC1462600o3T = this.mChooseListFragment) != null && (view = abstractC1462600o3T.getView()) != null) {
                view.setImportantForAccessibility(4);
            }
            if (c1463070o4E.getView() != null) {
                View view2 = c1463070o4E.getView();
                if (view2 != null) {
                    view2.setImportantForAccessibility(1);
                }
                View view3 = c1463070o4E.getView();
                if (view3 != null) {
                    view3.sendAccessibilityEvent(8);
                }
            }
        }
        if (fragmentTransactionBeginTransaction != null) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    private final void registerJsEvent() {
        Observable<C18485075s> observableRegisterJsEventSubscriber;
        Observable<C18485075s> observableObserveOn;
        Disposable disposableSubscribe;
        Observable<C18485075s> observableRegisterJsEventSubscriber2;
        Observable<C18485075s> observableObserveOn2;
        Disposable disposableSubscribe2;
        Observable<C18485075s> observableRegisterJsEventSubscriber3;
        Observable<C18485075s> observableObserveOn3;
        Disposable disposableSubscribe3;
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService != null && (observableRegisterJsEventSubscriber3 = iBaseBrowserService.registerJsEventSubscriber("live_broadcast_interact_close_panel")) != null && (observableObserveOn3 = observableRegisterJsEventSubscriber3.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe3 = observableObserveOn3.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 688), 307))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.cd);
        }
        IBaseBrowserService iBaseBrowserService2 = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService2 != null && (observableRegisterJsEventSubscriber2 = iBaseBrowserService2.registerJsEventSubscriber("live_broadcast_interact_dialog_event")) != null && (observableObserveOn2 = observableRegisterJsEventSubscriber2.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe2 = observableObserveOn2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 689), 307))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.cd);
        }
        IBaseBrowserService iBaseBrowserService3 = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService3 != null && (observableRegisterJsEventSubscriber = iBaseBrowserService3.registerJsEventSubscriber("live_broadcast_interact_refresh_panel")) != null && (observableObserveOn = observableRegisterJsEventSubscriber.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 690), 307))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
        }
    }

    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.onDismissListener = onDismissListener;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (C06BI.LIZ.getValue().booleanValue()) {
            C1673506aA.LJFF().LIZLLL(ToolbarButton.INTERACT_GAME, new C07BA(false));
        }
        DialogInterface.OnDismissListener onDismissListener = this.onDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Map<String, String> miniGameLotteryCommonLogMap;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c2d);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.updateSwitchSceneSource("interaction_button");
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("source", "interaction_button"), TuplesKt.to("request_page", "Link_panel"));
        putFunctionTypeToLogMapNullable(mapMutableMapOf, Integer.valueOf(getCurrentScene()));
        C1424180n3V c1424180n3V = C1424180n3V.LIZ;
        if (c1424180n3V.getValue().LIZIZ()) {
            registerJsEvent();
        }
        if (!C637580Osr.LIZ()) {
            IOpenPlatformMgAnchorService iOpenPlatformMgAnchorService = (IOpenPlatformMgAnchorService) ServiceManager.getService(IOpenPlatformMgAnchorService.class);
            if (iOpenPlatformMgAnchorService != null && (miniGameLotteryCommonLogMap = iOpenPlatformMgAnchorService.getMiniGameLotteryCommonLogMap()) != null) {
                mapMutableMapOf.putAll(miniGameLotteryCommonLogMap);
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_live_function_panel_show", mapMutableMapOf, Room.class);
        }
        if (c1424180n3V.getValue().LIZ()) {
            getChildFragmentManager().registerFragmentLifecycleCallbacks(this.fragmentLifecycleCallbacks, true);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        if (context != null) {
            final LiveBottomSheetDialog liveBottomSheetDialog = new LiveBottomSheetDialog(context, getTheme());
            Window window = liveBottomSheetDialog.getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            }
            Window window2 = liveBottomSheetDialog.getWindow();
            if (window2 != null) {
                C071K.LIZJ.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
            }
            Window window3 = liveBottomSheetDialog.getWindow();
            if (window3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window3, 67108864);
            }
            Window window4 = liveBottomSheetDialog.getWindow();
            if (window4 != null) {
                window4.setStatusBarColor(C1621630sBy.LJ(R.color.transparent));
            }
            Window window5 = liveBottomSheetDialog.getWindow();
            if (window5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window5, C1621630sBy.LJ(R.color.__res_0x7f0603d9));
            }
            Window window6 = liveBottomSheetDialog.getWindow();
            if (window6 != null) {
                window6.setGravity(80);
            }
            Window window7 = liveBottomSheetDialog.getWindow();
            if (window7 != null) {
                window7.setDimAmount(0.0f);
            }
            liveBottomSheetDialog.setCanceledOnTouchOutside(true);
            liveBottomSheetDialog.setNeedHookBottomSheetInterceptEvent(true);
            liveBottomSheetDialog.setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0o3S
                @Override // X.InterfaceC1461790o2A
                public final /* synthetic */ boolean LIZ(int i) {
                    return true;
                }

                @Override // X.InterfaceC1461790o2A
                public final boolean LIZIZ() {
                    return this.LIZ.disableDragDown();
                }
            });
            liveBottomSheetDialog.setLiveBottomSheetOutsideListener(new InterfaceC212643183i() { // from class: X.0o3R
                @Override // X.InterfaceC212643183i
                public final void LIZ(boolean z) {
                    View viewFindFocus;
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                    Context context2 = this.LIZ.getContext();
                    Window window8 = liveBottomSheetDialog.getWindow();
                    if (window8 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window8)) != null) {
                        viewFindFocus = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findFocus();
                    } else {
                        viewFindFocus = null;
                    }
                    C1321640kO7.LIZ(context2, viewFindFocus);
                }
            });
            return liveBottomSheetDialog;
        }
        return super.onCreateDialog(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            super.showNow(manager, str);
            AbstractC1462600o3T abstractC1462600o3T = this.mChooseListFragment;
            if (abstractC1462600o3T != null) {
                abstractC1462600o3T.onPanelShow();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.v.in_.liv647", "snow", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViewModel();
        initLiveDataObserver();
        if (C637580Osr.LIZ()) {
            initFeatureListFragmentV3();
            UIUtils.updateLayout(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ica), -3, (int) (C1621630sBy.LJIL() * 0.7d));
        } else {
            initFeatureListFragment();
        }
        preloadXplay();
    }

    public final void putFunctionTypeToLogMapNullable(Map<String, String> logMap, Integer num) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (num != null) {
            if (num.intValue() == 5) {
                logMap.put("function_type", "radio");
                C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
                if (!(c1627510sLSLJFF instanceof RoomContext)) {
                    c1627510sLSLJFF = null;
                }
                CommonRoomContext commonRoomContext = (CommonRoomContext) c1627510sLSLJFF;
                if (commonRoomContext != null && (room = commonRoomContext.getRoom()) != null && (value = room.getValue()) != null && LinkMicPlayMode.isEqualOnVoice(value)) {
                    logMap.put("function_type", "party");
                    return;
                }
                return;
            }
            if (num.intValue() == 8) {
                logMap.put("function_type", "radio");
                return;
            }
            if (num.intValue() == 9) {
                logMap.put("function_type", "ktv");
                return;
            }
            if (num.intValue() == 10) {
                logMap.put("function_type", "watch");
            } else if (num.intValue() == 4) {
                logMap.put("function_type", "audience");
            } else {
                if (num.intValue() != 12) {
                    return;
                }
                logMap.put("function_type", "party");
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (C637580Osr.LIZ()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fd2, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fd1, viewGroup, false);
    }
}
