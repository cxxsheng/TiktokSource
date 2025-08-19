package com.bytedance.android.live.profit.vote.ui;

import X.C17OM;
import X.C17S1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class VoteIconModel$onCreate$1 extends FunctionReferenceImpl implements Function1<C17OM, Unit> {
    public VoteIconModel$onCreate$1(Object obj) {
        super(1, obj, VoteIconModel.class, "moveToState", "moveToState(Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C17OM c17om) {
        invoke2(c17om);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C17OM p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C17S1) this.receiver).LJII(p0);
    }
}
