package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.C04R9;
import X.C1572805z1;
import X.C1633706Lc;
import X.InterfaceC1525205rL;
import X.InterfaceC1531505sM;
import X.InterfaceC1540405tn;
import X.InterfaceC1551505va;
import X.InterfaceC1554905w8;
import X.InterfaceC1572905z2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.framework.IComponentAbilityKt;
import com.bytedance.android.livesdk.chatroom.ui.framework.LoadState;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS834S0100000_3;

/* loaded from: classes34.dex */
public final class SaasEnterCompositeWidget extends MiddlewareRoomWidget implements InterfaceC1531505sM {
    public InterfaceC1540405tn a;
    public InterfaceC1554905w8 b;
    public final CompositeDisposable c = new CompositeDisposable();
    public Widget d;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC1531505sM
    public final Widget Nk1() {
        return this.d;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        C1572805z1.LJIILL(getComponentContext(), InterfaceC1531505sM.class);
        this.c.dispose();
        this.d = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Room room;
        PropertyOwner loadState;
        PropertyOwner loadState2;
        Disposable disposableLJ;
        C04R9 c04r9MN;
        IEnterGuideService iEnterGuideService;
        Widget widgetCreateUgCouponWidget;
        InterfaceC1554905w8 interfaceC1554905w8;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        InterfaceC1551505va interfaceC1551505va;
        List<InterfaceC1525205rL> listUg0;
        IEnterGuideService iEnterGuideService2;
        Widget widgetCreateSlideTaskWidget;
        InterfaceC1554905w8 interfaceC1554905w82;
        InterfaceC1540405tn interfaceC1540405tn;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZIZ(getComponentContext());
        this.b = C1572805z1.LIZ(getComponentContext());
        DataCenter dataCenter = this.dataCenter;
        Widget widgetCreateCouponDialogWidget = null;
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        if (room != null && (((interfaceC1540405tn = this.a) == null || interfaceC1540405tn.Pr0()) && room.roomCart.containCart)) {
            IEnterGuideService iEnterGuideService3 = (IEnterGuideService) ServiceManager.getService(IEnterGuideService.class);
            if (iEnterGuideService3 != null) {
                widgetCreateCouponDialogWidget = iEnterGuideService3.createCouponDialogWidget(getContext());
            }
            this.d = widgetCreateCouponDialogWidget;
            InterfaceC1554905w8 interfaceC1554905w83 = this.b;
            if (interfaceC1554905w83 != null) {
                interfaceC1554905w83.K11(widgetCreateCouponDialogWidget, true, false);
            }
        }
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null && (interfaceC1551505va = (InterfaceC1551505va) interfaceC1572905z2LIZ.getAbility(InterfaceC1551505va.class)) != null && (listUg0 = interfaceC1551505va.Ug0()) != null && (iEnterGuideService2 = (IEnterGuideService) ServiceManager.getService(IEnterGuideService.class)) != null && (widgetCreateSlideTaskWidget = iEnterGuideService2.createSlideTaskWidget(listUg0)) != null && (interfaceC1554905w82 = this.b) != null) {
            interfaceC1554905w82.K11(widgetCreateSlideTaskWidget, true, false);
        }
        InterfaceC1540405tn interfaceC1540405tn2 = this.a;
        if (interfaceC1540405tn2 != null && (c04r9MN = interfaceC1540405tn2.MN()) != null && (iEnterGuideService = (IEnterGuideService) ServiceManager.getService(IEnterGuideService.class)) != null && (widgetCreateUgCouponWidget = iEnterGuideService.createUgCouponWidget(c04r9MN)) != null && (interfaceC1554905w8 = this.b) != null) {
            interfaceC1554905w8.K11(widgetCreateUgCouponWidget, true, false);
        }
        InterfaceC1554905w8 interfaceC1554905w84 = this.b;
        if (interfaceC1554905w84 != null && (loadState2 = interfaceC1554905w84.getLoadState()) != null && (disposableLJ = IComponentAbilityKt.LJ(loadState2, new ALambdaS834S0100000_3(this, 232))) != null) {
            RxUtilKt.LIZIZ(disposableLJ, this.c);
        }
        InterfaceC1554905w8 interfaceC1554905w85 = this.b;
        if (interfaceC1554905w85 != null && (loadState = interfaceC1554905w85.getLoadState()) != null) {
            Disposable disposableLJI = IComponentAbilityKt.LJI(loadState, LoadState.P3_REAL_END, new ALambdaS834S0100000_3(this, 233));
            if (disposableLJI != null) {
                RxUtilKt.LIZIZ(disposableLJI, this.c);
            }
        }
        C1572805z1.LJIILJJIL(getComponentContext(), InterfaceC1531505sM.class, this);
    }
}
