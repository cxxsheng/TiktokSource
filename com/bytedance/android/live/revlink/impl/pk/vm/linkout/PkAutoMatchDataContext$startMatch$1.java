package com.bytedance.android.live.revlink.impl.pk.vm.linkout;

import X.InterfaceC1638720sdX;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public final /* synthetic */ class PkAutoMatchDataContext$startMatch$1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
    public PkAutoMatchDataContext$startMatch$1(Object obj) {
        super(1, obj, PkAutoMatchDataContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
        invoke2(interfaceC1638720sdX);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
        ((PkAutoMatchDataContext) this.receiver).pl1(interfaceC1638720sdX);
    }
}
