package com.bytedance.android.livesdk.ktvimpl.ktvroom.widget;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvMvControlAreaWidget$onRoomContextInit$4 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public KtvMvControlAreaWidget$onRoomContextInit$4(Object obj) {
        super(1, obj, KtvMvControlAreaWidget.class, "updateControlButtonVisibilityForChallenge", "updateControlButtonVisibilityForChallenge(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((KtvMvControlAreaWidget) this.receiver).vh(z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
