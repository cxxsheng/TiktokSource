package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.C0QFA;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class BreakThroughUIOperationImpl$attach$2 extends FunctionReferenceImpl implements Function1<C0QFA, Unit> {
    public BreakThroughUIOperationImpl$attach$2(Object obj) {
        super(1, obj, BreakThroughUIOperationImpl.class, "onPlatformChange", "onPlatformChange(Lcom/bytedance/android/platform/PlatformConfig;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0QFA c0qfa) {
        invoke2(c0qfa);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0QFA c0qfa) {
        ((BreakThroughUIOperationImpl) this.receiver).f.setValue(c0qfa);
    }
}
