package com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen;

import X.C04O4;
import X.C04QB;
import X.C060M;
import X.C060N;
import X.C060O;
import X.C061K;
import X.C063J;
import X.C06EV;
import X.C06OO;
import X.C06WD;
import X.C06WE;
import X.C1486070ofK;
import X.C1526305rW;
import X.C1529205rz;
import X.C1530405sB;
import X.C1534205sn;
import X.C1550505vQ;
import X.C1557505wY;
import X.C1558905wm;
import X.C1572805z1;
import X.C1628130sMS;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C1639130seC;
import X.C289910BHu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1485280oe3;
import X.InterfaceC1540405tn;
import X.InterfaceC1549305vE;
import X.InterfaceC1549905vK;
import X.InterfaceC1554905w8;
import X.InterfaceC1558005wd;
import X.InterfaceC1558805wl;
import X.InterfaceC1560205wz;
import X.InterfaceC1560405x1;
import X.InterfaceC1572905z2;
import X.InterfaceC918970Zue;
import X.ViewOnClickListenerC1960807fP;
import Y.ACListenerS16S0200000_2;
import Y.AConsumerS91S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import com.bytedance.android.livesdk.chatroom.clearscreen.IClearScreenManager;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.event.InterAlphaEvent;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils;
import com.bytedance.android.livesdk.event.BarrageCleanScreenEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils;
import com.bytedance.android.livesdk.viewmodel.DrawCleanScreenViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ClearScreenCompositeWidget extends MiddlewareRoomWidget implements InterfaceC1549305vE, InterfaceC1558005wd, Observer<KVData> {
    public InterfaceC1540405tn b;
    public InterfaceC1558805wl c;
    public InterfaceC1554905w8 d;
    public final int a = CameraPositionSearchWaitTime.DEFAULT;
    public final CompositeDisposable e = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public void pp0() {
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    public void tO() {
    }

    public void th(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    public void zk0(int i) {
    }

    public final RoomContext Jg() {
        MiddlewareRoomContext middlewareRoomContext = getMiddlewareRoomContext();
        if (middlewareRoomContext instanceof RoomContext) {
            return (RoomContext) middlewareRoomContext;
        }
        return null;
    }

    public final View Kg() {
        InterfaceC1558805wl interfaceC1558805wl = this.c;
        if (interfaceC1558805wl != null) {
            return interfaceC1558805wl.jf0();
        }
        return null;
    }

    public final Room getRoom() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            return DataCenterExtensionsKt.room(dataCenter);
        }
        return null;
    }

    public final boolean isAnchor() {
        InterfaceC1540405tn interfaceC1540405tn = this.b;
        if (interfaceC1540405tn != null) {
            return interfaceC1540405tn.LP0();
        }
        return false;
    }

    public void MF() {
        RxBus.LIZJ().LIZ(new ToolbarClearScreenEvent(false, false));
        C06WE.LIZ.LIZ(ClearScreenConst$InteractType.AUDIENCE_PS_CONFIG_DIALOG_SHOW);
    }

    public final boolean isHideInteractLayout() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && ((Boolean) dataCenter.get("DATA_IS_HIDE_INTERACTION", (String) Boolean.FALSE)).booleanValue()) {
            return true;
        }
        return false;
    }

    public final boolean isPortraitView() {
        InterfaceC1540405tn interfaceC1540405tn = this.b;
        if (interfaceC1540405tn != null && interfaceC1540405tn.LP0()) {
            return true;
        }
        InterfaceC1540405tn interfaceC1540405tn2 = this.b;
        if (interfaceC1540405tn2 != null && interfaceC1540405tn2.isAudiencePortrait()) {
            return true;
        }
        return false;
    }

    public void rP() {
        C06WE.LIZ.LIZIZ(C061K.LIZ);
        RxBus.LIZJ().LIZ(new ToolbarClearScreenEvent(true, false));
    }

    @Override // X.InterfaceC1558005wd
    public final void t3() {
        View viewZe1;
        View rootView;
        InterfaceC1558805wl interfaceC1558805wl = this.c;
        if (interfaceC1558805wl != null && (rootView = interfaceC1558805wl.getRootView()) != null) {
            rootView.setAlpha(1.0f);
        }
        InterfaceC1558805wl interfaceC1558805wl2 = this.c;
        if (interfaceC1558805wl2 != null && (viewZe1 = interfaceC1558805wl2.Ze1()) != null) {
            viewZe1.setVisibility(8);
        }
        ALogger.i("ClearScreenCompositeWidget", "hideInteractionAlpha");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        super.onDestroy();
        if (isHideInteractLayout() && !CleanScreenABUtils.enableNewClear(Boolean.valueOf(isAnchor()))) {
            String str = C1534205sn.LIZ;
            C06WD.LIZ("exit_room");
        }
        C04O4.LIZJ("AbsInteractionFragment_onDestroy", false);
        C1633706Lc.LIZLLL(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZIZ(InterfaceC1549305vE.class);
        }
        this.e.dispose();
        this.dataCenter.removeObserver(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_all_widget_loaded", Boolean.FALSE);
        }
        this.b = null;
        this.c = null;
        this.d = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        InterfaceC1540405tn interfaceC1540405tnLIZIZ;
        InterfaceC1558805wl interfaceC1558805wlLJI;
        InterfaceC1554905w8 interfaceC1554905w8LIZ;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        InterfaceC1549905vK interfaceC1549905vKLIZJ;
        PropertyOwner propertyOwnerFy0;
        Disposable disposableSubscribe;
        DataCenter dataCenter;
        boolean z;
        Bundle bundleD70;
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        String string;
        InterfaceC1540405tn interfaceC1540405tn;
        Bundle bundleD702;
        Bundle bundle;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        LayerContext componentContext = getComponentContext();
        String currentUserIdStr = null;
        if (componentContext != null) {
            interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(componentContext);
        } else {
            interfaceC1540405tnLIZIZ = null;
        }
        this.b = interfaceC1540405tnLIZIZ;
        LayerContext componentContext2 = getComponentContext();
        if (componentContext2 != null) {
            interfaceC1558805wlLJI = C1572805z1.LJI(componentContext2);
        } else {
            interfaceC1558805wlLJI = null;
        }
        this.c = interfaceC1558805wlLJI;
        LayerContext componentContext3 = getComponentContext();
        if (componentContext3 != null) {
            interfaceC1554905w8LIZ = C1572805z1.LIZ(componentContext3);
        } else {
            interfaceC1554905w8LIZ = null;
        }
        this.d = interfaceC1554905w8LIZ;
        IClearScreenManager.Companion.setInst(C06WE.LIZ);
        if (isAnchor() || !isPortraitView()) {
            ClearScreenUtils.LJIIZILJ(false);
        }
        Room room = getRoom();
        if (room != null && (dataCenter = this.dataCenter) != null) {
            Boolean bool = (Boolean) dataCenter.get("IS_MERGE_WIDGET_ENTER", (String) Boolean.FALSE);
            if (bool.booleanValue() && (interfaceC1540405tn = this.b) != null && (bundleD702 = interfaceC1540405tn.D70()) != null && (bundle = bundleD702.getBundle("MERGE_WIDGET_ENTER_BUNDLE")) != null) {
                z = bundle.getBoolean("MERGE_ENTER_DONT_HIDE_INTERACT", false);
            } else {
                z = false;
            }
            if (bool.booleanValue()) {
                C1557505wY c1557505wY = C1557505wY.LIZ;
                Boolean bool2 = C1557505wY.LJII;
                if ((bool2 == null || !bool2.booleanValue()) && !z) {
                    InterfaceC1540405tn interfaceC1540405tn2 = this.b;
                    if (interfaceC1540405tn2 != null) {
                        bundleD70 = interfaceC1540405tn2.D70();
                    } else {
                        bundleD70 = null;
                    }
                    String str = "";
                    if (bundleD70 != null && (string = bundleD70.getString("click_method", "")) != null) {
                        str = string;
                    }
                    String strValueOf = String.valueOf(room.getRoomId());
                    C04QB hostService = TTLiveSDKContext.getHostService();
                    if (hostService != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null) {
                        currentUserIdStr = ((UserCenter) interfaceC1485280oe3LJIIIIZZ).getCurrentUserIdStr();
                    }
                    ie(0.0f);
                    c1557505wY.LIZJ(str, strValueOf, room.getAnchorId(), currentUserIdStr, this);
                }
            }
        }
        registerRxBus(C1530405sB.class, new AConsumerS91S0100000_3(this, 289));
        registerRxBus(C1529205rz.class, new AConsumerS91S0100000_3(this, 290));
        registerRxBus(C063J.class, new AConsumerS91S0100000_3(this, 291));
        ((InterfaceC918970Zue) RxBus.LIZJ().registerCurrently(ToolbarClearScreenEvent.class).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 292));
        registerRxBus(C060M.class, new AConsumerS91S0100000_3(this, 293));
        if (CleanScreenABUtils.LIZ()) {
            ((InterfaceC918970Zue) RxBus.LIZJ().registerCurrently(InterAlphaEvent.class).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 294));
        } else {
            registerRxBus(InterAlphaEvent.class, new AConsumerS91S0100000_3(this, 295));
        }
        registerRxBus(C060N.class, new AConsumerS91S0100000_3(this, 296));
        registerRxBus(BarrageCleanScreenEvent.class, new AConsumerS91S0100000_3(this, 297));
        InterfaceC1540405tn interfaceC1540405tn3 = this.b;
        if (interfaceC1540405tn3 != null && interfaceC1540405tn3.LP0()) {
            registerRxBus(C060O.class, new AConsumerS91S0100000_3(this, 288));
        }
        this.dataCenter.observeForever("cmd_p2_widget_loaded", this);
        LayerContext componentContext4 = getComponentContext();
        if (componentContext4 != null && (interfaceC1549905vKLIZJ = C1572805z1.LIZJ(componentContext4)) != null && (propertyOwnerFy0 = interfaceC1549905vKLIZJ.Fy0()) != null && (disposableSubscribe = propertyOwnerFy0.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 521), 298))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.e);
        }
        LayerContext componentContext5 = getComponentContext();
        if (componentContext5 != null && (interfaceC1572905z2LIZ = componentContext5.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZ(InterfaceC1549305vE.class, this);
        }
    }

    public final void onEvent(C1530405sB c1530405sB) {
        c1530405sB.getClass();
        Lg(false, false, false);
    }

    public final void onEvent(C060M c060m) {
        if (c060m != null && !c060m.LIZ) {
            Ig(false, c060m.LIZIZ);
        }
    }

    @Override // X.InterfaceC1549305vE
    public final void Ok1(boolean z) {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("DATA_IS_HIDE_INTERACTION", Boolean.valueOf(z));
            ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
            if (iLinkServiceExternal != null) {
                iLinkServiceExternal.updateInteractLayoutShow(z);
            }
            C04O4.LIZJ("setHideInteractLayout", z);
        }
    }

    public final void onEvent(C063J c063j) {
        InterfaceC1540405tn interfaceC1540405tn = this.b;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0()) {
            Lg(c063j.LIZ, true, false);
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        String key;
        RoomContext roomContextJg;
        InterfaceC1162704Zy<DrawCleanScreenViewModel> interfaceC1162704ZyDo1;
        DrawCleanScreenViewModel value;
        InterfaceC1540405tn interfaceC1540405tn = this.b;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0() && kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 1440046856 && key.equals("cmd_p2_widget_loaded") && (roomContextJg = Jg()) != null && (interfaceC1162704ZyDo1 = roomContextJg.do1()) != null && (value = interfaceC1162704ZyDo1.getValue()) != null) {
            value.Yk1("cmd_p2_widget_loaded");
        }
    }

    public final void onEvent(InterAlphaEvent interAlphaEvent) {
        View rootView;
        InterfaceC1558805wl interfaceC1558805wl = this.c;
        if (interfaceC1558805wl != null && (rootView = interfaceC1558805wl.getRootView()) != null && interAlphaEvent != null) {
            float factor = 1 - interAlphaEvent.getFactor();
            if (factor < 0.0f) {
                factor = 0.0f;
            }
            if (factor > 1.0f) {
                factor = 1.0f;
            }
            rootView.setAlpha(factor);
            if (Math.abs(interAlphaEvent.getFactor() - 1.0f) < 1.0E-5f) {
                rootView.setVisibility(8);
            } else {
                rootView.setVisibility(0);
            }
        }
    }

    @Override // X.InterfaceC1558005wd
    public final void ie(float f) {
        View rootView;
        InterfaceC1558805wl interfaceC1558805wl = this.c;
        View viewZe1 = null;
        if (interfaceC1558805wl != null) {
            rootView = interfaceC1558805wl.getRootView();
        } else {
            rootView = null;
        }
        InterfaceC1558805wl interfaceC1558805wl2 = this.c;
        if (interfaceC1558805wl2 != null) {
            viewZe1 = interfaceC1558805wl2.Ze1();
        }
        Room room = getRoom();
        if (rootView != null) {
            rootView.setAlpha(f);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setInteractionAlpha alpha=");
            sb.append(f);
            ALogger.i("ClearScreenCompositeWidget", StringBuilderCache.release(sb));
            if (viewZe1 != null) {
                viewZe1.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewZe1, new ACListenerS16S0200000_2(viewZe1, room, 124));
            }
        }
    }

    public final void onEvent(BarrageCleanScreenEvent barrageCleanScreenEvent) {
        Lg(barrageCleanScreenEvent.isClear(), false, true);
        if (this.dataCenter != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEvent BarrageCleanScreenEvent, isClear: ");
            sb.append(barrageCleanScreenEvent.isClear());
            ALogger.i("ClearScreenCompositeWidget", StringBuilderCache.release(sb));
            C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(this.dataCenter.hashCode()));
            if (c1631206KdLIZ != null) {
                c1631206KdLIZ.LIZIZ(barrageCleanScreenEvent);
            }
        }
    }

    public final void onEvent(C060N c060n) {
        C1631206Kd c1631206KdLIZ;
        Lg(c060n.LIZ, false, true);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(dataCenter.hashCode()))) != null) {
            c1631206KdLIZ.LIZIZ(c060n);
        }
    }

    public void onEvent(ToolbarClearScreenEvent t2) {
        Element<?> elementAd0;
        InterfaceC1560205wz interfaceC1560205wz;
        InterfaceC1558805wl interfaceC1558805wl;
        C06OO c06ooLIZ;
        Intrinsics.checkNotNullParameter(t2, "t");
        String str = C06WE.LJIIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("接收到ToolbarClearScreenEvent，此时clear值为");
        sb.append(t2.LIZ);
        ALogger.d(str, StringBuilderCache.release(sb));
        if (!isPortraitView() && !VrUtils.LJIILLIIL(this.dataCenter, false)) {
            return;
        }
        if (ClearScreenHelper.LJIIIZ(getDataCenter())) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null && !((Boolean) dataCenter.get("cmd_all_widget_loaded", (String) Boolean.FALSE)).booleanValue() && t2.LIZJ != ToolbarClearScreenEvent.Source.SlideRoom) {
                ClearScreenUtils.LJIIZILJ(t2.LIZ);
            } else {
                ClearScreenUtils.LJIIZILJ(false);
            }
        }
        InterfaceC1558805wl interfaceC1558805wl2 = this.c;
        ViewGroup viewGroupSz = null;
        if (interfaceC1558805wl2 != null) {
            viewGroupSz = interfaceC1558805wl2.Sz();
        }
        Intrinsics.checkNotNull(viewGroupSz);
        Room room = getRoom();
        boolean zLIZ = C1639130seC.LIZ(getContext());
        int width = viewGroupSz.getWidth();
        if (zLIZ) {
            width = -width;
        }
        if (t2.LIZ) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = viewGroupSz.animate();
            Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorAnimate, "animate(...)");
            if (t2.LIZIZ) {
                Intrinsics.checkNotNull(viewPropertyAnimatorAnimate.alpha(0.0f));
            } else {
                viewPropertyAnimatorAnimate.x(width);
                if (VrUtils.LJIIZILJ(this.dataCenter, false) && LandscapePublicScreenUtils.isSpiltMode(false, room) && (interfaceC1558805wl = this.c) != null && (c06ooLIZ = C1558905wm.LIZ(interfaceC1558805wl)) != null) {
                    viewPropertyAnimatorAnimate.x(c06ooLIZ.LIZIZ.getWidth());
                }
            }
            viewPropertyAnimatorAnimate.setDuration(this.a).setInterpolator(new C1628130sMS()).setListener(new AnimatorListenerAdapter() { // from class: X.05vN
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Element<?> elementAd02;
                    InterfaceC1560205wz interfaceC1560205wz2;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    InterfaceC1554905w8 interfaceC1554905w8 = this.a.d;
                    if (interfaceC1554905w8 != null && (elementAd02 = interfaceC1554905w8.Ad0(MiddlewareBaseLayerContext.MiddlewareElements.LIZ.getClearScreenWater())) != null && (interfaceC1560205wz2 = (InterfaceC1560205wz) elementAd02.LJFF(InterfaceC1560205wz.class)) != null) {
                        if (!CleanScreenABUtils.enableNewClear(Boolean.valueOf(this.a.isAnchor()))) {
                            interfaceC1560205wz2.LJIIIIZZ(0);
                        } else {
                            interfaceC1560205wz2.LJIILLIIL();
                        }
                    }
                    RxBus.LIZJ().LIZ(new ClearScreenEvent(true));
                    IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                    if (iPerformanceManager != null) {
                        iPerformanceManager.onEnterFullScreenClean();
                    }
                }
            }).start();
            Ok1(true);
            zk0(8);
        } else {
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = viewGroupSz.animate();
            Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorAnimate2, "animate(...)");
            if (t2.LIZIZ) {
                viewPropertyAnimatorAnimate2.alpha(1.0f);
            } else {
                viewPropertyAnimatorAnimate2.x(0.0f);
            }
            viewPropertyAnimatorAnimate2.setDuration(this.a).setInterpolator(new C1628130sMS()).setListener(new AnimatorListenerAdapter() { // from class: X.05vO
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.zk0(0);
                    RxBus.LIZJ().LIZ(new ClearScreenEvent(false));
                }
            }).start();
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager != null) {
                iPerformanceManager.onLeaveFullScreenClean();
            }
            Ok1(false);
            InterfaceC1554905w8 interfaceC1554905w8 = this.d;
            if (interfaceC1554905w8 != null && (elementAd0 = interfaceC1554905w8.Ad0(MiddlewareBaseLayerContext.MiddlewareElements.LIZ.getClearScreenWater())) != null && (interfaceC1560205wz = (InterfaceC1560205wz) elementAd0.LJFF(InterfaceC1560205wz.class)) != null) {
                if (!CleanScreenABUtils.enableNewClear(Boolean.valueOf(isAnchor()))) {
                    interfaceC1560205wz.LJIIIIZZ(8);
                } else {
                    interfaceC1560205wz.LJIILLIIL();
                }
            }
        }
        this.dataCenter.lambda$put$1("data_hide_screen", Boolean.valueOf(isHideInteractLayout()));
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_IS_CLEAR_SCREEN_OPTIMIZE;
        Boolean boolValueOf = Boolean.valueOf(isHideInteractLayout());
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    public final void onEvent(C060O event) {
        C1631206Kd c1631206KdLIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(dataCenter.hashCode()))) != null) {
            c1631206KdLIZ.LIZIZ(new C06EV(event.LIZ, isAnchor()));
        }
    }

    public final void onEvent(C1529205rz c1529205rz) {
        C1631206Kd c1631206KdLIZ;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(dataCenter.hashCode()))) != null) {
            c1631206KdLIZ.LIZIZ(new C1526305rW(c1529205rz.LIZ));
        }
    }

    public final void lh(boolean z, boolean z2) {
        InterfaceC1560405x1 interfaceC1560405x1LIZLLL = C1572805z1.LIZLLL(getComponentContext());
        if (interfaceC1560405x1LIZLLL != null) {
            interfaceC1560405x1LIZLLL.lh(z, z2);
        }
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }

    public void Ig(boolean z, boolean z2) {
        ViewGroup viewGroupSz;
        InterfaceC1558805wl interfaceC1558805wl = this.c;
        if (interfaceC1558805wl != null) {
            viewGroupSz = interfaceC1558805wl.Sz();
        } else {
            viewGroupSz = null;
        }
        Intrinsics.checkNotNull(viewGroupSz);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = viewGroupSz.animate();
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorAnimate, "animate(...)");
        if (z2) {
            viewPropertyAnimatorAnimate.alpha(1.0f);
        } else {
            viewPropertyAnimatorAnimate.x(0.0f);
        }
        viewPropertyAnimatorAnimate.setDuration(this.a).setInterpolator(new C1628130sMS()).setListener(new AnimatorListenerAdapter() { // from class: X.05vP
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                RxBus.LIZJ().LIZ(new ClearScreenEvent(false));
            }
        }).start();
        Ok1(false);
        zk0(0);
        this.dataCenter.lambda$put$1("data_hide_screen", Boolean.valueOf(isHideInteractLayout()));
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_IS_CLEAR_SCREEN_OPTIMIZE;
        Boolean boolValueOf = Boolean.valueOf(isHideInteractLayout());
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    public void Lg(boolean z, boolean z2, boolean z3) {
        ViewGroup viewGroupSz;
        if (!isPortraitView() && !z2) {
            return;
        }
        Ok1(z);
        InterfaceC1558805wl interfaceC1558805wl = this.c;
        if (interfaceC1558805wl != null) {
            viewGroupSz = interfaceC1558805wl.Sz();
        } else {
            viewGroupSz = null;
        }
        Intrinsics.checkNotNull(viewGroupSz);
        boolean zLIZ = C1639130seC.LIZ(getContext());
        int width = viewGroupSz.getWidth();
        if (zLIZ) {
            width = -width;
        }
        viewGroupSz.setVisibility(8);
        if (z) {
            if (!z2 || isPortraitView()) {
                viewGroupSz.setX(width);
            }
            this.dataCenter.lambda$put$1("cmd_show_screen", Boolean.FALSE);
            ClearScreenEvent clearScreenEvent = new ClearScreenEvent(true);
            RxBus.LIZJ().LIZ(clearScreenEvent);
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(dataCenter.hashCode()));
                Intrinsics.checkNotNull(c1631206KdLIZ);
                c1631206KdLIZ.LIZIZ(clearScreenEvent);
            }
        } else {
            if (!z2 || isPortraitView()) {
                viewGroupSz.setX(0.0f);
            }
            viewGroupSz.setVisibility(0);
            this.dataCenter.lambda$put$1("cmd_show_screen", Boolean.TRUE);
            ClearScreenEvent clearScreenEvent2 = new ClearScreenEvent(false);
            RxBus.LIZJ().LIZ(clearScreenEvent2);
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null) {
                C1631206Kd c1631206KdLIZ2 = C1630906Ka.LIZ(Integer.valueOf(dataCenter2.hashCode()));
                Intrinsics.checkNotNull(c1631206KdLIZ2);
                c1631206KdLIZ2.LIZIZ(clearScreenEvent2);
            }
        }
        if (C1550505vQ.LIZ.getValue().booleanValue()) {
            if (z2) {
                if (ViewOnClickListenerC1960807fP.R) {
                    return;
                }
            } else if (z) {
                return;
            }
            RxBus rxBusLIZJ = RxBus.LIZJ();
            Boolean boolLIZ = LivePluginProperties.LIVE_IS_CLEAR_SCREEN_OPTIMIZE.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            rxBusLIZJ.LIZ(new ToolbarClearScreenEvent(boolLIZ.booleanValue(), false));
        }
    }
}
