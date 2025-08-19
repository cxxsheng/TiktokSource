package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.ui;

import X.C07DV;
import X.InterfaceC1867507Da;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.recycle.ComposePool;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final /* synthetic */ class PanelComposer$resetPanel$4 extends FunctionReferenceImpl implements Function1<C07DV<InterfaceC1867507Da<Object>>, Unit> {
    public PanelComposer$resetPanel$4(Object obj) {
        super(1, obj, PanelComposer.class, "removeElementByReset", "removeElementByReset(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/morepanel/core/element/IComposeElement;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C07DV<InterfaceC1867507Da<Object>> c07dv) {
        invoke2(c07dv);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C07DV<InterfaceC1867507Da<Object>> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        PanelComposer panelComposer = (PanelComposer) this.receiver;
        ComposePool.LIZJ(panelComposer.LJ, p0);
        View viewLJJLIIIJLLLLLLLZ = p0.LJJLIIIJLLLLLLLZ();
        if (viewLJJLIIIJLLLLLLLZ != null) {
            ViewGroup viewGroup = panelComposer.LJI;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLJJLIIIJLLLLLLLZ);
            }
            p0.LJFF();
        }
    }
}
