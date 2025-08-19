package com.bytedance.android.live.revlink.impl.pk.scopeservice;

import X.C0QFA;
import X.InterfaceC20966216uP;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class PkLynxInfoImpl$attach$7 extends FunctionReferenceImpl implements Function1<C0QFA, Unit> {
    public PkLynxInfoImpl$attach$7(Object obj) {
        super(1, obj, PkLynxInfoImpl.class, "onPlatformConfigChanged", "onPlatformConfigChanged(Lcom/bytedance/android/platform/PlatformConfig;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0QFA c0qfa) {
        invoke2(c0qfa);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0QFA c0qfa) {
        PkLynxInfoImpl pkLynxInfoImpl = (PkLynxInfoImpl) this.receiver;
        if (pkLynxInfoImpl.d.LIZ()) {
            InterfaceC20966216uP interfaceC20966216uP = pkLynxInfoImpl.f;
            pkLynxInfoImpl.d.isPortrait();
            interfaceC20966216uP.LJI();
        }
    }
}
