package com.bytedance.android.gamecp.business.gamedetail.base.track;

import X.C19697811vJ;
import X.InterfaceC19653411o9;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ViewExposureHelper<T> implements InterfaceC19653411o9 {
    public final /* synthetic */ C19697811vJ a = new C19697811vJ(50, false, 0.0f, false, null, 62);
    public T b;
    public View c;
    public Function2<? super Boolean, ? super T, Unit> d;

    @Override // X.InterfaceC19653411o9
    public final void LIZ() {
        this.a.LIZ();
    }

    @Override // X.InterfaceC19653411o9
    public final void LIZIZ(View view, Function2<? super Boolean, ? super Float, Unit> appearObserver) {
        Intrinsics.checkNotNullParameter(appearObserver, "appearObserver");
        this.a.LIZIZ(view, appearObserver);
    }

    public final void LIZJ(View view, Function2<? super Boolean, ? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(block, "block");
        this.c = view;
        this.d = block;
        LIZIZ(this.c, new ALambdaS976S0100000_39(this, 3));
    }
}
