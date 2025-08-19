package com.bytedance.android.live.broadcast.preview;

import X.InterfaceC1449320ni3;
import X.InterfaceC1449330ni4;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* loaded from: classes25.dex */
public final class PreviewTouchEventDelegate implements InterfaceC1449330ni4 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(144));

    public final InterfaceC1449320ni3 LIZLLL() {
        return (InterfaceC1449320ni3) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1449330ni4
    public final void processLongPressEvent(float f, float f2) {
        LIZLLL().processLongPressEvent(f, f2);
    }

    @Override // X.InterfaceC1449330ni4
    public final void processScaleEvent(float f, float f2) {
        LIZLLL().processScaleEvent(f, f2);
    }

    @Override // X.InterfaceC1449330ni4
    public final void processTouchEvent(float f, float f2) {
        LIZLLL().processTouchEvent(f, f2);
    }

    @Override // X.InterfaceC1449330ni4
    public final void LIZ(float f, float f2) {
        LIZLLL().processTouchDownEvent(f, f2, 1);
    }

    @Override // X.InterfaceC1449330ni4
    public final void LIZIZ(float f, float f2) {
        LIZLLL().processTouchUpEvent(f, f2, 1);
    }

    @Override // X.InterfaceC1449330ni4
    public final void processPanEvent(float f, float f2, float f3, float f4, float f5) {
        LIZLLL().processPanEvent(f, f2, f3, f4, f5);
    }

    @Override // X.InterfaceC1449330ni4
    public final void LIZJ(float f, float f2, float f3, float f4, int i, int i2, int i3) {
        LIZLLL().processTouchEventWithTouchType(i, f, f2, f3, f4, i2, i3);
    }
}
