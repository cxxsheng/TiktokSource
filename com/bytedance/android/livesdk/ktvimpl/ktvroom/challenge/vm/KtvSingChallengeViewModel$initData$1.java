package com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm;

import X.C651400Pa3;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvSingChallengeViewModel$initData$1 extends FunctionReferenceImpl implements Function1<C651400Pa3, Unit> {
    public KtvSingChallengeViewModel$initData$1(Object obj) {
        super(1, obj, KtvSingChallengeViewModel.class, "prepareVideoktvChallenge", "prepareVideoktvChallenge(Lcom/bytedance/android/livesdk/ktvimpl/ktvroom/challenge/model/OpenVideoChallengeOrder;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C651400Pa3 c651400Pa3) {
        invoke2(c651400Pa3);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C651400Pa3 p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        KtvSingChallengeViewModel ktvSingChallengeViewModel = (KtvSingChallengeViewModel) this.receiver;
        ktvSingChallengeViewModel.getClass();
        ktvSingChallengeViewModel.vl1(p0, null);
    }
}
