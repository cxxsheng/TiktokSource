package com.bytedance.android.livesdk.gift.vs.panel.view;

import X.C079C;
import X.C07C1;
import X.C07FE;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C15979067i;
import X.C1611370rvQ;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1638160scd;
import X.C1640490sgO;
import X.C1641050shI;
import X.C1642540sjh;
import X.C1643770slg;
import X.C1644670sn8;
import X.C1644680sn9;
import X.C1645430soM;
import X.C1646440spz;
import X.C1646460sq1;
import X.C1646490sq4;
import X.C1647740ss5;
import X.C1647840ssF;
import X.C1647850ssG;
import X.C1647920ssN;
import X.C1647940ssP;
import X.C1648180ssn;
import X.C1648290ssy;
import X.C1648510stK;
import X.C1648600stT;
import X.C1648610stU;
import X.C1649910sva;
import X.C17O1;
import X.C180U;
import X.C20924216nd;
import X.C20936016pX;
import X.C21223317um;
import X.C658270Pl8;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1461790o2A;
import X.InterfaceC15980067j;
import X.InterfaceC1605870rmY;
import X.InterfaceC1616790s4A;
import X.InterfaceC1640640sgd;
import X.InterfaceC1640830sgw;
import X.InterfaceC1645700son;
import X.InterfaceC1647810ssC;
import X.InterfaceC1647820ssD;
import X.InterfaceC1648120ssh;
import X.InterfaceC1702306eo;
import X.InterfaceC20867216eR;
import X.InterfaceC918970Zue;
import X.ViewOnClickListenerC1648200ssp;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS169S0100000_32;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.android.livesdk.widget.LiveStandardSheetDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSGiftPanel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSGiftPannel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class VSGiftDialogFragmentNew extends LiveDialogFragment implements C07FE, InterfaceC1647810ssC {
    public static final C1647840ssF Companion = new Object() { // from class: X.0ssF
    };
    public static Disposable disposable;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final CompositeDisposable compositeDisposable;
    public DataCenter dataCenter;
    public boolean enableClearScreen;
    public boolean isAnchor;
    public boolean isNeedShowStatusBar;
    public LocateGiftInfo locateGiftInfo;
    public final boolean mLessHalfScreenCleanModeEnable;
    public Context outerContext;
    public long showTime;
    public C1647940ssP viewModel;
    public C1649910sva vsViewModel;

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public String getDegradeTag() {
        return "gift_panel";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/gift/vs/panel/view/VSGiftDialogFragmentNew";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "VSGiftDialogFragmentNew";
    }

    public final boolean isReplayRoom(DataCenter dataCenter) {
        return false;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final LocateGiftInfo getLocateGiftInfo() {
        return this.locateGiftInfo;
    }

    public final Context getOuterContext() {
        return this.outerContext;
    }

    public final C1647940ssP getViewModel() {
        return this.viewModel;
    }

    public final boolean isAnchor() {
        return this.isAnchor;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // X.C07FE
    public int getActualContentWidth() {
        return C1641050shI.LIZIZ(375);
    }

    private final IImageModel getMPanelMergeBgBottom() {
        IVSGiftPanel mEpisodeGiftPanel = getMEpisodeGiftPanel();
        if (mEpisodeGiftPanel != null) {
            return mEpisodeGiftPanel.getBackgroundBottom();
        }
        return null;
    }

    private final IImageModel getMPanelMergeBgTop() {
        IVSGiftPanel mEpisodeGiftPanel = getMEpisodeGiftPanel();
        if (mEpisodeGiftPanel != null) {
            return mEpisodeGiftPanel.getBackgroundTop();
        }
        return null;
    }

    private final IImageModel getMTopTitleBg() {
        IVSGiftPanel mEpisodeGiftPanel = getMEpisodeGiftPanel();
        if (mEpisodeGiftPanel != null) {
            return mEpisodeGiftPanel.getTopTitle();
        }
        return null;
    }

    private final IVSGiftPanel getMEpisodeGiftPanel() {
        IEpisodeExtraInfo episodeExtra;
        IRoom room = ((C17O1) C658270Pl8.LIZ(C17O1.class)).getRoom();
        if (room != null && (episodeExtra = room.getEpisodeExtra()) != null) {
            return episodeExtra.getVSGiftPanel();
        }
        return null;
    }

    private final boolean isClearScreenEnable() {
        if (this.mLessHalfScreenCleanModeEnable && !((InterfaceC1640830sgw) C658270Pl8.LIZ(InterfaceC1640830sgw.class)).UN()) {
            return true;
        }
        return false;
    }

    private final boolean isVSVertical() {
        if (!isVertical() && !PadConfigUtils.LIZJ() && !C1648180ssn.LIZ()) {
            return false;
        }
        return true;
    }

    private final void locateGift() {
        boolean z;
        LocateGiftInfo locateGiftInfo = this.locateGiftInfo;
        if (locateGiftInfo != null) {
            int targetPageType = locateGiftInfo.getTargetPageType();
            if (locateGiftInfo.getTargetPageType() == 0) {
                z = true;
            } else {
                z = false;
            }
            C1644670sn8.LJFF(new C1648510stK(z, targetPageType, 16));
        }
        onDialogFullyShowed();
    }

    public VSGiftDialogFragmentNew() {
        setNoTitleAndCancelOutside(true);
        this.compositeDisposable = new CompositeDisposable();
        this.mLessHalfScreenCleanModeEnable = ((Boolean) C1646440spz.LJJIJIIJI.getValue(null, C1646440spz.LIZ[32])).booleanValue();
    }

    private final void bindObservers() {
        C1644670sn8.LIZLLL("GiftListViewModel", this, new AObjectS169S0100000_32(this, 45), true);
        C1644670sn8.LIZLLL("GiftDialogViewModel", this, new AObjectS169S0100000_32(this, 46), true);
        C1644670sn8.LIZLLL("GiftTabViewModel", this, new AObjectS169S0100000_32(this, 47), true);
    }

    private final void configTitleBackground() {
        IImageModel mTopTitleBg = getMTopTitleBg();
        if (mTopTitleBg != null && mTopTitleBg.isValid()) {
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.j1m);
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            loadImageToView((HSImageView) _$_findCachedViewById(R.id.j1m), getMTopTitleBg(), 0);
        }
    }

    private final IImageModel getMIcon() {
        InterfaceC1640640sgd interfaceC1640640sgd;
        IEpisode iEpisodeSO0;
        VSGiftPannel giftPanel;
        InterfaceC1605870rmY interfaceC1605870rmYLIZ = C1640490sgO.LIZ();
        if (interfaceC1605870rmYLIZ != null && (interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LIZLLL(interfaceC1605870rmYLIZ, InterfaceC1640640sgd.class)) != null && (iEpisodeSO0 = interfaceC1640640sgd.sO0()) != null && (giftPanel = iEpisodeSO0.getGiftPanel()) != null) {
            return giftPanel.background;
        }
        return null;
    }

    private final void onDialogFullyShowed() {
        LocateGiftInfo locateGiftInfo = this.locateGiftInfo;
        if (locateGiftInfo != null) {
            C1644670sn8.LJFF(new C1647740ss5(locateGiftInfo));
        }
        LocateGiftInfo locateGiftInfo2 = this.locateGiftInfo;
        if (locateGiftInfo2 != null) {
            C1644670sn8.LJFF(new GiftStateMachineConfig.Event.LazyEvent(new C1647740ss5(locateGiftInfo2.setLocateSecond()), C1648600stT.class));
        }
    }

    private final void updateBottomSheetLayout() {
        LiveBottomSheetDialog liveBottomSheetDialog;
        View bottomSheetView;
        Dialog dialog = getDialog();
        ViewGroup.LayoutParams layoutParams = null;
        if ((dialog instanceof LiveBottomSheetDialog) && (liveBottomSheetDialog = (LiveBottomSheetDialog) dialog) != null && (bottomSheetView = liveBottomSheetDialog.getBottomSheetView()) != null) {
            bottomSheetView.setPadding(0, 0, 0, C1621630sBy.LIZJ(22.0f));
            layoutParams = bottomSheetView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = C1621630sBy.LIZJ(375.0f);
            }
        }
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = 8388613;
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = C1621630sBy.LIZJ(24.0f);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (isLandscapeScaleEnable()) {
            MatchRoomLandScapeAnimUtil.LIZ.LJI("VSGiftDialogFragmentNew");
        }
        super.dismiss();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_gift_dialog_switch", new C1647850ssG((int) UIUtils.dip2Px(this.outerContext, 0.0f), false));
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        if (isLandscapeScaleEnable()) {
            MatchRoomLandScapeAnimUtil.LIZ.LJI("VSGiftDialogFragmentNew");
        }
        super.dismissAllowingStateLoss();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_gift_dialog_switch", new C1647850ssG((int) UIUtils.dip2Px(this.outerContext, 0.0f), false));
        }
    }

    public final boolean isLandscapeScaleEnable() {
        if (!((C07C1) C1646460sq1.LJIIL.getValue(null, C1646460sq1.LIZ[10])).LJIILIIL()) {
            if (!PadConfigUtils.LIZJ() && !C1648180ssn.LIZ() && OrientationUtils.LJIIL()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_gift_dialog_switch", new C1647850ssG((int) UIUtils.dip2Px(getContext(), 0.0f), false));
        }
        C1644670sn8.LJFF(new C1644680sn9(0L, 7));
        return super.onBackPressed();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.enableClearScreen) {
            ((InterfaceC1647820ssD) C658270Pl8.LIZ(InterfaceC1647820ssD.class)).exitCleanScreen(6);
            C21223317um.LIZ("VSGiftDialogFragmentNew", "Exit less half screen clean mode when views of dialog are destroyed");
        }
        C1644670sn8.LJ(this);
        this.compositeDisposable.clear();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        InterfaceC1616790s4A<Unit> interfaceC1616790s4ATl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        super.onResume();
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1616790s4ATl1 = giftContextLIZIZ.tl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ATl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 451), 248))) != null) {
            this.compositeDisposable.add(disposableSubscribe);
        }
    }

    private final void loadWidget() {
        boolean z;
        C180U value;
        InterfaceC1702306eo<C180U> interfaceC1702306eoXl1;
        IImageModel mPanelMergeBgTop;
        InterfaceC1162304Zu interfaceC1162304Zu;
        WidgetManager widgetManagerOf = WidgetManager.of(this, getView());
        widgetManagerOf.setDataCenter(this.dataCenter);
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) giftContextLIZIZ.N.LIZ(giftContextLIZIZ, GiftContext.p2[46])) != null) {
            interfaceC1162304Zu.setValue(Boolean.TRUE);
        }
        C1647940ssP c1647940ssP = this.viewModel;
        if (c1647940ssP != null) {
            ViewOnClickListenerC1648200ssp viewOnClickListenerC1648200ssp = new ViewOnClickListenerC1648200ssp(c1647940ssP);
            viewOnClickListenerC1648200ssp.q = this;
            IImageModel mTopTitleBg = getMTopTitleBg();
            boolean z2 = true;
            if (mTopTitleBg != null && mTopTitleBg.isValid()) {
                z = true;
            } else {
                z = false;
            }
            viewOnClickListenerC1648200ssp.r = z;
            widgetManagerOf.load(R.id.jy1, viewOnClickListenerC1648200ssp);
            VSGiftListWidgetNew vSGiftListWidgetNew = new VSGiftListWidgetNew(c1647940ssP, this.vsViewModel);
            IImageModel mPanelMergeBgBottom = getMPanelMergeBgBottom();
            if (mPanelMergeBgBottom == null || !mPanelMergeBgBottom.isValid() || (mPanelMergeBgTop = getMPanelMergeBgTop()) == null || !mPanelMergeBgTop.isValid()) {
                z2 = false;
            }
            vSGiftListWidgetNew.k = z2;
            widgetManagerOf.load(R.id.j0y, vSGiftListWidgetNew);
            GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ2 != null && (interfaceC1702306eoXl1 = giftContextLIZIZ2.xl1()) != null) {
                value = interfaceC1702306eoXl1.getValue();
            } else {
                value = null;
            }
            widgetManagerOf.load(R.id.jy_, value);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void syncList() {
        /*
            r11 = this;
            X.0ssU r7 = new X.0ssU
            com.bytedance.android.live.base.model.user.IBaseUser r9 = X.C1648290ssy.LJIIZILJ()
            java.lang.String r0 = "toUser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            kotlin.properties.ReadOnlyProperty r2 = X.C1646450sq0.LJIIIIZZ
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C1646450sq0.LIZ
            r0 = 7
            r0 = r1[r0]
            r8 = 0
            java.lang.Object r0 = r2.getValue(r8, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r6 = 1
            r5 = 0
            if (r0 == 0) goto Lad
            com.bytedance.android.live.base.model.user.IBaseUser r0 = X.C1648290ssy.LJIIZILJ()
            boolean r0 = X.C1641980sin.LJIIL(r0)
            if (r0 != 0) goto L6f
            com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt r0 = com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt.LIZ
            r0.getClass()
            java.lang.Class<X.0slg> r0 = X.C1643770slg.class
            X.06Cg r10 = X.C1486800ogV.LIZ(r0)
            X.0slg r10 = (X.C1643770slg) r10
            boolean r0 = com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt.LJIJJLI()
            if (r0 != 0) goto Lc4
            X.067i r0 = X.InterfaceC15980067j.LJJLIL
            r0.getClass()
            X.07bQ r1 = X.C15979067i.LIZ()
            java.lang.Class<X.0sjM> r0 = X.InterfaceC1642330sjM.class
            X.0frc r0 = X.C1486800ogV.LJ(r1, r0)
            X.0sjM r0 = (X.InterfaceC1642330sjM) r0
            if (r0 == 0) goto Lad
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r0.k6()
            if (r0 == 0) goto Lad
            r3 = 0
            long r1 = r0.getId()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lad
            X.0slZ r0 = r10.b()
            java.util.List<com.bytedance.android.livesdk.gift.model.IGiftPage> r0 = r0.LIZ
            if (r0 == 0) goto Lad
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lad
        L6f:
            com.bytedance.android.live.base.model.user.IBaseUser r0 = X.C1648290ssy.LJIIZILJ()
            boolean r0 = X.C1641980sin.LJIIL(r0)
            if (r0 == 0) goto Lc2
            com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt r0 = com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt.LIZ
            long r3 = X.C1641980sin.LJ(r9)
            r0.getClass()
            com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope r2 = X.C1650630swk.LIZIZ()
            if (r2 == 0) goto L93
            com.bytedance.android.scope.ScopeManager r1 = com.bytedance.android.scope.ScopeManager.LIZ
            java.lang.Class<X.0sia> r0 = X.C1641850sia.class
            r1.getClass()
            java.lang.Object r8 = com.bytedance.android.scope.ScopeManager.LJFF(r2, r0)
        L93:
            X.0sia r8 = (X.C1641850sia) r8
            if (r8 == 0) goto Lb5
            boolean r0 = com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt.LJIJJLI()
            if (r0 != 0) goto Lb5
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            java.util.List r0 = r8.LIZIZ(r0)
            boolean r0 = r0.isEmpty()
        La9:
            r0 = r0 ^ 1
            if (r0 != 0) goto Lc2
        Lad:
            r0 = 3
            r7.<init>(r5, r6, r0, r5)
            X.C1644670sn8.LJFF(r7)
            return
        Lb5:
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            java.util.List r0 = com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt.LJIIZILJ(r0)
            boolean r0 = r0.isEmpty()
            goto La9
        Lc2:
            r6 = 0
            goto Lad
        Lc4:
            X.0sjM r0 = com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt.LJIJJLI()
            if (r0 == 0) goto Lad
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r0.k6()
            if (r0 == 0) goto Lad
            long r3 = r0.getId()
            long r1 = com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt.LJIILL
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lad
            boolean r0 = com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt.LJJII()
            if (r0 == 0) goto Lad
            goto L6f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.vs.panel.view.VSGiftDialogFragmentNew.syncList():void");
    }

    private final void configRootBackground() {
        boolean z;
        HSImageView hSImageView;
        InterfaceC1640640sgd interfaceC1640640sgd;
        IEpisode iEpisodeSO0;
        VSGiftPannel giftPanel;
        List<String> list;
        int size;
        float[] fArr;
        IImageModel mPanelMergeBgTop;
        if (!isVSVertical()) {
            return;
        }
        IImageModel mPanelMergeBgBottom = getMPanelMergeBgBottom();
        if (mPanelMergeBgBottom != null && mPanelMergeBgBottom.isValid()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (mPanelMergeBgTop = getMPanelMergeBgTop()) != null && mPanelMergeBgTop.isValid()) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.j1q);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(8);
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.j1g);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setVisibility(0);
            }
            loadImageToView((HSImageView) _$_findCachedViewById(R.id.j1h), getMPanelMergeBgBottom(), null);
            loadImageToView((HSImageView) _$_findCachedViewById(R.id.j1i), getMPanelMergeBgTop(), 0);
            return;
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.j1g);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setVisibility(8);
        }
        InterfaceC1605870rmY interfaceC1605870rmYLIZ = C1640490sgO.LIZ();
        if (interfaceC1605870rmYLIZ != null && (interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LIZLLL(interfaceC1605870rmYLIZ, InterfaceC1640640sgd.class)) != null && (iEpisodeSO0 = interfaceC1640640sgd.sO0()) != null && (giftPanel = iEpisodeSO0.getGiftPanel()) != null && (list = giftPanel.colors) != null && (!list.isEmpty())) {
            if (list.size() >= 3) {
                size = 3;
            } else {
                size = list.size();
            }
            List<String> listSubList = list.subList(0, size);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
            Iterator<T> it = listSubList.iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) it.next())));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.vs.pa.v.vsg1", "conrooba", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            if (!arrayList.isEmpty() && arrayList.size() != 1) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColors(CollectionsKt___CollectionsKt.toIntArray(arrayList));
                if (!PadConfigUtils.LIZJ() && !C1648180ssn.LIZ()) {
                    float f = 8;
                    fArr = new float[]{C1641050shI.LIZ(f), C1641050shI.LIZ(f), C1641050shI.LIZ(f), C1641050shI.LIZ(f), 0.0f, 0.0f, 0.0f, 0.0f};
                } else {
                    float f2 = 8;
                    fArr = new float[]{C1641050shI.LIZ(f2), C1641050shI.LIZ(f2), C1641050shI.LIZ(f2), C1641050shI.LIZ(f2), C1641050shI.LIZ(f2), C1641050shI.LIZ(f2), C1641050shI.LIZ(f2), C1641050shI.LIZ(f2)};
                }
                gradientDrawable.setCornerRadii(fArr);
                gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
                View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.j1q);
                if (view_$_findCachedViewById4 != null) {
                    view_$_findCachedViewById4.setBackground(gradientDrawable);
                    return;
                }
                return;
            }
            return;
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.j1q);
        if ((view_$_findCachedViewById5 instanceof HSImageView) && (hSImageView = (HSImageView) view_$_findCachedViewById5) != null) {
            loadImageToView(hSImageView, getMIcon(), null);
        }
    }

    public final void setAnchor(boolean z) {
        this.isAnchor = z;
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    public final void setLocateGiftInfo(LocateGiftInfo locateGiftInfo) {
        this.locateGiftInfo = locateGiftInfo;
    }

    public final void setOuterContext(Context context) {
        this.outerContext = context;
    }

    public final void setViewModel(C1647940ssP c1647940ssP) {
        this.viewModel = c1647940ssP;
    }

    public final boolean isOldVsRoom(DataCenter dataCenter) {
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
        if (interfaceC1640640sgd != null) {
            return interfaceC1640640sgd.Cs();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context;
        if (C1648180ssn.LIZIZ() && (context = getContext()) != null) {
            return new LiveStandardSheetDialog(context, true, false, true, false);
        }
        return super.onCreateDialog(bundle);
    }

    @Override // X.InterfaceC1647810ssC
    public void onPanelPagesSynced(List<? extends IGiftPage> list) {
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.j1m);
        if (imageView != null) {
            int i = 0;
            if (list != null && list.size() > 1) {
                i = 8;
            }
            imageView.setVisibility(i);
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void handleState(InterfaceC1648120ssh interfaceC1648120ssh) {
        int iLIZJ;
        int iLIZJ2;
        IRoom iRoomLJ;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iRoomLJ = C079C.LJ(dataCenter)) != null && iRoomLJ.isVsLive() && ((Boolean) C1646490sq4.LJ.getValue(null, C1646490sq4.LIZ[3])).booleanValue()) {
            return;
        }
        if (interfaceC1648120ssh instanceof C1648610stU) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.j1q);
            if (view_$_findCachedViewById != null) {
                iLIZJ2 = view_$_findCachedViewById.getHeight();
            } else {
                iLIZJ2 = C1621630sBy.LIZJ(350.0f);
            }
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("cmd_gift_dialog_switch", new C1647850ssG(iLIZJ2, true));
                return;
            }
            return;
        }
        if (!(interfaceC1648120ssh instanceof C1648600stT)) {
            return;
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.j1q);
        if (view_$_findCachedViewById2 != null) {
            iLIZJ = view_$_findCachedViewById2.getHeight();
        } else {
            iLIZJ = C1621630sBy.LIZJ(350.0f);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 == null) {
            return;
        }
        dataCenter3.lambda$put$1("cmd_gift_dialog_switch", new C1647850ssG(iLIZJ, true));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Window window2;
        ViewGroup.LayoutParams layoutParams3 = null;
        try {
            Dialog dialog = getDialog();
            if (dialog != null && (window2 = dialog.getWindow()) != null) {
                window2.setDimAmount(0.0f);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.vs.pa.v.vsg1", "oaccr", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request feature before set content, ");
            sb.append(e.getMessage());
            C21223317um.LIZJ(4, "VSGiftDialogFragmentNew", StringBuilderCache.release(sb), null);
        }
        super.onActivityCreated(bundle);
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            window = dialog2.getWindow();
        } else {
            window = null;
        }
        boolean zLIZIZ = DigHoleScreenUtil.LIZIZ(getContext(), isVertical(), this.isAnchor);
        if (window != null) {
            if (!isVertical() || (!this.isAnchor && !zLIZIZ)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            }
            if (isVertical()) {
                window.setGravity(80);
            } else {
                window.setGravity(8388613);
            }
            window.setSoftInputMode(48);
            if (PadConfigUtils.LIZJ()) {
                setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0ssL
                    @Override // X.InterfaceC1461790o2A
                    public final /* synthetic */ boolean LIZ(int i) {
                        return true;
                    }

                    @Override // X.InterfaceC1461790o2A
                    public final boolean LIZIZ() {
                        return true;
                    }
                });
                PadConfigUtils.LIZJ();
                return;
            }
            if (this.isNeedShowStatusBar) {
                window.setLayout(-1, -2);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = C1621630sBy.LJJI();
                attributes.height = C1621630sBy.LJIL() - C1621630sBy.LJJII();
                window.setAttributes(attributes);
                View view = getView();
                if (view != null) {
                    layoutParams2 = view.getLayoutParams();
                } else {
                    layoutParams2 = null;
                }
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    View view2 = getView();
                    if (view2 != null && (layoutParams3 = view2.getLayoutParams()) != null) {
                        layoutParams3.height = C1621630sBy.LJIL() - C1621630sBy.LJJII();
                    }
                    View view3 = getView();
                    if (view3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams3);
                    }
                }
            } else {
                window.setLayout(-1, -1);
                View view4 = getView();
                if (view4 != null) {
                    layoutParams = view4.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    View view5 = getView();
                    if (view5 != null && (layoutParams3 = view5.getLayoutParams()) != null) {
                        layoutParams3.height = C1621630sBy.LJIIZILJ(getActivity());
                    }
                    View view6 = getView();
                    if (view6 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams3);
                    }
                }
            }
        }
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0ssM
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean zBooleanValue;
        boolean z;
        boolean z2;
        long roomIdExt;
        int i;
        Boolean bool;
        super.onCreate(bundle);
        DataCenter dataCenter = this.dataCenter;
        boolean z3 = true;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        int i2 = 0;
        if (zBooleanValue && !C1648180ssn.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        setVertical(z);
        if (isVertical() && (this.isAnchor || DigHoleScreenUtil.LIZIZ(getContext(), isVertical(), this.isAnchor))) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isNeedShowStatusBar = z2;
        if (isVertical()) {
            if (this.isNeedShowStatusBar) {
                i = R.style.__res_0x7f120be1;
            } else {
                i = R.style.__res_0x7f120bdd;
            }
            setStyle(1, i);
        } else {
            setStyle(1, R.style.__res_0x7f120bdf);
        }
        Context context = this.outerContext;
        if (context instanceof FragmentActivity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.vsViewModel = (C1649910sva) ViewModelProviders.of((FragmentActivity) context).get(C1649910sva.class);
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null) {
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
                if (interfaceC1640640sgd == null || !interfaceC1640640sgd.Hj()) {
                    z3 = false;
                }
                long id = 0;
                if (z3) {
                    C1649910sva c1649910sva = this.vsViewModel;
                    if (c1649910sva != null) {
                        Episode episodeUV0 = interfaceC1640640sgd.UV0();
                        if (episodeUV0 != null) {
                            roomIdExt = episodeUV0.getRoomIdExt();
                        } else {
                            roomIdExt = 0;
                        }
                        Episode episodeUV02 = interfaceC1640640sgd.UV0();
                        if (episodeUV02 != null) {
                            id = episodeUV02.getIdExt();
                        }
                        c1649910sva.Yk1(64, roomIdExt, id);
                    }
                } else {
                    if (GiftUtilsKt.LJIJ()) {
                        i2 = 32;
                    } else if (GiftUtilsKt.LJIJI()) {
                        i2 = 16;
                    }
                    C1649910sva c1649910sva2 = this.vsViewModel;
                    if (c1649910sva2 != null) {
                        IRoom iRoomLJIIIIZZ = GiftUtilsKt.LJIIIIZZ();
                        if (iRoomLJIIIIZZ != null) {
                            id = iRoomLJIIIIZZ.getId();
                        }
                        c1649910sva2.Yk1(i2, id, 0L);
                    }
                }
                Disposable disposable2 = disposable;
                if (disposable2 != null && !disposable2.isDisposed()) {
                    disposable2.dispose();
                }
                Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1647920ssN.class);
                Context context2 = this.outerContext;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                disposable = ((InterfaceC918970Zue) observableLIZIZ.as(C1634230sWI.LJ((FragmentActivity) context2))).LIZJ(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, dataCenter2, 141), 248), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(148), 248));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        String value;
        Integer numValueOf;
        InterfaceC1162204Zt<C1642540sjh> interfaceC1162204ZtGl1;
        C1642540sjh value2;
        InterfaceC1162204Zt<C1642540sjh> interfaceC1162204ZtGl12;
        C1642540sjh value3;
        InterfaceC1162204Zt<String> interfaceC1162204ZtMl1;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        long j = this.showTime;
        DataCenter dataCenter = this.dataCenter;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("stay_duration", String.valueOf((System.currentTimeMillis() - j) / 1000));
        IGiftPage iGiftPageLJI = C1648290ssy.LJI();
        if (iGiftPageLJI != null) {
            linkedHashMap.put("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(iGiftPageLJI.getPageType()));
        }
        linkedHashMap.put("tab_location", String.valueOf(C1648290ssy.LJII() + 1));
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ == null || (interfaceC1162204ZtMl1 = giftContextLIZIZ.ml1()) == null || (value = interfaceC1162204ZtMl1.getValue()) == null) {
            value = "";
        }
        linkedHashMap.put("gift_dialog_request_id", value);
        GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
        Integer numValueOf2 = null;
        if (giftContextLIZIZ2 != null && (interfaceC1162204ZtGl12 = giftContextLIZIZ2.Gl1()) != null && (value3 = interfaceC1162204ZtGl12.getValue()) != null) {
            numValueOf = Integer.valueOf(value3.LIZ);
        } else {
            numValueOf = null;
        }
        linkedHashMap.put("start_row_location", String.valueOf(numValueOf));
        GiftContext giftContextLIZIZ3 = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ3 != null && (interfaceC1162204ZtGl1 = giftContextLIZIZ3.Gl1()) != null && (value2 = interfaceC1162204ZtGl1.getValue()) != null) {
            numValueOf2 = Integer.valueOf(value2.LIZIZ);
        }
        linkedHashMap.put("end_row_location", String.valueOf(numValueOf2));
        linkedHashMap.put("tab_leave_scene", C1645430soM.LIZ(dataCenter));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_tab_leave", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        super.show(manager, str);
        this.showTime = System.currentTimeMillis();
        boolean zIsClearScreenEnable = isClearScreenEnable();
        this.enableClearScreen = zIsClearScreenEnable;
        if (zIsClearScreenEnable) {
            ((InterfaceC1647820ssD) C658270Pl8.LIZ(InterfaceC1647820ssD.class)).enterCleanScreen(6);
            C21223317um.LIZ("VSGiftDialogFragmentNew", "Enter less half screen clean mode when dialog is showed");
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View view_$_findCachedViewById;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        if (isLandscapeScaleEnable()) {
            MatchRoomLandScapeAnimUtil.LIZ.getClass();
            MatchRoomLandScapeAnimUtil.LJIJJ("VSGiftDialogFragmentNew", this, -1);
        }
        super.onViewCreated(view, bundle);
        if (this.viewModel == null) {
            dismissAllowingStateLoss();
            return;
        }
        if (!isVertical()) {
            if (PadConfigUtils.LIZJ()) {
                PadConfigUtils.LIZJ();
            } else if (!C1648180ssn.LIZ()) {
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
                if (interfaceC1640640sgd != null && interfaceC1640640sgd.Hj()) {
                    View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.j06);
                    if (view_$_findCachedViewById2 != null) {
                        C1638160scd.LIZJ(view_$_findCachedViewById2, C1641050shI.LIZIZ(600));
                    }
                    View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.j06);
                    if (view_$_findCachedViewById3 != null) {
                        view_$_findCachedViewById3.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086599));
                    }
                }
            }
        }
        Context context = this.outerContext;
        if ((context instanceof FragmentActivity) && context != null) {
            View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.space);
            if (view_$_findCachedViewById4 != null) {
                view_$_findCachedViewById4.setVisibility(0);
            }
            View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.dkl);
            if (view_$_findCachedViewById5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById5, new View.OnClickListener() { // from class: X.0LbC
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, ViewOnClickListenerC550190LbC.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC550190LbC viewOnClickListenerC550190LbC, View view2) {
                        String simpleName;
                        viewOnClickListenerC550190LbC.getClass();
                        C1644670sn8.LJFF(new C1644680sn9(0L, 7));
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC550190LbC.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.vs.pa.v.VSGiftDialogFragmentNew$onViewCreated$1$1", "com_bytedance_android_livesdk_gift_vs_panel_view_VSGiftDialogFragmentNew$onViewCreated$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.j0_);
            if (view_$_findCachedViewById6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById6, new View.OnClickListener() { // from class: X.0LbD
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, ViewOnClickListenerC550200LbD.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC550200LbD viewOnClickListenerC550200LbD, View view2) {
                        String simpleName;
                        viewOnClickListenerC550200LbD.getClass();
                        C1644670sn8.LJFF(new C1644680sn9(0L, 7));
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC550200LbD.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.vs.pa.v.VSGiftDialogFragmentNew$onViewCreated$1$2", "com_bytedance_android_livesdk_gift_vs_panel_view_VSGiftDialogFragmentNew$onViewCreated$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            if (!PadConfigUtils.LIZJ() && !C1648180ssn.LIZ() && OrientationUtils.LJIIL() && (view_$_findCachedViewById = _$_findCachedViewById(R.id.j06)) != null && (layoutParams = view_$_findCachedViewById.getLayoutParams()) != null) {
                layoutParams.width = (int) C1621630sBy.LIZIZ(375.0f);
            }
            configRootBackground();
            configTitleBackground();
            bindObservers();
            syncList();
            loadWidget();
            locateGift();
            return;
        }
        dismissAllowingStateLoss();
    }

    private final void loadImageToView(HSImageView hSImageView, IImageModel iImageModel, Integer num) {
        if (hSImageView == null) {
            return;
        }
        boolean zLIZJ = PadConfigUtils.LIZJ();
        int iIntValue = R.drawable.__res_0x7f0865a7;
        if (!zLIZJ && !C1648180ssn.LIZ()) {
            if (num != null) {
                iIntValue = num.intValue();
            }
            ImageUtil.LJIIJJI(hSImageView, iImageModel, iIntValue, 8.0f, 8.0f, 0.0f, 0.0f);
        } else {
            if (num != null) {
                iIntValue = num.intValue();
            }
            ImageUtil.loadImageWithRadius(hSImageView, iImageModel, iIntValue, 8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (!PadConfigUtils.LIZJ() && !C1648180ssn.LIZ()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4355, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4356, viewGroup, false);
    }
}
