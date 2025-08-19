package X;

import com.facebook.common.logging.FLog;
import com.facebook.fresco.animation.backend.AnimationBackend;

/* renamed from: X.0zAs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890030zAs implements InterfaceC1890210zBA {
    public static final Class<?> LIZIZ = C1890030zAs.class;
    public final int LIZ;

    public C1890030zAs() {
        this(3);
    }

    public C1890030zAs(int i) {
        this.LIZ = i;
    }

    @Override // X.InterfaceC1890210zBA
    public final void LIZ(InterfaceC1890450zBY interfaceC1890450zBY, InterfaceC1890070zAw interfaceC1890070zAw, AnimationBackend animationBackend, int i) {
        for (int i2 = 1; i2 <= this.LIZ; i2++) {
            int frameCount = (i + i2) % animationBackend.getFrameCount();
            if (FLog.isLoggable(2)) {
                FLog.v(LIZIZ, "Preparing frame %d, last drawn: %d", Integer.valueOf(frameCount), Integer.valueOf(i));
            }
            ((C1890020zAr) interfaceC1890450zBY).LIZ(interfaceC1890070zAw, animationBackend, frameCount);
        }
    }
}
