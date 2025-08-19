package com.bytedance.android.livesdk.ktvimpl.ktvroom.widget;

import X.C649480PSt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvControlArea$onRoomContextInit$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public KtvControlArea$onRoomContextInit$2(Object obj) {
        super(1, obj, C649480PSt.class, "updateControlButtonVisibilityForChallenge", "updateControlButtonVisibilityForChallenge(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((C649480PSt) this.receiver).LIZLLL(z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
