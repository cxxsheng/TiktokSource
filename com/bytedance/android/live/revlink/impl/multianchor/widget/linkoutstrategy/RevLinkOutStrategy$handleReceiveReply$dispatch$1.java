package com.bytedance.android.live.revlink.impl.multianchor.widget.linkoutstrategy;

import X.C20945516r4;
import X.C20946616rF;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final /* synthetic */ class RevLinkOutStrategy$handleReceiveReply$dispatch$1 extends FunctionReferenceImpl implements Function1<C20945516r4, Unit> {
    public RevLinkOutStrategy$handleReceiveReply$dispatch$1(Object obj) {
        super(1, obj, C20946616rF.class, "dispatch", "dispatch(Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C20945516r4 c20945516r4) {
        invoke2(c20945516r4);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C20945516r4 p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C20946616rF) this.receiver).LIZ(p0);
    }
}
