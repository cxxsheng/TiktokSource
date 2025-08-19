package com.bytedance.android.live.impl;

import com.bytedance.android.live.impl.strategy.Strategy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public /* synthetic */ class StrategyManager$init$1 extends FunctionReferenceImpl implements Function1<Strategy, Unit> {
    public StrategyManager$init$1(Object obj) {
        super(1, obj, StrategyManager.class, "initSource", "initSource(Lcom/bytedance/android/live/impl/strategy/Strategy;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Strategy strategy) {
        invoke2(strategy);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Strategy p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((StrategyManager) this.receiver).LIZLLL(p0, false);
    }
}
