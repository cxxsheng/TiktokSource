package com.bytedance.android.live.broadcastgame;

import X.C1859907Ac;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public /* synthetic */ class AudienceInteractPlayBehavior$registerShowPanelEvent$1 extends FunctionReferenceImpl implements Function1<C1859907Ac, Unit> {
    public AudienceInteractPlayBehavior$registerShowPanelEvent$1(Object obj) {
        super(1, obj, AudienceInteractPlayBehavior.class, "onPanelEvent", "onPanelEvent(Lcom/bytedance/android/live/broadcastgame/api/openplatform/OpenGamePanelEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1859907Ac c1859907Ac) {
        invoke2(c1859907Ac);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1859907Ac p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((AudienceInteractPlayBehavior) this.receiver).onPanelEvent(p0);
    }
}
