package com.bytedance.android.live.revlink.link.domain.anchorimpl;

import X.C20864816e3;
import X.C405730Fom;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class CoreContext$attach$2 extends FunctionReferenceImpl implements Function1<C405730Fom, Unit> {
    public CoreContext$attach$2(Object obj) {
        super(1, obj, CoreContext.class, "onSwitchScene", "onSwitchScene(Lcom/bytedance/android/live/revlink/link/infra/lifecontrol/context/SwitchSceneEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C405730Fom c405730Fom) {
        invoke2(c405730Fom);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C405730Fom p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        CoreContext coreContext = (CoreContext) this.receiver;
        coreContext.getClass();
        if (C20864816e3.LIZ()) {
            if (p0.LIZ) {
                coreContext.LJI.kl1();
            }
        } else {
            coreContext.LJIIJ.LJIILL();
            coreContext.LJI.kl1();
            coreContext.LJIIJ.LJIILIIL();
        }
    }
}
