package com.bytedance.android.live.core.tetris.layer.core.element.tetris;

import X.C067P;
import X.C068G;
import X.C06LG;
import X.C1699506eM;
import X.InterfaceC1622506Gu;
import X.InterfaceC1631406Kf;
import X.InterfaceC1634206Lh;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.template.IExtraInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class TetrisElement extends Element<Tetris> implements InterfaceC1634206Lh {
    public final TetrisElementAttribute l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1622506Gu f5748m;
    public final C067P n;
    public final C068G o;
    public final Lazy p;
    public final List<Element<?>> q;

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final Tetris LJIIIIZZ() {
        return LJIIJJI();
    }

    public final Tetris LJIIJJI() {
        return (Tetris) this.p.getValue();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final InterfaceC1631406Kf LJIIIZ() {
        if (LJIIJJI() instanceof InterfaceC1631406Kf) {
            IExtraInfo iExtraInfoLJIIJJI = LJIIJJI();
            Intrinsics.checkNotNull(iExtraInfoLJIIJJI, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.event.ElementEventResolver");
            return (InterfaceC1631406Kf) iExtraInfoLJIIJJI;
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final void LJIIJ() {
        LJIIJJI().LJJIJ();
        ((ArrayList) this.q).clear();
        getLifecycleCompat().removeObserver(LJIIJJI());
        C06LG c06lg = this.d;
        if (c06lg != null) {
            c06lg.LIZJ(this, LJIIJJI());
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

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final void onViewCreated(View view) {
        C06LG c06lg = this.d;
        if (c06lg != null) {
            c06lg.LIZLLL(this, LJIIJJI());
        }
        getLifecycleCompat().addObserver(LJIIJJI());
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final View LIZLLL(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Tetris tetrisLJIIJJI = LJIIJJI();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        View viewLJJIIZ = tetrisLJIIJJI.LJJIIZ(new C1699506eM(layoutInflaterFrom));
        Tetris tetrisLJIIJJI2 = LJIIJJI();
        tetrisLJIIJJI2.getClass();
        Intrinsics.checkNotNullParameter(viewLJJIIZ, "<set-?>");
        tetrisLJIIJJI2.h = viewLJJIIZ;
        return viewLJJIIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TetrisElement(TetrisElementAttribute tetrisAttribute, InterfaceC1622506Gu elementFactory, LayerContext context, C067P processChains, C068G vmProvider) {
        super(context);
        Intrinsics.checkNotNullParameter(tetrisAttribute, "tetrisAttribute");
        Intrinsics.checkNotNullParameter(elementFactory, "elementFactory");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(processChains, "processChains");
        Intrinsics.checkNotNullParameter(vmProvider, "vmProvider");
        this.l = tetrisAttribute;
        this.f5748m = elementFactory;
        this.n = processChains;
        this.o = vmProvider;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 34));
        this.q = new ArrayList();
    }
}
