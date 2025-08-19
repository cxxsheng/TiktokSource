package com.bytedance.android.ec.yata.event.common;

import X.C0E62;
import X.C0E66;
import X.C363730E7s;
import X.InterfaceC20318814Vr;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS480S0200000_7;

/* loaded from: classes53.dex */
public abstract class AbsASyncHandleFunction implements InterfaceC20318814Vr {
    public abstract void LIZJ(C0E62 c0e62, Function1<? super C0E66, Unit> function1);

    @Override // X.InterfaceC20318814Vr
    public C363730E7s LIZ() {
        return new C363730E7s(true, CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // X.InterfaceC20318814Vr
    public final void LIZIZ(C0E62 c0e62, Function1<? super C0E66, Unit> function1) {
        LIZJ(c0e62, new ALambdaS480S0200000_7(c0e62, function1, 10));
    }
}
