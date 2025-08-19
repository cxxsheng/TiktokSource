package com.alibaba.gaiax.adapter;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GXAnalyzeWrapper {
    public final Object expression;

    public GXAnalyzeWrapper(Object expression) {
        Intrinsics.checkNotNullParameter(expression, "expression");
        this.expression = expression;
    }
}
