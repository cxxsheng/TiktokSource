package com.bytedance.android.livesdk.ktvimpl.base.karaokestation;

import X.C0C62;
import X.C0PRG;
import X.C0PT0;
import X.C1283204tP;
import X.C1295704vQ;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C271010Acy;
import X.C307640Bux;
import X.C309360Bxj;
import X.C315160CGx;
import X.C315170CGy;
import X.C405110Fnm;
import X.C654850Pfc;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC1709206fv;
import X.InterfaceC312270C5u;
import X.InterfaceC654830Pfa;
import X.InterfaceC655010Pfs;
import X.InterfaceC918970Zue;
import Y.AActionS579S0100000_15;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.karaokestation.view.CommonOrderSongDialog;
import com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.KtvComponentOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.pannel.view.RadiusLayout;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KSongOrderSongDialog extends BaseKtvDialogFragment {
    public static final C0PT0 Companion = new C0PT0();
    public final InterfaceC655010Pfs baseOrderSongViewModel;
    public CommonOrderSongDialog commonOrderSongDialog;
    public CompositeDisposable compositeDisposable;
    public final InterfaceC654830Pfa firstLevelTabManager;
    public boolean isDialogShowing;
    public boolean isFirstLoad;
    public int lastScene;
    public final Function0<Unit> onDestroyCallback;
    public final Function0<Unit> onOutsideClickCallback;

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public String getFragmentTag() {
        return "KSongOrderSongDialog";
    }

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3dad;
    }

    public final InterfaceC654830Pfa getFirstLevelTabManager() {
        return this.firstLevelTabManager;
    }

    private final void onDialogDismiss() {
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.onDialogDismiss();
        }
    }

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.isDialogShowing = false;
        this.compositeDisposable.dispose();
    }

    private final boolean isLandscapeScreen() {
        if (C1621630sBy.LJIJI().getConfiguration().orientation == 2) {
            return true;
        }
        return false;
    }

    public final void dismissDialog() {
        ALogger.i("KSongOrderSongDialog", "dismissDialog");
        RxBus.LIZJ().LIZ(new C405110Fnm("dismiss_order_song_dialog"));
        dismissAllowingStateLoss();
    }

    public final void onDialogShow() {
        int[] iArr = new int[2];
        View rootView = getRootView();
        if (rootView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(rootView, iArr);
        }
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.eu(iArr);
        }
    }

    public KSongOrderSongDialog() {
        this(null, new InterfaceC654830Pfa() { // from class: X.0Pfb
            @Override // X.InterfaceC654830Pfa
            public final void LIZ(int i, String secondLevelTabName) {
                Intrinsics.checkNotNullParameter(secondLevelTabName, "secondLevelTabName");
            }

            @Override // X.InterfaceC654830Pfa
            public final void LIZLLL(Integer num, String str) {
            }

            @Override // X.InterfaceC654830Pfa
            public final void clearData() {
            }

            @Override // X.InterfaceC654830Pfa
            public final C654850Pfc LIZIZ(Function0<Unit> function0) {
                return new C654850Pfc(0);
            }
        }, AFLambdaS312S0000000_15.get$arr$(151), null);
    }

    public final void hideDialog() {
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("before hideDialog ;; isDialogShowing == ");
        sb.append(this.isDialogShowing);
        ALogger.i("KSongOrderSongDialog", StringBuilderCache.release(sb));
        if (this.isDialogShowing) {
            ALogger.i("KSongOrderSongDialog", "real hideDialog");
            this.isDialogShowing = false;
            RxBus.LIZJ().LIZ(new C405110Fnm("hide_order_song_dialog"));
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.hide();
            }
            onDialogDismiss();
            InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
            if (interfaceC655010Pfs != null && (mutableLiveDataFe1 = interfaceC655010Pfs.fe1()) != null) {
                C307640Bux.LIZIZ(mutableLiveDataFe1, AFLambdaS369S0000000_15.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        super.onResume();
        if (!this.isFirstLoad) {
            if (this.isDialogShowing) {
                showDialog(true, "");
            } else {
                dismissDialog();
            }
        } else {
            InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
            if (interfaceC655010Pfs != null && (mutableLiveDataFe1 = interfaceC655010Pfs.fe1()) != null) {
                C307640Bux.LIZIZ(mutableLiveDataFe1, AFLambdaS369S0000000_15.get$arr$(149));
            }
        }
        this.isFirstLoad = false;
        C315170CGy c315170CGyLIZIZ = C315160CGx.LIZIZ();
        if (c315170CGyLIZIZ != null && !c315170CGyLIZIZ.LIZIZ) {
            c315170CGyLIZIZ.LJI = System.currentTimeMillis() - c315170CGyLIZIZ.LIZJ;
        }
    }

    private final void observeAdminChanged() {
        Observable<? extends UserAttr> observableObserveCurrentUserAttr;
        Function3<TabLayout, FrameLayout, FrameLayout, Unit> function3;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Observable<? extends UserAttr> observableObserveCurrentUserAttr2;
        Disposable disposableSubscribe;
        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeAdminChanged UserAttr:  ");
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser2 = iMiddlewareUserService.user()) != null) {
            observableObserveCurrentUserAttr = iMiddlewareUserCenterUser2.observeCurrentUserAttr();
        } else {
            observableObserveCurrentUserAttr = null;
        }
        sb.append(observableObserveCurrentUserAttr);
        sb.append(" isAdmin : ");
        sb.append(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin());
        ALogger.d("KSongOrderSongDialog", StringBuilderCache.release(sb));
        IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService2 != null && (iMiddlewareUserCenterUser = iMiddlewareUserService2.user()) != null && (observableObserveCurrentUserAttr2 = iMiddlewareUserCenterUser.observeCurrentUserAttr()) != null && (disposableSubscribe = observableObserveCurrentUserAttr2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 421), 186))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.compositeDisposable);
        }
        CommonOrderSongDialog commonOrderSongDialog = this.commonOrderSongDialog;
        if (commonOrderSongDialog != null && (function3 = commonOrderSongDialog.c.LIZIZ.LJIIJJI) != null) {
            function3.invoke(commonOrderSongDialog.o, commonOrderSongDialog.q, commonOrderSongDialog.k);
        }
    }

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.isDialogShowing = true;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        dismissDialog();
    }

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (PadConfigUtils.LIZJ()) {
            initDialog(getDialog());
        }
    }

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        IBinder windowToken;
        InputMethodManager inputMethodManager;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        View view = getView();
        Object systemService = null;
        if (view != null && (windowToken = view.getWindowToken()) != null) {
            Activity activityLIZ = C1295704vQ.LIZ(getContext());
            if (activityLIZ != null) {
                systemService = activityLIZ.getSystemService("input_method");
            }
            if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
            }
        }
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        if (c0c62LJFF != null) {
            c0c62LJFF.LJIILJJIL();
        }
        this.firstLevelTabManager.clearData();
        Function0<Unit> function0 = this.onDestroyCallback;
        if (function0 != null) {
            function0.invoke();
        }
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs != null && (mutableLiveDataFe1 = interfaceC655010Pfs.fe1()) != null) {
            C307640Bux.LIZIZ(mutableLiveDataFe1, AFLambdaS369S0000000_15.get$arr$(148));
        }
        KtvComponentOrderSongDataContext.f.getClass();
        InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvComponentOrderSongDataContext.Companion.LIZ();
        if ((interfaceC655010PfsLIZ instanceof KtvComponentOrderSongViewModel) && interfaceC655010PfsLIZ != null) {
            KtvComponentOrderSongViewModel.sl1(true);
        }
        onDialogDismiss();
    }

    private final void initDialog(Dialog dialog) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewGroup viewGroup;
        View childAt;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        CoordinatorLayout.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 = null;
        if (dialog != null) {
            View viewFindViewById = dialog.findViewById(R.id._0_p_res_0x7f0ab13d);
            if (viewFindViewById != null) {
                ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                layoutParams2.height = -2;
                layoutParams2.width = -2;
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.setMargins(0, 0, 0, 0);
                }
                if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.gravity = 85;
                }
                if (viewFindViewById instanceof RadiusLayout) {
                    ((RadiusLayout) viewFindViewById).setMaxHeight(0);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams2);
            }
            Window window = dialog.getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, C1621630sBy.LJ(R.color.transparent));
            }
        }
        if (isLandscapeScreen()) {
            if (dialog != null) {
                View viewFindViewById2 = dialog.findViewById(R.id._09o_res_0x7f0ab114);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setFitsSystemWindows(false);
                    viewFindViewById2.setPadding(0, 0, 0, 0);
                }
                View viewFindViewById3 = dialog.findViewById(R.id._0_p_res_0x7f0ab13d);
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setFitsSystemWindows(false);
                    viewFindViewById3.setPadding(0, 0, 0, 0);
                }
                Window window2 = dialog.getWindow();
                if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.setFitsSystemWindows(false);
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.setPadding(0, 0, 0, 0);
                }
                Window window3 = dialog.getWindow();
                if (window3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3);
                }
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3) != null && (childAt = viewGroup.getChildAt(0)) != null) {
                childAt.setFitsSystemWindows(false);
                childAt.setPadding(0, 0, 0, 0);
            }
            C1283204tP.LIZ(dialog);
        }
        if (dialog != null) {
            Window window4 = dialog.getWindow();
            if (window4 != null) {
                window4.setGravity(85);
            }
            Window window5 = dialog.getWindow();
            if (window5 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window5)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.invalidate();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) throws SecurityException, IllegalArgumentException {
        Window window;
        Window window2;
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (Build.VERSION.SDK_INT >= 26) {
            Dialog dialog = getDialog();
            if (dialog != null && (window2 = dialog.getWindow()) != null) {
                window2.setType(2038);
            }
        } else {
            Dialog dialog2 = getDialog();
            if (dialog2 != null && (window = dialog2.getWindow()) != null) {
                window.setType(2002);
            }
        }
        super.showNow(manager, str);
    }

    public final void showDialog(boolean z, String source) {
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        Intrinsics.checkNotNullParameter(source, "source");
        C315170CGy c315170CGyLIZIZ = C315160CGx.LIZIZ();
        if (c315170CGyLIZIZ != null && !c315170CGyLIZIZ.LIZIZ) {
            c315170CGyLIZIZ.LJI = System.currentTimeMillis() - c315170CGyLIZIZ.LIZJ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("before showDialog ;; isDialogShowing == ");
        sb.append(this.isDialogShowing);
        sb.append(" ;; isForceOpen == ");
        sb.append(z);
        ALogger.i("KSongOrderSongDialog", StringBuilderCache.release(sb));
        if (!this.isDialogShowing || z) {
            ALogger.i("KSongOrderSongDialog", "real showDialog");
            this.isDialogShowing = true;
            Dialog dialog = getDialog();
            if (dialog != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
            }
            View rootView = getRootView();
            if (rootView != null) {
                TimonTransmit.android_view_View_post(rootView, new Runnable() { // from class: X.0PgD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.onDialogShow();
                    }
                });
            }
            C0PRG.LIZIZ.getClass();
            C0PRG.LJJJ(source, false);
            InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
            if (interfaceC655010Pfs != null && (mutableLiveDataFe1 = interfaceC655010Pfs.fe1()) != null) {
                C307640Bux.LIZIZ(mutableLiveDataFe1, AFLambdaS369S0000000_15.get$arr$(150));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        InterfaceC918970Zue interfaceC918970Zue;
        RoomContext roomContextMa;
        Completable completableYk1;
        InterfaceC1709206fv interfaceC1709206fv;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKa;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        hideTouchOutSide();
        if (isAdded()) {
            C654850Pfc config = this.firstLevelTabManager.LIZIZ(new ALambdaS846S0100000_15(this, 276));
            Intrinsics.checkNotNullParameter(config, "config");
            CommonOrderSongDialog commonOrderSongDialog = new CommonOrderSongDialog(config);
            commonOrderSongDialog.f5810t = new ALambdaS846S0100000_15(this, 277);
            this.commonOrderSongDialog = commonOrderSongDialog;
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            CommonOrderSongDialog commonOrderSongDialog2 = this.commonOrderSongDialog;
            Intrinsics.checkNotNull(commonOrderSongDialog2);
            fragmentTransactionBeginTransaction.add(R.id.sp__res_0x7f0a7b8d, commonOrderSongDialog2);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            View rootView = getRootView();
            if (rootView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ssz)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0100000_6(this, 284));
            }
        }
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        if (c0c62LJFF != null && (interfaceC1162204ZtKa = c0c62LJFF.Ka()) != null && (observableOnValueChanged = interfaceC1162204ZtKa.onValueChanged()) != null && (interfaceC918970Zue2 = (InterfaceC918970Zue) observableOnValueChanged.as(C1634230sWI.LIZLLL(this))) != null) {
            interfaceC918970Zue2.LIZ(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 422), 186));
        }
        observeAdminChanged();
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (roomContextMa = interfaceC1591810rPsLJIIJ.Ma()) != null && (completableYk1 = roomContextMa.Yk1()) != null && (interfaceC1709206fv = (InterfaceC1709206fv) completableYk1.as(C1634230sWI.LIZLLL(this))) != null) {
            interfaceC1709206fv.LIZ(new AActionS579S0100000_15(this, 5));
        }
        C0C62 c0c62LJFF2 = C309360Bxj.LJFF();
        if (c0c62LJFF2 != null && (interfaceC1702406epLJJ = c0c62LJFF2.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) behaviorSubjectLJJIIJ.as(C1634230sWI.LIZLLL(this))) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 423), 186));
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0PgC
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    this.a.onDialogShow();
                }
            });
        }
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.RR(this, new AConsumerS102S0100000_15(this, 185));
        }
        InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs2 != null) {
            interfaceC655010Pfs2.V5(this, new AObjectS153S0100000_15(this, 91));
        }
    }

    public KSongOrderSongDialog(InterfaceC655010Pfs interfaceC655010Pfs, InterfaceC654830Pfa firstLevelTabManager, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(firstLevelTabManager, "firstLevelTabManager");
        this.baseOrderSongViewModel = interfaceC655010Pfs;
        this.firstLevelTabManager = firstLevelTabManager;
        this.onDestroyCallback = function0;
        this.onOutsideClickCallback = function02;
        this.isFirstLoad = true;
        this.compositeDisposable = new CompositeDisposable();
    }
}
