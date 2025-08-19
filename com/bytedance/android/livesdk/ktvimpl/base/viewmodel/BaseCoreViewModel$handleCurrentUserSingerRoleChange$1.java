package com.bytedance.android.livesdk.ktvimpl.base.viewmodel;

import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.AbstractC909630Zfa;
import X.C0PVZ;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes8.dex */
public /* synthetic */ class BaseCoreViewModel$handleCurrentUserSingerRoleChange$1 extends FunctionReferenceImpl implements Function1<AbstractC909630Zfa<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs>, Unit> {
    public BaseCoreViewModel$handleCurrentUserSingerRoleChange$1(Object obj) {
        super(1, obj, BaseCoreViewModel.class, "listener", "listener(Lcom/bytedance/android/live/core/utils/StateMachine$Transition;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC909630Zfa<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> abstractC909630Zfa) throws JSONException {
        invoke2(abstractC909630Zfa);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC909630Zfa<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> p0) throws JSONException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((BaseCoreViewModel) this.receiver).el1(p0);
    }
}
