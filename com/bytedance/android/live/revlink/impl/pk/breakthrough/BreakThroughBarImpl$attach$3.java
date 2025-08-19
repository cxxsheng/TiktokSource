package com.bytedance.android.live.revlink.impl.pk.breakthrough;

import X.C0QFA;
import X.InterfaceC20966116uO;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class BreakThroughBarImpl$attach$3 extends FunctionReferenceImpl implements Function1<C0QFA, Unit> {
    public BreakThroughBarImpl$attach$3(Object obj) {
        super(1, obj, BreakThroughBarImpl.class, "onPlatformConfigChanged", "onPlatformConfigChanged(Lcom/bytedance/android/platform/PlatformConfig;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0QFA c0qfa) {
        invoke2(c0qfa);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0QFA c0qfa) {
        BreakThroughBarImpl breakThroughBarImpl = (BreakThroughBarImpl) this.receiver;
        if (breakThroughBarImpl.d.LIZ()) {
            InterfaceC20966116uO interfaceC20966116uO = breakThroughBarImpl.e;
            breakThroughBarImpl.d.isPortrait();
            interfaceC20966116uO.LJII();
        }
    }
}
