package com.bytedance.android.live.profile.seeselftransition;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes16.dex */
public /* synthetic */ class NewProfileSeeSelfTransitionDialogLauncher$ensureTransitionDialogHolder$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public NewProfileSeeSelfTransitionDialogLauncher$ensureTransitionDialogHolder$1$1(Object obj) {
        super(0, obj, NewProfileSeeSelfTransitionDialogLauncher.class, "onSeeSelfTransitionDialogHolderDestroy", "onSeeSelfTransitionDialogHolderDestroy()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((NewProfileSeeSelfTransitionDialogLauncher) this.receiver).LIZJ = null;
    }
}
