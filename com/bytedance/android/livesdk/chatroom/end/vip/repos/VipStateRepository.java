package com.bytedance.android.livesdk.chatroom.end.vip.repos;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* loaded from: classes25.dex */
public final class VipStateRepository implements Disposable {
    public boolean b;
    public final CompositeDisposable a = new CompositeDisposable();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(81));

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.b = true;
        this.a.clear();
    }

    public final BehaviorSubject LIZ(boolean z) {
        ((BehaviorSubject) this.c.getValue()).onNext(Boolean.valueOf(z));
        if (!z) {
            RxUtilKt.LIZIZ(((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).registerJsEventSubscriber("subscription.vipsendnewpurchase").subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1067), 465)), this.a);
        }
        return (BehaviorSubject) this.c.getValue();
    }
}
