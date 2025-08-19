package com.bytedance.android.live.revlink.link.core.service;

import X.C20977416wD;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final /* synthetic */ class AnchorDynamicLayoutImpl$requestLayout$3 extends FunctionReferenceImpl implements Function1<C20977416wD, Unit> {
    public AnchorDynamicLayoutImpl$requestLayout$3(Object obj) {
        super(1, obj, AnchorDynamicLayoutImpl.class, "onSnapShotRefresh", "onSnapShotRefresh(Lcom/bytedance/android/live/revlink/link/core/layoutstatus/RequestLayoutSnapShot;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C20977416wD c20977416wD) {
        invoke2(c20977416wD);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C20977416wD p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((AnchorDynamicLayoutImpl) this.receiver).LIZJ(p0);
    }
}
