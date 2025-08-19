package com.bytedance.android.ec.window.base.utils.playable.controller;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowRestrictMarginAreaProcessor {
    public final Function0<Integer> LIZ;
    public final Function0<Integer> LIZIZ;
    public final Function0<Integer> LIZJ;
    public final Function0<Integer> LIZLLL;

    public static final class Companion {
        public static Function0 LIZ() {
            return AFLambdaS311S0000000_14.get$arr$(134);
        }
    }

    public final void LIZ(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        rect.left += this.LIZ.invoke().intValue();
        rect.top += this.LIZIZ.invoke().intValue();
        rect.right -= this.LIZJ.invoke().intValue();
        rect.bottom -= this.LIZLLL.invoke().intValue();
    }

    public WindowRestrictMarginAreaProcessor(Function0<Integer> leftProvider, Function0<Integer> topProvider, Function0<Integer> rightProvider, Function0<Integer> bottomProvider) {
        Intrinsics.checkNotNullParameter(leftProvider, "leftProvider");
        Intrinsics.checkNotNullParameter(topProvider, "topProvider");
        Intrinsics.checkNotNullParameter(rightProvider, "rightProvider");
        Intrinsics.checkNotNullParameter(bottomProvider, "bottomProvider");
        this.LIZ = leftProvider;
        this.LIZIZ = topProvider;
        this.LIZJ = rightProvider;
        this.LIZLLL = bottomProvider;
    }
}
