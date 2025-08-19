package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel;

import X.C1644670sn8;
import X.InterfaceC1616790s4A;
import X.InterfaceC1648120ssh;
import Y.AConsumerS119S0100000_32;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class AbsGiftStateMachineViewModel {
    public final LifecycleOwner a;
    public final NextLiveData<InterfaceC1648120ssh> b;
    public final Disposable c;
    public final CompositeDisposable d;

    public abstract void LIZJ(GiftStateMachineConfig.Event event);

    public void LIZ() {
        Disposable disposable = this.c;
        if (disposable != null && !disposable.isDisposed()) {
            this.c.dispose();
        }
        this.d.clear();
    }

    public AbsGiftStateMachineViewModel(LifecycleOwner owner) {
        Disposable disposableSubscribe;
        InterfaceC1616790s4A<GiftStateMachineConfig.Event> interfaceC1616790s4AJl1;
        PublishSubject publishSubjectOnEvent;
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a = owner;
        this.b = new NextLiveData<>();
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1616790s4AJl1 = giftContextLIZIZ.jl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AJl1.onEvent()) != null) {
            disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 297), 189));
        } else {
            disposableSubscribe = null;
        }
        this.c = disposableSubscribe;
        this.d = new CompositeDisposable();
    }

    public final InterfaceC1648120ssh LIZIZ(LifecycleOwner lifecycleOwner, Observer<InterfaceC1648120ssh> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        NextLiveData<InterfaceC1648120ssh> nextLiveData = this.b;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.a;
        }
        nextLiveData.observe(lifecycleOwner, observer);
        return this.b.getValue();
    }
}
