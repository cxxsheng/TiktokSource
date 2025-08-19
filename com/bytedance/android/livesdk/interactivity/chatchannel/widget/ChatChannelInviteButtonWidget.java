package com.bytedance.android.livesdk.interactivity.chatchannel.widget;

import X.AbstractC1580530r7g;
import X.C1576740r1Z;
import X.C1578620r4b;
import X.C1578730r4m;
import X.C1578920r55;
import X.InterfaceC1162204Zt;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import X.InterfaceC1579360r5n;
import Y.AActionS415S0200000_32;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS169S0100000_32;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.MiddlewareChatChannelUtilsKt;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatChannelInviteButtonWidget extends AbsChatChannelInviteButtonWidget {
    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelInviteButtonWidget, com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelInviteButtonWidget
    public final void Ig() {
        RoomContext roomContext;
        DataCenter dataCenter;
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ;
        InterfaceC1579180r5V interfaceC1579180r5VLIZJ;
        Context context = this.context;
        if (context == null || (roomContext = getRoomContext()) == null || (dataCenter = this.dataCenter) == null || (interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(roomContext)) == null || (interfaceC1579180r5VLIZJ = ChatChannelUtils.LIZJ(roomContext)) == null) {
            return;
        }
        C1578620r4b.LIZIZ(context, roomContext, interfaceC1579000r5DLIZIZ, dataCenter).LJ(interfaceC1579180r5VLIZJ, null);
        C1578730r4m.LIZLLL("icon");
    }

    public final void Jg() {
        InterfaceC1162204Zt<C1578920r55> state;
        C1578920r55 value;
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ;
        InterfaceC1579180r5V interfaceC1579180r5VPB;
        Disposable disposableLIZ;
        Disposable disposableLIZ2;
        CompositeDisposable compositeDisposable = this.b;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.b = new CompositeDisposable();
        InterfaceC1579360r5n interfaceC1579360r5nLJII = ChatChannelUtils.LJII(getRoomContext());
        if (interfaceC1579360r5nLJII != null && (state = interfaceC1579360r5nLJII.getState()) != null && (value = state.getValue()) != null && (interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(getRoomContext())) != null && (interfaceC1579180r5VPB = interfaceC1579000r5DLIZIZ.PB(value.LIZIZ)) != null) {
            PropertyOwner propertyOwnerLJIJJLI = interfaceC1579180r5VPB.LJIJJLI();
            if (propertyOwnerLJIJJLI != null && (disposableLIZ2 = MiddlewareChatChannelUtilsKt.LIZ(propertyOwnerLJIJJLI, new ALambdaS916S0100000_32(this, 618))) != null) {
                RxUtilKt.LIZIZ(disposableLIZ2, this.b);
            }
            PropertyOwner propertyOwnerLIZ = interfaceC1579180r5VPB.LIZ();
            if (propertyOwnerLIZ != null && (disposableLIZ = MiddlewareChatChannelUtilsKt.LIZ(propertyOwnerLIZ, new ALambdaS916S0100000_32(this, 619))) != null) {
                RxUtilKt.LIZIZ(disposableLIZ, this.b);
            }
        }
    }

    public final void Lg() {
        C1578920r55 value;
        DataCenter dataCenter;
        long j;
        InterfaceC1162204Zt<C1578920r55> state;
        InterfaceC1579360r5n interfaceC1579360r5nLJII = ChatChannelUtils.LJII(getRoomContext());
        InterfaceC1579180r5V interfaceC1579180r5VPB = null;
        if (interfaceC1579360r5nLJII != null && (state = interfaceC1579360r5nLJII.getState()) != null) {
            value = state.getValue();
        } else {
            value = null;
        }
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(getRoomContext());
        if (interfaceC1579000r5DLIZIZ != null) {
            if (value != null) {
                j = value.LIZIZ;
            } else {
                j = 0;
            }
            interfaceC1579180r5VPB = interfaceC1579000r5DLIZIZ.PB(j);
        }
        if (C1576740r1Z.LIZ(value)) {
            boolean z = true;
            if (interfaceC1579180r5VPB != null && interfaceC1579180r5VPB.LJIJI()) {
                if (this.containerView.getVisibility() == 0) {
                    z = false;
                }
                ViewGroup viewGroup = this.containerView;
                if (viewGroup != null) {
                    UtilityKotlinExtentionsKt.LJIL(viewGroup);
                }
                if (z && (dataCenter = this.dataCenter) != null && ChatChannelUtils.LJIIIZ(dataCenter)) {
                    C1578730r4m.LJ("icon");
                    return;
                }
                return;
            }
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(viewGroup2);
    }

    public final void Kg(View view) {
        DataCenter dataCenter;
        boolean z;
        if (Intrinsics.areEqual(LivePluginProperties.CHAT_CHANNEL_TOOLBAR_BUBBLE_SHOWED.LIZ(), Boolean.TRUE) || !isScreenPortrait() || view == null || (dataCenter = this.dataCenter) == null) {
            return;
        }
        boolean zLJIIIZ = ChatChannelUtils.LJIIIZ(dataCenter);
        ViewGroup viewGroup = this.containerView;
        boolean z2 = true;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!AbstractC1580530r7g.d && !AbstractC1580530r7g.e) {
            z2 = false;
        }
        if (zLJIIIZ && z && !z2) {
            RxUtilKt.LIZIZ(Observable.timer(500L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS503S0200000_30(view, this, 141), 291)), this.a);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelInviteButtonWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162204Zt<C1578920r55> state;
        Observable<C1578920r55> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<C1578920r55> state2;
        Disposable disposableLIZ;
        super.onLoad(objArr);
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewGroup);
        }
        InterfaceC1579360r5n interfaceC1579360r5nLJII = ChatChannelUtils.LJII(getRoomContext());
        if (interfaceC1579360r5nLJII != null && (state2 = interfaceC1579360r5nLJII.getState()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(state2, new ALambdaS916S0100000_32(this, 620))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.a);
        }
        Jg();
        Lg();
        if (!Intrinsics.areEqual(LivePluginProperties.CHAT_CHANNEL_TOOLBAR_BUBBLE_SHOWED.LIZ(), Boolean.TRUE)) {
            AObjectS169S0100000_32 aObjectS169S0100000_32 = new AObjectS169S0100000_32(this, 53);
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.observe("multi_selected_tab_id", aObjectS169S0100000_32);
            }
            RxUtilKt.LIZIZ(Disposables.LIZ(new AActionS415S0200000_32(this, aObjectS169S0100000_32, 16)), this.a);
            InterfaceC1579360r5n interfaceC1579360r5nLJII2 = ChatChannelUtils.LJII(getRoomContext());
            if (interfaceC1579360r5nLJII2 != null && (state = interfaceC1579360r5nLJII2.getState()) != null && (observableOnValueChanged = state.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 621), 291))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.a);
            }
            Kg(this.contentView);
        }
    }
}
