package com.bytedance.android.live.revlink.impl.pk.feedview;

import X.ViewTreeObserverOnGlobalLayoutListenerC21029217Ax;
import com.bytedance.android.livesdkapi.view.IRenderView;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class FeedPkWidget$lynxWidget$1 extends FunctionReferenceImpl implements Function0<Pair<? extends Integer, ? extends Integer>> {
    public FeedPkWidget$lynxWidget$1(Object obj) {
        super(0, obj, FeedPkWidget.class, "getPlayerWH", "getPlayerWH()Lkotlin/Pair;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Pair<? extends Integer, ? extends Integer> invoke() {
        int width;
        ViewTreeObserverOnGlobalLayoutListenerC21029217Ax viewTreeObserverOnGlobalLayoutListenerC21029217Ax = ((FeedPkWidget) this.receiver).f.LJIIJ;
        viewTreeObserverOnGlobalLayoutListenerC21029217Ax.getClass();
        IRenderView iRenderView = viewTreeObserverOnGlobalLayoutListenerC21029217Ax.d;
        int height = 0;
        if (iRenderView != null) {
            width = iRenderView.getWidth();
        } else {
            width = 0;
        }
        Integer numValueOf = Integer.valueOf(width);
        IRenderView iRenderView2 = viewTreeObserverOnGlobalLayoutListenerC21029217Ax.d;
        if (iRenderView2 != null) {
            height = iRenderView2.getHeight();
        }
        return new Pair<>(numValueOf, Integer.valueOf(height));
    }
}
