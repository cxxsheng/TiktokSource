package com.bytedance.android.live.impl;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public /* synthetic */ class StrategyManager$getFactor$1 extends FunctionReferenceImpl implements Function1<List<? extends String>, Unit> {
    public StrategyManager$getFactor$1(Object obj) {
        super(1, obj, StrategyManager.class, "updateCharacter", "updateCharacter(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list) {
        invoke2((List<String>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<String> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        StrategyManager.LJ(p0, false);
    }
}
