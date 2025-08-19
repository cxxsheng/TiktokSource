package com.bytedance.android.live.revlink.impl.multianchor.player.layoutmanager;

import X.C17EU;
import X.C903170ZOm;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class StreamLayoutManager$shouldDeal$1 extends FunctionReferenceImpl implements Function1<C17EU, Unit> {
    public StreamLayoutManager$shouldDeal$1(Object obj) {
        super(1, obj, StreamLayoutManager.class, "relayoutPlayer", "relayoutPlayer(Lcom/bytedance/android/live/revlink/impl/player/PlayerLayout;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C17EU c17eu) {
        invoke2(c17eu);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C17EU p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((StreamLayoutManager) this.receiver).LIZ.invoke(new C903170ZOm(p0.LIZ, p0.LIZIZ, p0.LIZJ, p0.LIZLLL));
    }
}
