package com.bytedance.android.live.revenuelink.connect;

import X.C20961716tg;
import X.InterfaceC1638720sdX;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public final /* synthetic */ class LinkOutManager$attach$1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
    public LinkOutManager$attach$1(Object obj) {
        super(1, obj, C20961716tg.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
        invoke2(interfaceC1638720sdX);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
        ((C20961716tg) this.receiver).LJIIJ(interfaceC1638720sdX, true);
    }
}
