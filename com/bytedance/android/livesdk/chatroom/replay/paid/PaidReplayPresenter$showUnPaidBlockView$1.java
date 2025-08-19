package com.bytedance.android.livesdk.chatroom.replay.paid;

import X.C075G;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes34.dex */
public final /* synthetic */ class PaidReplayPresenter$showUnPaidBlockView$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public PaidReplayPresenter$showUnPaidBlockView$1(Object obj) {
        super(0, obj, PaidReplayPresenter.class, "onBlockShow", "onBlockShow()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        PaidReplayPresenter paidReplayPresenter = (PaidReplayPresenter) this.receiver;
        C075G c075gLJ = paidReplayPresenter.LJ();
        if (c075gLJ != null) {
            c075gLJ.LIZ(paidReplayPresenter.g);
        }
    }
}
