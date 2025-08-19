package com.bytedance.android.live.revlink.link.domain.streammix;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class NormalStreamMixStrategy$attach$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public NormalStreamMixStrategy$attach$2(Object obj) {
        super(0, obj, NormalStreamMixStrategy.class, "refreshMixStrategy", "refreshMixStrategy()V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((NormalStreamMixStrategy) this.receiver).LJJJJJL();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }
}
