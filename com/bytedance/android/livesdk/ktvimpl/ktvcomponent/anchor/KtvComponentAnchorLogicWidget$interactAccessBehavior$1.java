package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public /* synthetic */ class KtvComponentAnchorLogicWidget$interactAccessBehavior$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public KtvComponentAnchorLogicWidget$interactAccessBehavior$1(Object obj) {
        super(1, obj, KtvComponentAnchorLogicWidget.class, "onAccessClick", "onAccessClick(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((KtvComponentAnchorLogicWidget) this.receiver).uh(p0);
    }
}
