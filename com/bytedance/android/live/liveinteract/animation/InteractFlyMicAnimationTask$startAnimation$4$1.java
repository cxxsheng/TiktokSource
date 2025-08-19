package com.bytedance.android.live.liveinteract.animation;

import X.InterfaceC1895210zJE;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public /* synthetic */ class InteractFlyMicAnimationTask$startAnimation$4$1 extends FunctionReferenceImpl implements Function2<InterfaceC1895210zJE, Boolean, Unit> {
    public InteractFlyMicAnimationTask$startAnimation$4$1(Object obj) {
        super(2, obj, InteractFlyMicAnimationTask.class, "onTaskletExecuteFunc", "onTaskletExecuteFunc(Lcom/bytedance/android/live/liveinteract/animation/tasklet/ITasklet;Z)V", 0);
    }

    public final void invoke(InterfaceC1895210zJE p0, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InteractFlyMicAnimationTask) this.receiver).LJIIL(p0, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1895210zJE interfaceC1895210zJE, Boolean bool) {
        invoke(interfaceC1895210zJE, bool.booleanValue());
        return Unit.INSTANCE;
    }
}
