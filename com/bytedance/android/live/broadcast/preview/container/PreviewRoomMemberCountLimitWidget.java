package com.bytedance.android.live.broadcast.preview.container;

import X.C1634230sWI;
import X.C18485075s;
import X.InterfaceC1162204Zt;
import X.InterfaceC918970Zue;
import Y.AConsumerS117S0100000_30;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* loaded from: classes25.dex */
public final class PreviewRoomMemberCountLimitWidget extends AbsPreviewWidget {
    public final String p = "PreviewRoomMemberCountLimitWidget";

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Observable<C18485075s> observableObserveOn;
        InterfaceC918970Zue interfaceC918970Zue;
        Disposable disposableLIZ;
        super.onCreate();
        Observable<C18485075s> observableRegisterJsEventSubscriber = ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).registerJsEventSubscriber("updateRoomMemberLimitExemptionInfo");
        if (observableRegisterJsEventSubscriber != null && (observableObserveOn = observableRegisterJsEventSubscriber.observeOn(AndroidSchedulers.mainThread())) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableObserveOn.as(C1634230sWI.LJFF(this))) != null && (disposableLIZ = interfaceC918970Zue.LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 182), 115))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, getCompositeDisposable());
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void Ig(int i) {
        boolean z;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1 = Jg().ll1();
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        interfaceC1162204ZtLl1.setValue(Boolean.valueOf(z));
    }
}
