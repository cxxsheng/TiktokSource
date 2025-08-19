package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.C07F3;
import X.C1139804Rd;
import X.C1528105ro;
import X.C1572805z1;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C1646530sq8;
import X.InterfaceC1540405tn;
import X.InterfaceC1554905w8;
import X.InterfaceC1558805wl;
import X.InterfaceC1575305zQ;
import X.InterfaceC918970Zue;
import X.ViewTreeObserverOnGlobalLayoutListenerC1685006c1;
import Y.AConsumerS91S0100000_3;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.chatroom.LandscapeRootViewChangeManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.BlankEvent;
import com.bytedance.android.livesdk.chatroom.ui.framework.IComponentAbilityKt;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_VS_PLAYER_SCALE;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LandscapeCompositeWidget extends MiddlewareRoomWidget implements InterfaceC1575305zQ {
    public LandscapeRootViewChangeManager a;
    public InterfaceC1540405tn b;
    public InterfaceC1554905w8 c;
    public final CompositeDisposable d = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC1575305zQ
    public final LandscapeRootViewChangeManager f31() {
        return this.a;
    }

    public final ViewTreeObserver Jg() {
        FragmentActivity fragmentActivityIi;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        InterfaceC1540405tn interfaceC1540405tn = this.b;
        if (interfaceC1540405tn != null && (fragmentActivityIi = interfaceC1540405tn.ii()) != null && (window = fragmentActivityIi.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            return viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver();
        }
        return null;
    }

    public final boolean Ig() {
        Room room;
        RoomContext roomContext;
        boolean z;
        Bundle bundleD70;
        if (this.a != null) {
            return true;
        }
        InterfaceC1540405tn interfaceC1540405tn = this.b;
        View viewJf0 = null;
        if (interfaceC1540405tn != null) {
            room = interfaceC1540405tn.getRoom();
        } else {
            room = null;
        }
        if (room != null && room.isMergeVSRoom()) {
            return false;
        }
        DataCenter dataCenter = this.dataCenter;
        C1627510sLS c1627510sLS = this.dataContext;
        if (c1627510sLS instanceof RoomContext) {
            roomContext = (RoomContext) c1627510sLS;
        } else {
            roomContext = null;
        }
        InterfaceC1558805wl interfaceC1558805wlLJI = C1572805z1.LJI(getComponentContext());
        if (interfaceC1558805wlLJI != null) {
            viewJf0 = interfaceC1558805wlLJI.jf0();
        }
        if (dataCenter == null || roomContext == null || viewJf0 == null) {
            return false;
        }
        Runnable runnable = new Runnable() { // from class: X.061d
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ActivityResultCaller parentFragment;
                Fragment fragment;
                InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(this.a.getComponentContext());
                if (interfaceC1540405tnLIZIZ != null && (fragment = interfaceC1540405tnLIZIZ.getFragment()) != null) {
                    parentFragment = fragment.getParentFragment();
                } else {
                    parentFragment = null;
                }
                if (parentFragment instanceof InterfaceC275220Ajl) {
                    ((InterfaceC275220Ajl) parentFragment).getRealAction().preInitLandscapeRoomUIContext();
                }
            }
        };
        InterfaceC1540405tn interfaceC1540405tn2 = this.b;
        if (interfaceC1540405tn2 != null && (bundleD70 = interfaceC1540405tn2.D70()) != null && bundleD70.getBoolean("extra_longer_video_with_live", false)) {
            z = true;
        } else {
            z = false;
        }
        this.a = new LandscapeRootViewChangeManager(viewJf0, dataCenter, roomContext, z, runnable);
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        Room room;
        ViewTreeObserverOnGlobalLayoutListenerC1685006c1 viewTreeObserverOnGlobalLayoutListenerC1685006c1;
        ViewTreeObserver viewTreeObserverJg;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            C1572805z1.LJIILL(componentContext, InterfaceC1575305zQ.class);
        }
        LandscapeRootViewChangeManager landscapeRootViewChangeManager = this.a;
        if (landscapeRootViewChangeManager != null && (viewTreeObserverOnGlobalLayoutListenerC1685006c1 = landscapeRootViewChangeManager.LJIJJ) != null && (viewTreeObserverJg = Jg()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserverJg, viewTreeObserverOnGlobalLayoutListenerC1685006c1);
        }
        InterfaceC1540405tn interfaceC1540405tn = this.b;
        if (interfaceC1540405tn != null && (room = interfaceC1540405tn.getRoom()) != null && ((!room.isMergeVSRoom() && C1646530sq8.LIZ.getValue().LJIIJ()) || (room.isMergeVSRoom() && LIVE_ENABLE_VS_PLAYER_SCALE.INSTANCE.getValue().booleanValue()))) {
            MatchRoomLandScapeAnimUtil.LIZ.getClass();
            MatchRoomLandScapeAnimUtil.LJIILL(false);
            C07F3.LIZLLL().LIZ.removeObserver(MatchRoomLandScapeAnimUtil.LJIILLIIL);
        }
        CompositeDisposable compositeDisposable = this.d;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.b = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Room room;
        InterfaceC1554905w8 interfaceC1554905w8;
        PropertyOwner loadState;
        Disposable disposableLJ;
        Room room2;
        InterfaceC1558805wl interfaceC1558805wlLJI;
        View viewJf0;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            C1572805z1.LJIILJJIL(componentContext, InterfaceC1575305zQ.class, this);
        }
        this.b = C1572805z1.LIZIZ(getComponentContext());
        this.c = C1572805z1.LIZ(getComponentContext());
        C1528105ro c1528105ro = new C1528105ro();
        InterfaceC1540405tn interfaceC1540405tn = this.b;
        ViewTreeObserverOnGlobalLayoutListenerC1685006c1 viewTreeObserverOnGlobalLayoutListenerC1685006c1 = null;
        if (interfaceC1540405tn != null) {
            room = interfaceC1540405tn.getRoom();
        } else {
            room = null;
        }
        if (LandscapePublicScreenUtils.isSpiltMode(false, room)) {
            c1528105ro.LIZ = 0;
        } else {
            c1528105ro.LIZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070cb3);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_normal_gift_layout_bottom_margin_update", c1528105ro);
        }
        if (Ig() && (interfaceC1558805wlLJI = C1572805z1.LJI(getComponentContext())) != null && (viewJf0 = interfaceC1558805wlLJI.jf0()) != null) {
            LandscapeRootViewChangeManager landscapeRootViewChangeManager = this.a;
            if (landscapeRootViewChangeManager != null) {
                landscapeRootViewChangeManager.LIZ = viewJf0;
            }
            LandscapeRootViewChangeManager landscapeRootViewChangeManager2 = this.a;
            if (landscapeRootViewChangeManager2 != null) {
                Message.obtain(landscapeRootViewChangeManager2.LJIIJJI, landscapeRootViewChangeManager2.LJI).sendToTarget();
            }
        }
        if (Ig()) {
            LandscapeRootViewChangeManager landscapeRootViewChangeManager3 = this.a;
            if (landscapeRootViewChangeManager3 != null) {
                viewTreeObserverOnGlobalLayoutListenerC1685006c1 = landscapeRootViewChangeManager3.LJIJJ;
            }
            ViewTreeObserver viewTreeObserverJg = Jg();
            if (viewTreeObserverJg != null && viewTreeObserverOnGlobalLayoutListenerC1685006c1 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserverJg, viewTreeObserverOnGlobalLayoutListenerC1685006c1);
            }
        }
        InterfaceC1540405tn interfaceC1540405tn2 = this.b;
        if (interfaceC1540405tn2 != null && (room2 = interfaceC1540405tn2.getRoom()) != null && ((!room2.isMergeVSRoom() && C1646530sq8.LIZ.getValue().LJIIJ()) || (room2.isMergeVSRoom() && LIVE_ENABLE_VS_PLAYER_SCALE.INSTANCE.getValue().booleanValue()))) {
            MatchRoomLandScapeAnimUtil.LIZ.getClass();
            MatchRoomLandScapeAnimUtil.LJIILL(true);
            MatchRoomLandScapeAnimUtil.LJJIFFI = VSMediaUIConfigHelper.LIZJ(this.dataCenter);
        }
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1139804Rd.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 267));
        if (LiveInfraSettingKeys.LIVE_ENABLE_LANDSCAPE_LOG_FIX.getValue().booleanValue() && (interfaceC1554905w8 = this.c) != null && (loadState = interfaceC1554905w8.getLoadState()) != null && (disposableLJ = IComponentAbilityKt.LJ(loadState, new ALambdaS834S0100000_3(this, 228))) != null) {
            RxUtilKt.LIZIZ(disposableLJ, this.d);
        }
    }

    @Override // X.InterfaceC1575305zQ
    public final void onPageScrollStateChanged(int i) {
        LandscapeRootViewChangeManager landscapeRootViewChangeManager = this.a;
        if (landscapeRootViewChangeManager != null) {
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            landscapeRootViewChangeManager.LJIIJ = z;
        }
    }

    public final void onEvent(C1139804Rd event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1540405tn interfaceC1540405tn = this.b;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0()) {
            int i = event.LIZIZ;
            if (i == 3) {
                this.dataCenter.lambda$put$1("cmd_clear_gift_message", new BlankEvent());
            } else {
                if (i != 4) {
                    return;
                }
                this.dataCenter.lambda$put$1("cmd_resume_gift_message", new BlankEvent());
            }
        }
    }
}
