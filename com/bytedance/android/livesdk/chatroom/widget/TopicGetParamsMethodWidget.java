package com.bytedance.android.livesdk.chatroom.widget;

import X.AbstractC1419370mvk;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS834S0100000_3;

/* loaded from: classes34.dex */
public final class TopicGetParamsMethodWidget extends LiveWidget {
    public final CompositeDisposable a = new CompositeDisposable();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 316));

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.a.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        IBrowserService iBrowserService;
        Observable<Unit> observableRegisterExternalMethodFactory;
        Disposable disposableSubscribe;
        super.onCreate();
        AbstractC1419370mvk abstractC1419370mvk = (AbstractC1419370mvk) this.b.getValue();
        if (abstractC1419370mvk != null && (iBrowserService = (IBrowserService) ServiceManager.getService(IBrowserService.class)) != null && (observableRegisterExternalMethodFactory = iBrowserService.registerExternalMethodFactory(abstractC1419370mvk)) != null && (disposableSubscribe = observableRegisterExternalMethodFactory.subscribe()) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.a);
        }
    }
}
