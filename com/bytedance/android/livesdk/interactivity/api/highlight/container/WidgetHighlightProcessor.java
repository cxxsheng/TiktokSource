package com.bytedance.android.livesdk.interactivity.api.highlight.container;

import X.AbstractC1595480rVn;
import X.C06LK;
import X.InterfaceC1595550rVu;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class WidgetHighlightProcessor extends AbstractC1595480rVn {
    public Element<?> d;
    public final CompositeDisposable e;

    public abstract C06LK LJIILLIIL();

    @Override // X.InterfaceC1595520rVr
    public final boolean LJIIIZ() {
        if (this.d != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1595520rVr
    public void onDestroy() {
        this.e.clear();
    }

    @Override // X.InterfaceC1595520rVr
    public final void LJIILIIL(InterfaceC1595550rVu loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        Element<?> element = this.d;
        if (element != null) {
            loader.LJFF(this, element);
            this.d = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetHighlightProcessor(String id) {
        super(id, 0);
        Intrinsics.checkNotNullParameter(id, "id");
        this.e = new CompositeDisposable();
    }

    @Override // X.InterfaceC1595520rVr
    public void LJIIJJI(InterfaceC1595550rVu loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        if (this.d != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load module twice. HighlightProcessorId=");
            sb.append(getId());
            SafetyGuard.ensureNotReachHere(StringBuilderCache.release(sb));
            return;
        }
        this.d = loader.LJJI(this, LJIILLIIL());
    }

    public final <T> void LJIIZILJ(Class<T> eventType, Function1<? super T, Unit> onEvent) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(eventType).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS893S0100000_9((Function1) onEvent, 13), 262)), this.e);
    }
}
