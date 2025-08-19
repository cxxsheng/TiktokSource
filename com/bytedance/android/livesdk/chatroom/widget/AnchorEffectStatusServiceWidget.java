package com.bytedance.android.livesdk.chatroom.widget;

import X.C04YG;
import X.C1423570n2W;
import X.InterfaceC1702506eq;
import Y.AConsumerS117S0100000_30;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.eventbus.CheckAnchorStickerStatusEvent;
import com.bytedance.android.livesdkapi.eventbus.StickerInfoList;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* loaded from: classes25.dex */
public final class AnchorEffectStatusServiceWidget extends LiveRecyclableWidget {
    public final CompositeDisposable a = new CompositeDisposable();
    public Map<String, StickerInfoList> b = MapsKt__MapsKt.emptyMap();
    public final CopyOnWriteArrayList<Long> c = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<Long> d = new CopyOnWriteArrayList<>();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.a.clear();
        this.b = null;
        this.c.clear();
        this.d.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1702506eq interfaceC1702506eq;
        C1423570n2W c1423570n2W;
        WRDSSettingItem wRDSSettingItem;
        Observable<T> observable;
        Disposable disposableSubscribe;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) roomContextLIZLLL.F8.LIZ(roomContextLIZLLL, RoomContext.S9[5])) != null && (c1423570n2W = (C1423570n2W) interfaceC1702506eq.getValue()) != null && (wRDSSettingItem = (WRDSSettingItem) c1423570n2W.c.LIZ(c1423570n2W, C1423570n2W.d[0])) != null && (observable = wRDSSettingItem.LJ) != 0 && (disposableSubscribe = observable.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1103), 496))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.a);
        }
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(CheckAnchorStickerStatusEvent.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1104), 496)), this.a);
    }
}
