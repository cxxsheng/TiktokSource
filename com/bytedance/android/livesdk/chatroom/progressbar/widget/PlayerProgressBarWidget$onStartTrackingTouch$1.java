package com.bytedance.android.livesdk.chatroom.progressbar.widget;

import X.InterfaceC1716506h6;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public /* synthetic */ class PlayerProgressBarWidget$onStartTrackingTouch$1 extends FunctionReferenceImpl implements Function2<InterfaceC1716506h6, Boolean, Unit> {
    public static final PlayerProgressBarWidget$onStartTrackingTouch$1 INSTANCE = new PlayerProgressBarWidget$onStartTrackingTouch$1();

    public PlayerProgressBarWidget$onStartTrackingTouch$1() {
        super(2, InterfaceC1716506h6.class, "onProgressBarStartTracking", "onProgressBarStartTracking(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1716506h6 interfaceC1716506h6, Boolean bool) {
        invoke(interfaceC1716506h6, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(InterfaceC1716506h6 p0, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        p0.X();
    }
}
