package com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen;

import X.C06XK;
import X.C06YB;
import X.C1536305t8;
import X.C1572805z1;
import X.C1574505zI;
import X.C1574605zJ;
import X.C1574705zK;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C286110B3e;
import X.InterfaceC1540405tn;
import X.InterfaceC1554905w8;
import X.InterfaceC1574805zL;
import X.InterfaceC1616790s4A;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.ui.framework.LoadState;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AudienceLandscapeClearScreenCompositeWidget extends ClearScreenCompositeWidget {
    public boolean f;

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, X.InterfaceC1549305vE
    public final void tO() {
        InterfaceC1574805zL interfaceC1574805zLUh = uh();
        if (interfaceC1574805zLUh != null) {
            interfaceC1574805zLUh.s01();
        }
    }

    public final InterfaceC1574805zL uh() {
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            return C1572805z1.LJFF(componentContext);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        if (ClearScreenUtils.LJIILIIL && !ClearScreenHelper.LJFF(this.dataCenter)) {
            ClearScreenUtils.LJIIZILJ(false);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, X.InterfaceC1549305vE
    public final void pp0() {
        InterfaceC1574805zL interfaceC1574805zLUh;
        boolean z;
        View viewKg = Kg();
        if (viewKg == null || (interfaceC1574805zLUh = uh()) == null) {
            return;
        }
        ALogger.d("visibilityControlTag", "toggleInteractionVisibility");
        if (vh()) {
            boolean z2 = this.f;
            if (viewKg.getAlpha() == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (z2 & z) {
                viewKg.setAlpha(1.0f);
                interfaceC1574805zLUh.UZ0();
                return;
            }
        }
        interfaceC1574805zLUh.AA();
        interfaceC1574805zLUh.s01();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        PropertyOwner loadState;
        LoadState loadState2;
        super.onResume();
        if (vh() && !this.f) {
            View viewKg = Kg();
            if (viewKg != null) {
                viewKg.setAlpha(0.0f);
            }
            this.f = true;
        }
        InterfaceC1554905w8 interfaceC1554905w8 = this.d;
        if (interfaceC1554905w8 != null && (loadState = interfaceC1554905w8.getLoadState()) != null && (loadState2 = (LoadState) loadState.c) != null) {
            Integer numValueOf = Integer.valueOf(loadState2.getValue());
            if (numValueOf.intValue() >= LoadState.P3_END.getValue()) {
                numValueOf.intValue();
                InterfaceC1574805zL interfaceC1574805zLUh = uh();
                if (interfaceC1574805zLUh != null) {
                    interfaceC1574805zLUh.s01();
                }
            }
        }
    }

    public final boolean vh() {
        boolean z;
        if (((Number) this.dataCenter.get("data_screen_change_status", (String) 0)).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        Room room = getRoom();
        if (room == null) {
            return false;
        }
        Boolean value = C1574605zJ.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!value.booleanValue() || !z || C1574505zI.LIZ() || isAnchor() || room.isMediaRoom() || room.isMergeVSRoom()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Room room;
        C06XK c06xkProvideVSPlayerViewControlService;
        C06YB c06ybProvideContext;
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        Room room2;
        ILiveRoomService iLiveRoomService;
        super.onCreate();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observeForever("cmd_widget_loaded", this);
            if (!VSMediaUIConfigHelper.LIZJ(this.dataCenter) && (room2 = getRoom()) != null && C286110B3e.LIZIZ() && !room2.isMediaRoom() && !room2.isMergeVSRoom() && !isAnchor() && (iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class)) != null && iLiveRoomService.isDrawerEnable(room2) && !room2.withAggregateColumn && Intrinsics.areEqual(C1574705zK.LIZ.getValue(), Boolean.FALSE)) {
                dataCenter.observe("show_landscape_live_drawer_dialog", this);
                dataCenter.observe("cmd_landscape_interaction_hide", this);
            }
        }
        RoomContext roomContextJg = Jg();
        if (roomContextJg != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) roomContextJg.V.LIZ(roomContextJg, MiddlewareRoomContext.z8[37])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 519), 287))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.e);
        }
        RoomContext roomContextJg2 = Jg();
        if (roomContextJg2 != null && (room = getRoom()) != null && room.isMergeVSRoom()) {
            IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
            if (iVSPlayerService == null || (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter)) == null || (c06ybProvideContext = c06xkProvideVSPlayerViewControlService.provideContext()) == null || !c06ybProvideContext.b) {
                View viewKg = Kg();
                if (viewKg != null) {
                    viewKg.setAlpha(0.0f);
                }
                Disposable disposableSubscribe2 = roomContextJg2.bm1().onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 520), 287));
                if (disposableSubscribe2 != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe2, this.e);
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((KVData) obj);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, X.InterfaceC1549305vE
    public final void zk0(int i) {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            boolean z = true;
            if (VrUtils.LJIILLIIL(dataCenter, true)) {
                C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(this.dataCenter.hashCode()));
                Intrinsics.checkNotNull(c1631206KdLIZ);
                if (i != 8) {
                    z = false;
                }
                c1631206KdLIZ.LIZIZ(new ClearScreenEvent(z));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget
    public final void onChanged(KVData kVData) {
        String key;
        InterfaceC1574805zL interfaceC1574805zLUh;
        InterfaceC1574805zL interfaceC1574805zLUh2;
        InterfaceC1574805zL interfaceC1574805zLUh3;
        super.onChanged(kVData);
        InterfaceC1540405tn interfaceC1540405tn = this.b;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0() && kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != -1836833765) {
                if (iHashCode != 973431416) {
                    if (iHashCode == 1271279689 && key.equals("show_landscape_live_drawer_dialog") && Intrinsics.areEqual(kVData.getData(), Boolean.TRUE) && (interfaceC1574805zLUh3 = uh()) != null) {
                        interfaceC1574805zLUh3.setVisibility(false);
                        return;
                    }
                    return;
                }
                if (!key.equals("cmd_landscape_interaction_hide") || (interfaceC1574805zLUh2 = uh()) == null) {
                    return;
                }
                interfaceC1574805zLUh2.setVisibility(false);
                return;
            }
            if (!key.equals("cmd_widget_loaded") || !C1536305t8.LIZ(kVData) || (interfaceC1574805zLUh = uh()) == null) {
                return;
            }
            interfaceC1574805zLUh.s01();
        }
    }
}
