package com.bytedance.android.livesdk.ktvimpl.base.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class BaseCoreViewModel$initAnchorController$anchorController$1 extends FunctionReferenceImpl implements Function2<Integer, Long, Unit> {
    public BaseCoreViewModel$initAnchorController$anchorController$1(Object obj) {
        super(2, obj, BaseCoreViewModel.class, "updateSingerState", "updateSingerState(IJ)V", 0);
    }

    public final void invoke(int i, long j) {
        ((BaseCoreViewModel) this.receiver).jl1(i, j);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Long l) {
        invoke(num.intValue(), l.longValue());
        return Unit.INSTANCE;
    }
}
