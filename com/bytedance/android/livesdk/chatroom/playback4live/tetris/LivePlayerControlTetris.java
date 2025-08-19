package com.bytedance.android.livesdk.chatroom.playback4live.tetris;

import X.C06AF;
import X.C06HF;
import X.C06YA;
import X.C06YG;
import X.C1567205y7;
import X.C1669206Yt;
import X.C1699506eM;
import X.InterfaceC1162204Zt;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LivePlayerControlTetris extends LiveTetris {
    public static final /* synthetic */ int r = 0;
    public ViewGroup o;
    public WidgetElement p;
    public final CompositeDisposable q = new CompositeDisposable();

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
        this.q.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        C06YA c06yaLJI;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        C06YA c06yaLJI2 = C06HF.LJI(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
        if (c06yaLJI2 != null && c06yaLJI2.al1() && LJJJIL()) {
            ALogger.d("LivePlayerControlTetris", "attachWidget LivePlayerControlTetris.class");
            ViewGroup viewGroup = this.o;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                this.p = LJJIL(viewGroup, C1669206Yt.class, false, false, null);
            }
        }
        C06YA.p.getClass();
        if (C06YG.LIZ() && LJJJIL() && (c06yaLJI = C06HF.LJI(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) != null && (interfaceC1162204ZtDl1 = c06yaLJI.dl1()) != null && (observableOnValueChanged = interfaceC1162204ZtDl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 213), 126))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.q);
        }
    }

    public final boolean LJJJIL() {
        DataCenter dataCenter;
        MiddlewareBaseLayerContext middlewareBaseLayerContext;
        DataCenter dataCenter2;
        RoomContext roomContextLIZIZ = ((C1567205y7) LJJIJIIJI()).LIZIZ();
        MiddlewareBaseLayerContext middlewareBaseLayerContext2 = (MiddlewareBaseLayerContext) LJJIJIIJI();
        DataCenter dataCenter3 = null;
        if (middlewareBaseLayerContext2 != null) {
            dataCenter = middlewareBaseLayerContext2.getDataCenter();
        } else {
            dataCenter = null;
        }
        if ((!C06HF.LIZLLL(roomContextLIZIZ, dataCenter)) && !C06AF.LIZIZ((MiddlewareBaseLayerContext) LJJIJIIJI())) {
            MiddlewareBaseLayerContext middlewareBaseLayerContext3 = (MiddlewareBaseLayerContext) LJJIJIIJI();
            if (middlewareBaseLayerContext3 != null) {
                dataCenter3 = middlewareBaseLayerContext3.getDataCenter();
            }
            if (!DataCenterExtensionsKt.isAnchor(dataCenter3, false) && (middlewareBaseLayerContext = (MiddlewareBaseLayerContext) LJJIJIIJI()) != null && (dataCenter2 = middlewareBaseLayerContext.getDataCenter()) != null && !DataCenterExtensionsKt.isPortrait(dataCenter2, true)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d3f25);
        this.o = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.tks);
        return viewLIZJ;
    }
}
