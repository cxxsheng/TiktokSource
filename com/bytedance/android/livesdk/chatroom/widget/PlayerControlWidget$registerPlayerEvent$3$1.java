package com.bytedance.android.livesdk.chatroom.widget;

import X.InterfaceC1716506h6;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final /* synthetic */ class PlayerControlWidget$registerPlayerEvent$3$1 extends FunctionReferenceImpl implements Function1<InterfaceC1716506h6, Unit> {
    public static final PlayerControlWidget$registerPlayerEvent$3$1 INSTANCE = new PlayerControlWidget$registerPlayerEvent$3$1();

    public PlayerControlWidget$registerPlayerEvent$3$1() {
        super(1, InterfaceC1716506h6.class, "onPlayPause", "onPlayPause()V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1716506h6 interfaceC1716506h6) {
        invoke2(interfaceC1716506h6);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1716506h6 p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        p0.onPlayPause();
    }
}
