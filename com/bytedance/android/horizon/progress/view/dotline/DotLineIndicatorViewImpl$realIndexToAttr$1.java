package com.bytedance.android.horizon.progress.view.dotline;

import X.C975510bNq;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes17.dex */
public final /* synthetic */ class DotLineIndicatorViewImpl$realIndexToAttr$1 extends FunctionReferenceImpl implements Function3<Integer, Integer, Float, Integer> {
    public DotLineIndicatorViewImpl$realIndexToAttr$1(C975510bNq c975510bNq) {
        super(3, c975510bNq, C975510bNq.class, "calculateFractionInt", "calculateFractionInt(IIF)I", 0);
    }

    public final int invoke(int i, int i2, float f) {
        this.receiver.getClass();
        return (int) ((i * (1 - f)) + (i2 * f));
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2, Float f) {
        return Integer.valueOf(invoke(num.intValue(), num2.intValue(), f.floatValue()));
    }
}
