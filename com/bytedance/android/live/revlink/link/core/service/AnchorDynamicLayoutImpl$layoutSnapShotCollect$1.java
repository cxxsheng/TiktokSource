package com.bytedance.android.live.revlink.link.core.service;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class AnchorDynamicLayoutImpl$layoutSnapShotCollect$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public AnchorDynamicLayoutImpl$layoutSnapShotCollect$1(Object obj) {
        super(0, obj, AnchorDynamicLayoutImpl.class, "requestLayout", "requestLayout()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AnchorDynamicLayoutImpl anchorDynamicLayoutImpl = (AnchorDynamicLayoutImpl) this.receiver;
        anchorDynamicLayoutImpl.LJFF.LIZ(new AnchorDynamicLayoutImpl$requestLayout$3(anchorDynamicLayoutImpl), new AnchorDynamicLayoutImpl$requestLayout$4(anchorDynamicLayoutImpl));
    }
}
