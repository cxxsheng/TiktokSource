package com.bytedance.android.livesdk.chatroom.progressbar.widget;

import X.InterfaceC1716506h6;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public /* synthetic */ class PlayerProgressBarWidget$onProgressChanged$2 extends FunctionReferenceImpl implements Function3<InterfaceC1716506h6, Float, Boolean, Unit> {
    public static final PlayerProgressBarWidget$onProgressChanged$2 INSTANCE = new PlayerProgressBarWidget$onProgressChanged$2();

    public PlayerProgressBarWidget$onProgressChanged$2() {
        super(3, InterfaceC1716506h6.class, "onProgressChanged", "onProgressChanged(FZ)V", 0);
    }

    public final void invoke(InterfaceC1716506h6 p0, float f, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        p0.Y(z);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1716506h6 interfaceC1716506h6, Float f, Boolean bool) {
        invoke(interfaceC1716506h6, f.floatValue(), bool.booleanValue());
        return Unit.INSTANCE;
    }
}
