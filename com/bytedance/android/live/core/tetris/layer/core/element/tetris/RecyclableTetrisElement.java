package com.bytedance.android.live.core.tetris.layer.core.element.tetris;

import X.C067P;
import X.C068G;
import X.C06LG;
import X.C1699506eM;
import X.InterfaceC1622506Gu;
import X.InterfaceC1631406Kf;
import X.InterfaceC1634206Lh;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.template.IExtraInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RecyclableTetrisElement extends Element implements InterfaceC1634206Lh {

    /* renamed from: t, reason: collision with root package name */
    public static final Map<Class<TetrisElementAttribute>, View> f5745t = new HashMap();
    public final TetrisElementAttribute l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1622506Gu f5746m;
    public final LayerContext n;
    public final C067P o;
    public final C068G p;
    public final Lazy q;
    public final Lazy r;
    public final List<Element<?>> s;

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final Object LJIIIIZZ() {
        return LJIIJJI();
    }

    public final Tetris LJIIJJI() {
        return (Tetris) this.r.getValue();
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
        ViewGroup viewGroup;
        LJIIJJI().LJJIJ();
        if (this.l.recyclable()) {
            View viewLJJIJIIJIL = LJIIJJI().LJJIJIIJIL();
            ViewParent parent = viewLJJIJIIJIL.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLJJIJIIJIL);
            }
        }
        ((ArrayList) this.s).clear();
        getLifecycleCompat().removeObserver(LJIIJJI());
        C06LG c06lg = this.d;
        if (c06lg != null) {
            c06lg.LIZJ(this, LJIIJJI());
        }
    }

    @Override // X.InterfaceC1634206Lh
    public final void LIZ(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        ((ArrayList) this.s).remove(element);
    }

    @Override // X.InterfaceC1634206Lh
    public final void LIZIZ(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (!((ArrayList) this.s).contains(element)) {
            ((ArrayList) this.s).add(element);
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
        View viewLJJIIZ = LJIIJJI().LJJIIZ((C1699506eM) this.q.getValue());
        ((HashMap) f5745t).put(this.l.getClass(), viewLJJIIZ);
        Tetris tetrisLJIIJJI = LJIIJJI();
        tetrisLJIIJJI.getClass();
        Intrinsics.checkNotNullParameter(viewLJJIIZ, "<set-?>");
        tetrisLJIIJJI.h = viewLJJIIZ;
        return viewLJJIIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclableTetrisElement(TetrisElementAttribute tetrisAttribute, InterfaceC1622506Gu elementFactory, LayerContext context, C067P processChains, C068G vmProvider) {
        super(context);
        Intrinsics.checkNotNullParameter(tetrisAttribute, "tetrisAttribute");
        Intrinsics.checkNotNullParameter(elementFactory, "elementFactory");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(processChains, "processChains");
        Intrinsics.checkNotNullParameter(vmProvider, "vmProvider");
        this.l = tetrisAttribute;
        this.f5746m = elementFactory;
        this.n = context;
        this.o = processChains;
        this.p = vmProvider;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 31));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 32));
        this.s = new ArrayList();
    }
}
