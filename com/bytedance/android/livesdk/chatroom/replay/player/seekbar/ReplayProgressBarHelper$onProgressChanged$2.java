package com.bytedance.android.livesdk.chatroom.replay.player.seekbar;

import X.InterfaceC1716706h8;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final /* synthetic */ class ReplayProgressBarHelper$onProgressChanged$2 extends FunctionReferenceImpl implements Function4<InterfaceC1716706h8, Float, Boolean, Long, Unit> {
    public static final ReplayProgressBarHelper$onProgressChanged$2 INSTANCE = new ReplayProgressBarHelper$onProgressChanged$2();

    public ReplayProgressBarHelper$onProgressChanged$2() {
        super(4, InterfaceC1716706h8.class, "onProgressChanged", "onProgressChanged(FZJ)V", 0);
    }

    public final void invoke(InterfaceC1716706h8 p0, float f, boolean z, long j) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        p0.ye(f, j, z);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1716706h8 interfaceC1716706h8, Float f, Boolean bool, Long l) {
        invoke(interfaceC1716706h8, f.floatValue(), bool.booleanValue(), l.longValue());
        return Unit.INSTANCE;
    }
}
