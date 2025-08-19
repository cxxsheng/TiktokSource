package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.C06H6;
import X.C06HH;
import X.C06RT;
import X.C078W;
import X.C07GC;
import X.C07GL;
import X.C07NN;
import X.C1572805z1;
import X.C1575005zN;
import X.C1611150rv4;
import X.C1633706Lc;
import X.C1641006Nx;
import X.C1673506aA;
import X.C1873007Fd;
import X.InterfaceC1162204Zt;
import X.InterfaceC1540405tn;
import X.InterfaceC1549905vK;
import X.InterfaceC1554905w8;
import X.InterfaceC1558805wl;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.castscreen.api.CastScreenDependence;
import com.bytedance.android.livesdk.castscreen.bytecast.LiveByteCastManager;
import com.bytedance.android.livesdk.castscreen.views.bytecast.LiveCastControlLayout;
import com.bytedance.android.livesdk.castscreen.views.bytecast.ToolbarGameCastBehaviorForByteCast;
import com.bytedance.android.livesdk.chatroom.ui.framework.IComponentAbilityKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class CastScreenCompositeWidget extends MiddlewareRoomWidget implements Observer<KVData> {
    public InterfaceC1540405tn a;
    public InterfaceC1558805wl b;
    public InterfaceC1554905w8 c;
    public final CompositeDisposable d = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        this.d.dispose();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ig() {
        /*
            r5 = this;
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
            X.07PA r0 = X.C07NN.LIZLLL(r0)
            boolean r3 = r0.ch()
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
            if (r0 == 0) goto L64
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.room(r0)
            if (r0 == 0) goto L64
            com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r0.getRoomAuthStatus()
            if (r0 == 0) goto L64
            int r0 = r0.castScreen
            r1 = 1
            if (r0 != r1) goto L64
        L1f:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
            boolean r2 = com.bytedance.android.livesdk.chatroom.utils.VrUtils.LIZJ(r0)
            if (r1 != 0) goto L29
            if (r3 == 0) goto L61
        L29:
            X.06RT r1 = X.C1673506aA.LIZJ()
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.CAST_SCREEN
            boolean r0 = r1.LJIJJLI(r0)
            if (r0 != 0) goto L61
            if (r2 != 0) goto L61
            com.bytedance.android.livesdk.castscreen.api.CastScreenDependence r4 = new com.bytedance.android.livesdk.castscreen.api.CastScreenDependence
            r4.<init>()
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r5.dataCenter
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.android.livesdkapi.depend.model.live.Room r3 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.room(r1)
            X.0sLS r2 = r5.dataContext
            boolean r1 = r2 instanceof com.bytedance.android.livesdk.chatroom.RoomContext
            r0 = 0
            if (r1 == 0) goto L62
            com.bytedance.android.livesdk.chatroom.RoomContext r2 = (com.bytedance.android.livesdk.chatroom.RoomContext) r2
        L50:
            com.bytedance.android.livesdk.castscreen.views.bytecast.ToolbarGameCastBehaviorForByteCast r2 = r4.LIZLLL(r3, r0, r2)
            boolean r0 = r2 instanceof X.C078W
            if (r0 == 0) goto L61
            X.06RT r1 = X.C1673506aA.LIZJ()
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.CAST_SCREEN
            r1.LIZJ(r2, r0)
        L61:
            return
        L62:
            r2 = r0
            goto L50
        L64:
            r1 = 0
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.framework.widget.CastScreenCompositeWidget.Ig():void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        LiveCastControlLayout liveCastControlLayoutBg0;
        boolean zIsAudienceLandscape;
        PropertyOwner propertyOwnerRz;
        Disposable disposableSubscribe;
        PropertyOwner loadState;
        Disposable disposableLJFF;
        InterfaceC1549905vK interfaceC1549905vKLIZJ;
        PropertyOwner propertyOwnerFy0;
        Disposable disposableSubscribe2;
        DataCenter dataCenter;
        Room room;
        DataCenter dataCenter2;
        Room room2;
        RoomAuthStatus roomAuthStatus;
        Disposable disposableSubscribe3;
        InterfaceC1540405tn interfaceC1540405tn;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe4;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZIZ(getComponentContext());
        this.b = C1572805z1.LJI(getComponentContext());
        this.c = C1572805z1.LIZ(getComponentContext());
        InterfaceC1558805wl interfaceC1558805wl = this.b;
        if (interfaceC1558805wl != null) {
            liveCastControlLayoutBg0 = interfaceC1558805wl.bg0();
        } else {
            liveCastControlLayoutBg0 = null;
        }
        if (!(liveCastControlLayoutBg0 instanceof LiveCastControlLayout)) {
            liveCastControlLayoutBg0 = null;
        }
        if (liveCastControlLayoutBg0 != null && (interfaceC1540405tn = this.a) != null && interfaceC1540405tn.isAudienceLandscape()) {
            C1575005zN c1575005zN = C1575005zN.LIZ;
            if (c1575005zN.getValue().booleanValue()) {
                Boolean value = c1575005zN.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                liveCastControlLayoutBg0.setEnable(value.booleanValue());
            }
            C1641006Nx.h.getClass();
            C1641006Nx c1641006NxLIZ = C06HH.LIZ();
            if (c1641006NxLIZ != null && c1641006NxLIZ.Zk1().getValue().booleanValue()) {
                liveCastControlLayoutBg0.setVisibility(0);
            } else {
                liveCastControlLayoutBg0.setVisibility(8);
                if (c1641006NxLIZ != null) {
                }
            }
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1 = c1641006NxLIZ.Zk1();
            if (interfaceC1162204ZtZk1 != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe4 = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(liveCastControlLayoutBg0, 488), 263))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe4, this.d);
            }
        }
        InterfaceC1540405tn interfaceC1540405tn2 = this.a;
        if (interfaceC1540405tn2 != null) {
            zIsAudienceLandscape = interfaceC1540405tn2.isAudienceLandscape();
        } else {
            zIsAudienceLandscape = false;
        }
        if (zIsAudienceLandscape && (dataCenter = this.dataCenter) != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
            final C06RT c06rtLIZLLL = C1673506aA.LIZLLL();
            Intrinsics.checkNotNullExpressionValue(c06rtLIZLLL, "landscapeTop(...)");
            CastScreenDependence castScreenDependence = new CastScreenDependence();
            if (((room.isThirdParty || room.isScreenshot) && (dataCenter2 = this.dataCenter) != null && (room2 = DataCenterExtensionsKt.room(dataCenter2)) != null && (roomAuthStatus = room2.getRoomAuthStatus()) != null && roomAuthStatus.castScreen == 1) || C07NN.LIZLLL(this.dataCenter).Hg(PaidSceneEnum.PAID_ROOM)) {
                ACListenerS41S0100000_3 aCListenerS41S0100000_3 = new ACListenerS41S0100000_3(this, 146);
                if (!LiveByteCastManager.LIZIZ()) {
                    Intrinsics.checkNotNull(castScreenDependence);
                    final ToolbarGameCastBehaviorForByteCast toolbarGameCastBehaviorForByteCastLIZLLL = castScreenDependence.LIZLLL(room, aCListenerS41S0100000_3, null);
                    if (toolbarGameCastBehaviorForByteCastLIZLLL instanceof C078W) {
                        c06rtLIZLLL.LIZJ(toolbarGameCastBehaviorForByteCastLIZLLL, ToolbarButton.GAME_CAST_SCREEN);
                    }
                    C07GL c07gl = C07GC.B2;
                    DataCenter dataCenter3 = this.dataCenter;
                    Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
                    c07gl.getClass();
                    Property<C1873007Fd> propertyDB = C07GL.LIZ(dataCenter3).dB("room_auth_cast_screen");
                    if (propertyDB != null && (disposableSubscribe3 = propertyDB.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(toolbarGameCastBehaviorForByteCastLIZLLL, c06rtLIZLLL, 65), 263))) != null) {
                        this.d.add(disposableSubscribe3);
                    }
                    ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
                    if (iLiveExpMiddlewareService != null) {
                        this.d.add(iLiveExpMiddlewareService.registerExpBizListener(C1611150rv4.LJ, new C06H6() { // from class: X.0622
                            @Override // X.C06H6, X.InterfaceC1620800sAd
                            public final boolean LIZJ() {
                                C078W c078w;
                                InterfaceC1673906aE interfaceC1673906aE = c06rtLIZLLL;
                                Object obj = toolbarGameCastBehaviorForByteCastLIZLLL;
                                if (obj instanceof C078W) {
                                    ToolbarButton toolbarButton = ToolbarButton.GAME_CAST_SCREEN;
                                    if (obj instanceof C078W) {
                                        c078w = (C078W) obj;
                                    } else {
                                        c078w = null;
                                    }
                                    interfaceC1673906aE.LJFF(c078w, toolbarButton);
                                }
                                return super.LIZJ();
                            }
                        }));
                    }
                }
            }
        }
        InterfaceC1540405tn interfaceC1540405tn3 = this.a;
        if (interfaceC1540405tn3 == null || interfaceC1540405tn3.isAudiencePortrait()) {
            InterfaceC1554905w8 interfaceC1554905w8 = this.c;
            if (interfaceC1554905w8 != null && (loadState = interfaceC1554905w8.getLoadState()) != null && (disposableLJFF = IComponentAbilityKt.LJFF(loadState, new ALambdaS834S0100000_3(this, 221))) != null) {
                RxUtilKt.LIZIZ(disposableLJFF, this.d);
            }
            InterfaceC1554905w8 interfaceC1554905w82 = this.c;
            if (interfaceC1554905w82 != null && (propertyOwnerRz = interfaceC1554905w82.rz()) != null && (disposableSubscribe = propertyOwnerRz.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 489), 263))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.d);
            }
            DataCenter dataCenter4 = this.dataCenter;
            if (dataCenter4 != null) {
                dataCenter4.observe("paid_live_paid_info_update", this);
            }
        }
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1549905vKLIZJ = C1572805z1.LIZJ(componentContext)) != null && (propertyOwnerFy0 = interfaceC1549905vKLIZJ.Fy0()) != null && (disposableSubscribe2 = propertyOwnerFy0.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 487), 263))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.d);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0() && kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1060623801 && key.equals("paid_live_paid_info_update")) {
            Ig();
        }
    }
}
