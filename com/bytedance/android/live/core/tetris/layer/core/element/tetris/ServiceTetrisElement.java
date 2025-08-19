package com.bytedance.android.live.core.tetris.layer.core.element.tetris;

import X.C067P;
import X.C068G;
import X.C06LG;
import X.C06LM;
import X.C06LO;
import X.InterfaceC1622506Gu;
import X.InterfaceC1631406Kf;
import X.InterfaceC1634206Lh;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.tetris.IDSLContainerProvider;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ServiceTetrisElement extends C06LM<Tetris> implements InterfaceC1634206Lh {
    public final TetrisElementAttribute l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1622506Gu f5747m;
    public final C067P n;
    public final C068G o;
    public final Lazy p;
    public final List<Element<?>> q;

    @Override // X.C06LM, com.bytedance.android.live.core.tetris.layer.core.element.Element, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final Object LJIIIIZZ() {
        return LJIIL();
    }

    public final C06LO LJIIL() {
        return (C06LO) this.p.getValue();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final InterfaceC1631406Kf LJIIIZ() {
        if (LJIIL() instanceof InterfaceC1631406Kf) {
            IDSLContainerProvider iDSLContainerProviderLJIIL = LJIIL();
            Intrinsics.checkNotNull(iDSLContainerProviderLJIIL, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.event.ElementEventResolver");
            return (InterfaceC1631406Kf) iDSLContainerProviderLJIIL;
        }
        return null;
    }

    @Override // X.C06LM
    public final void LJIIJJI() {
        C06LG c06lg = this.d;
        if (c06lg != null) {
            c06lg.LIZLLL(this, LJIIL());
        }
        getLifecycleCompat().addObserver(LJIIL());
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final void LJIIJ() {
        LJIIL().LJJIJ();
        ((ArrayList) this.q).clear();
        getLifecycleCompat().removeObserver(LJIIL());
        C06LG c06lg = this.d;
        if (c06lg != null) {
            c06lg.LIZJ(this, LJIIL());
        }
    }

    @Override // X.InterfaceC1634206Lh
    public final void LIZ(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        ((ArrayList) this.q).remove(element);
    }

    @Override // X.InterfaceC1634206Lh
    public final void LIZIZ(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (!((ArrayList) this.q).contains(element)) {
            ((ArrayList) this.q).add(element);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceTetrisElement(TetrisElementAttribute tetrisAttribute, InterfaceC1622506Gu elementFactory, LayerContext context, C067P processChains, C068G vmProvider) {
        super(context);
        Intrinsics.checkNotNullParameter(tetrisAttribute, "tetrisAttribute");
        Intrinsics.checkNotNullParameter(elementFactory, "elementFactory");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(processChains, "processChains");
        Intrinsics.checkNotNullParameter(vmProvider, "vmProvider");
        this.l = tetrisAttribute;
        this.f5747m = elementFactory;
        this.n = processChains;
        this.o = vmProvider;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 33));
        this.q = new ArrayList();
    }
}
