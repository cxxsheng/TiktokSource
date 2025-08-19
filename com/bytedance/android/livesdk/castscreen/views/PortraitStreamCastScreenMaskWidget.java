package com.bytedance.android.livesdk.castscreen.views;

import X.C06HH;
import X.C1641006Nx;
import X.InterfaceC1162204Zt;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;

/* loaded from: classes34.dex */
public final class PortraitStreamCastScreenMaskWidget extends LiveRecyclableWidget {
    public CompositeDisposable a = new CompositeDisposable();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e1e;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.a.dispose();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk12;
        if (this.a.isDisposed()) {
            this.a = new CompositeDisposable();
        }
        C06HH c06hh = C1641006Nx.h;
        DataCenter dataCenter = this.dataCenter;
        c06hh.getClass();
        C1641006Nx c1641006NxLIZIZ = C06HH.LIZIZ(dataCenter);
        int i = 0;
        if (c1641006NxLIZIZ == null || (interfaceC1162204ZtZk12 = c1641006NxLIZIZ.Zk1()) == null || !interfaceC1162204ZtZk12.getValue().booleanValue()) {
            i = 8;
        }
        this.contentView.setVisibility(i);
        C1641006Nx c1641006NxLIZIZ2 = C06HH.LIZIZ(this.dataCenter);
        if (c1641006NxLIZIZ2 != null && (interfaceC1162204ZtZk1 = c1641006NxLIZIZ2.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 179), 84))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.a);
        }
    }
}
