package com.bytedance.als;

import X.C692300Qyv;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DistinctMutableLiveState<T> extends C692300Qyv<T> {
    public DistinctMutableLiveState(T t2) {
        super(t2);
    }

    @Override // X.C692300Qyv
    public final void LJ(T t2) {
        if (!Intrinsics.areEqual(getValue(), t2)) {
            super.LJ(t2);
        }
    }

    @Override // X.C692300Qyv
    public final void LJFF(T t2) {
        if (!Intrinsics.areEqual(getValue(), t2)) {
            super.LJFF(t2);
        }
    }
}
