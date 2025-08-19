package com.bytedance.android.live.revlink.impl.pk.dialog.vm;

import X.C1758440vkd;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class RevLinkAnchorSubViewModel$initData$1$2 extends FunctionReferenceImpl implements Function1<Pair<? extends String, ? extends C1758440vkd>, Unit> {
    public RevLinkAnchorSubViewModel$initData$1$2(Object obj) {
        super(1, obj, RevLinkAnchorSubViewModel.class, "onDataLoadFail", "onDataLoadFail(Lkotlin/Pair;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Pair<String, C1758440vkd> pair) {
        ((RevLinkAnchorSubViewModel) this.receiver).jl1(pair);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends String, ? extends C1758440vkd> pair) {
        invoke2((Pair<String, C1758440vkd>) pair);
        return Unit.INSTANCE;
    }
}
