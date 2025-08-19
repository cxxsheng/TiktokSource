package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C638410OuC implements InterfaceC1449320ni3 {
    public final C638440OuF LIZ;
    public boolean LIZIZ;

    public C638410OuC(C638440OuF liveTouchEffect) {
        Intrinsics.checkNotNullParameter(liveTouchEffect, "liveTouchEffect");
        this.LIZ = liveTouchEffect;
    }

    @Override // X.InterfaceC1449320ni3
    public final void processDoubleClickEvent(float f, float f2) {
        if (!this.LIZIZ) {
            return;
        }
        InterfaceC638400OuB interfaceC638400OuB = this.LIZ.LIZ;
        if (interfaceC638400OuB != null) {
            interfaceC638400OuB.processDoubleClickEvent(f, f2);
            return;
        }
        throw new IllegalStateException("Effect is not bind");
    }

    @Override // X.InterfaceC1449320ni3
    public final void processLongPressEvent(float f, float f2) {
        if (!this.LIZIZ) {
            return;
        }
        InterfaceC638400OuB interfaceC638400OuB = this.LIZ.LIZ;
        if (interfaceC638400OuB != null) {
            interfaceC638400OuB.processLongPressEvent(f, f2);
            return;
        }
        throw new IllegalStateException("Effect is not bind");
    }

    @Override // X.InterfaceC1449320ni3
    public final void processScaleEvent(float f, float f2) {
        if (!this.LIZIZ) {
            return;
        }
        InterfaceC638400OuB interfaceC638400OuB = this.LIZ.LIZ;
        if (interfaceC638400OuB != null) {
            interfaceC638400OuB.processScaleEvent(f, f2);
            return;
        }
        throw new IllegalStateException("Effect is not bind");
    }

    @Override // X.InterfaceC1449320ni3
    public final void processTouchEvent(float f, float f2) {
        if (!this.LIZIZ) {
            return;
        }
        InterfaceC638400OuB interfaceC638400OuB = this.LIZ.LIZ;
        if (interfaceC638400OuB != null) {
            interfaceC638400OuB.processTouchEvent(f, f2);
            return;
        }
        throw new IllegalStateException("Effect is not bind");
    }

    @Override // X.InterfaceC1449320ni3
    public final void processTouchDownEvent(float f, float f2, int i) {
        if (!this.LIZIZ) {
            return;
        }
        InterfaceC638400OuB interfaceC638400OuB = this.LIZ.LIZ;
        if (interfaceC638400OuB != null) {
            interfaceC638400OuB.processTouchDownEvent(f, f2, i);
            return;
        }
        throw new IllegalStateException("Effect is not bind");
    }

    @Override // X.InterfaceC1449320ni3
    public final void processTouchUpEvent(float f, float f2, int i) {
        if (!this.LIZIZ) {
            return;
        }
        InterfaceC638400OuB interfaceC638400OuB = this.LIZ.LIZ;
        if (interfaceC638400OuB != null) {
            interfaceC638400OuB.processTouchUpEvent(f, f2, i);
            return;
        }
        throw new IllegalStateException("Effect is not bind");
    }

    @Override // X.InterfaceC1449320ni3
    public final void processPanEvent(float f, float f2, float f3, float f4, float f5) {
        if (!this.LIZIZ) {
            return;
        }
        InterfaceC638400OuB interfaceC638400OuB = this.LIZ.LIZ;
        if (interfaceC638400OuB != null) {
            interfaceC638400OuB.processPanEvent(f, f2, f3, f4, f5);
            return;
        }
        throw new IllegalStateException("Effect is not bind");
    }

    @Override // X.InterfaceC1449320ni3
    public final void processTouchEventWithTouchType(long j, float f, float f2, float f3, float f4, int i, int i2) {
        if (!this.LIZIZ) {
            return;
        }
        InterfaceC638400OuB interfaceC638400OuB = this.LIZ.LIZ;
        if (interfaceC638400OuB != null) {
            interfaceC638400OuB.processTouchEventWithTouchType(j, f, f2, f3, f4, i, i2);
            return;
        }
        throw new IllegalStateException("Effect is not bind");
    }
}
