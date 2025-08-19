package com.bytedance.android.live.revlink.impl.pk.dialog.vm;

import X.C210175176k;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class RevLinkAnchorSubViewModel$initData$1$3 extends FunctionReferenceImpl implements Function1<Pair<? extends String, ? extends C210175176k>, Unit> {
    public RevLinkAnchorSubViewModel$initData$1$3(Object obj) {
        super(1, obj, RevLinkAnchorSubViewModel.class, "onDateLoadSuccess", "onDateLoadSuccess(Lkotlin/Pair;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Pair<String, C210175176k> pair) {
        ((RevLinkAnchorSubViewModel) this.receiver).ll1(pair);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends String, ? extends C210175176k> pair) {
        invoke2((Pair<String, C210175176k>) pair);
        return Unit.INSTANCE;
    }
}
