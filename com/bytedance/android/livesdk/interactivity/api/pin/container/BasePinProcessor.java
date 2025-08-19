package com.bytedance.android.livesdk.interactivity.api.pin.container;

import X.C1595150rVG;
import X.InterfaceC1595260rVR;
import X.InterfaceC1595270rVS;
import X.InterfaceC1595330rVY;
import X.InterfaceC1595400rVf;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.message.model.AnswerReviewMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class BasePinProcessor implements InterfaceC1595400rVf {
    public final PinType LIZ;
    public final CompositeDisposable LIZIZ;
    public InterfaceC1595270rVS LIZJ;

    @Override // X.InterfaceC1595400rVf
    public boolean LJ(C1595150rVG<?> event, HighlightItem item) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(item, "item");
        return false;
    }

    @Override // X.InterfaceC1595400rVf
    public final PinType LJIILIIL() {
        return this.LIZ;
    }

    public final RoomContext LJIIZILJ() {
        InterfaceC1595270rVS interfaceC1595270rVS = this.LIZJ;
        if (interfaceC1595270rVS != null) {
            return interfaceC1595270rVS.getDataContext();
        }
        return null;
    }

    @Override // X.InterfaceC1595400rVf
    public final void onDestroy() {
        this.LIZJ = null;
        this.LIZIZ.clear();
    }

    @Override // X.InterfaceC1595400rVf
    public final void LIZJ(InterfaceC1595260rVR widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
    }

    @Override // X.InterfaceC1595400rVf
    public final void LIZLLL(InterfaceC1595260rVR widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
    }

    @Override // X.InterfaceC1595400rVf
    public InterfaceC1595330rVY LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.InterfaceC1595400rVf
    public final void LJII(AnswerReviewMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.InterfaceC1595400rVf
    public void LJIIL(InterfaceC1595270rVS pinContainer) {
        Intrinsics.checkNotNullParameter(pinContainer, "pinContainer");
        this.LIZJ = pinContainer;
    }

    @Override // X.InterfaceC1595400rVf
    public void LJIILLIIL(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC1595400rVf
    public String LJIIIZ(AnswerReviewMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return String.valueOf(message.i);
    }

    @Override // X.InterfaceC1595400rVf
    public final Long LJIIJ(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Long.valueOf(item.endTime - TimeUtil.LIZJ());
    }

    public final boolean LJIJ(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.dataType == this.LIZ.getDataType() && LJIIJJI(item) != null) {
            return true;
        }
        return false;
    }

    public BasePinProcessor(String id, PinType pinType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(pinType, "pinType");
        this.LIZ = pinType;
        this.LIZIZ = new CompositeDisposable();
    }

    public final <T> void LJIJI(Class<T> eventType, Function1<? super T, Unit> onEvent) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(eventType).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS893S0100000_9((Function1) onEvent, 14), 264)), this.LIZIZ);
    }
}
