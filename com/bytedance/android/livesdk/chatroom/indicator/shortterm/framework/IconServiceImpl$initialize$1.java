package com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework;

import X.AbstractC1627460sLN;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final /* synthetic */ class IconServiceImpl$initialize$1 extends FunctionReferenceImpl implements Function1<AbstractC1627460sLN, Unit> {
    public IconServiceImpl$initialize$1(Object obj) {
        super(1, obj, IconServiceImpl.class, "onStiEvent", "onStiEvent(Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1627460sLN abstractC1627460sLN) {
        invoke2(abstractC1627460sLN);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC1627460sLN p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((IconServiceImpl) this.receiver).onStiEvent(p0);
    }
}
