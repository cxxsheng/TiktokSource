package com.bytedance.android.ec.yata.event.ability.request;

import X.C0E62;
import X.C0E66;
import X.C363730E7s;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS281S0300000_7;

/* loaded from: classes53.dex */
public final class RequestEventSubscribe extends AbsASyncHandleFunction {
    public final IYaTaInstance LIZ;

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction, X.InterfaceC20318814Vr
    public final C363730E7s LIZ() {
        return new C363730E7s(true, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"query", "body"}));
    }

    public RequestEventSubscribe(IYaTaInstance iYaTaInstance) {
        this.LIZ = iYaTaInstance;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 c0e62, Function1<? super C0E66, Unit> function1) {
        this.LIZ.LJIIJJI().LJFF().LIZJ("execute-event-request", new ALambdaS281S0300000_7(this, c0e62, function1, 2));
    }
}
