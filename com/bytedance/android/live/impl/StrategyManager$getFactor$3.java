package com.bytedance.android.live.impl;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public /* synthetic */ class StrategyManager$getFactor$3 extends FunctionReferenceImpl implements Function2<List<? extends String>, Boolean, Unit> {
    public StrategyManager$getFactor$3(Object obj) {
        super(2, obj, StrategyManager.class, "updateCharacter", "updateCharacter(Ljava/util/List;Z)V", 0);
    }

    public final void invoke(List<String> p0, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        StrategyManager.LJ(p0, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list, Boolean bool) {
        invoke((List<String>) list, bool.booleanValue());
        return Unit.INSTANCE;
    }
}
