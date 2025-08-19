package com.bytedance.android.livesdk.chatroom.replay.player.seekbar;

import X.InterfaceC1716706h8;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public /* synthetic */ class ReplayProgressBarHelper$subscribeGestureEvent$1$2 extends FunctionReferenceImpl implements Function2<InterfaceC1716706h8, Boolean, Unit> {
    public static final ReplayProgressBarHelper$subscribeGestureEvent$1$2 INSTANCE = new ReplayProgressBarHelper$subscribeGestureEvent$1$2();

    public ReplayProgressBarHelper$subscribeGestureEvent$1$2() {
        super(2, InterfaceC1716706h8.class, "onProgressBarStopTracking", "onProgressBarStopTracking(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1716706h8 interfaceC1716706h8, Boolean bool) {
        invoke(interfaceC1716706h8, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(InterfaceC1716706h8 p0, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        p0.LLIILZL();
    }
}
