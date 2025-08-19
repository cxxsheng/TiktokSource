package com.bytedance.android.livesdk.chatroom.replay.player.seekbar;

import X.InterfaceC1716706h8;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public /* synthetic */ class ReplayProgressBarHelper$PlayerProgressListener$onPlayerSeekStart$1 extends FunctionReferenceImpl implements Function1<InterfaceC1716706h8, Unit> {
    public static final ReplayProgressBarHelper$PlayerProgressListener$onPlayerSeekStart$1 INSTANCE = new ReplayProgressBarHelper$PlayerProgressListener$onPlayerSeekStart$1();

    public ReplayProgressBarHelper$PlayerProgressListener$onPlayerSeekStart$1() {
        super(1, InterfaceC1716706h8.class, "onSeekStart", "onSeekStart()V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1716706h8 interfaceC1716706h8) {
        invoke2(interfaceC1716706h8);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1716706h8 p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        p0.onSeekStart();
    }
}
