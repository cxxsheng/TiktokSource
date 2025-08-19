package com.bytedance.android.live.profit.vote.model;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public /* synthetic */ class VoteService$runWithBackendData$1$1 extends FunctionReferenceImpl implements Function1<IVoteModel, Unit> {
    public VoteService$runWithBackendData$1$1(Object obj) {
        super(1, obj, VoteService.class, "onVoteFetch", "onVoteFetch(Lcom/bytedance/android/live/profit/vote/model/IVoteModel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(IVoteModel iVoteModel) {
        invoke2(iVoteModel);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(IVoteModel p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((VoteService) this.receiver).LJFF(p0);
    }
}
