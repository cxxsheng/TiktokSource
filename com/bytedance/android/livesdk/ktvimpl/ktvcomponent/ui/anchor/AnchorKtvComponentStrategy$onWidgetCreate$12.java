package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.anchor;

import X.C0C5T;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class AnchorKtvComponentStrategy$onWidgetCreate$12 extends FunctionReferenceImpl implements Function1<C0C5T, Unit> {
    public AnchorKtvComponentStrategy$onWidgetCreate$12(Object obj) {
        super(1, obj, AnchorKtvComponentStrategy.class, "onAudienceInteractChangedEvent", "onAudienceInteractChangedEvent(Lcom/bytedance/android/livesdk/chatroom/event/AudienceInteractChangedEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0C5T c0c5t) {
        invoke2(c0c5t);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0C5T p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((AnchorKtvComponentStrategy) this.receiver).onAudienceInteractChangedEvent(p0);
    }
}
