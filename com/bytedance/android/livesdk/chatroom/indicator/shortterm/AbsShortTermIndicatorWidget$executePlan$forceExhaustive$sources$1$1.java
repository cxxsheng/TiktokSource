package com.bytedance.android.livesdk.chatroom.indicator.shortterm;

import io.reactivex.subjects.CompletableSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes27.dex */
public /* synthetic */ class AbsShortTermIndicatorWidget$executePlan$forceExhaustive$sources$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public AbsShortTermIndicatorWidget$executePlan$forceExhaustive$sources$1$1(Object obj) {
        super(0, obj, CompletableSubject.class, "onComplete", "onComplete()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((CompletableSubject) this.receiver).onComplete();
    }
}
