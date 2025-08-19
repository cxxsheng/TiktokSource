package com.bytedance.android.livesdk.interactivity.like.controller;

import X.InterfaceC1609480rsN;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public /* synthetic */ class DiggCountFlipperLayoutControllerImpl$ensureStarted$4$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public DiggCountFlipperLayoutControllerImpl$ensureStarted$4$1$1(Object obj) {
        super(1, obj, InterfaceC1609480rsN.class, "setContentDescription", "setContentDescription(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InterfaceC1609480rsN) this.receiver).setContentDescription(p0);
    }
}
