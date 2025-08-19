package X;

import java.util.concurrent.TimeUnit;

/* renamed from: X.1HAL, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1HAL implements InterfaceC2356081H4p {
    public abstract InterfaceC2356081H4p LIZIZ(C1H48 c1h48);

    public abstract InterfaceC2356081H4p LIZJ(C1H48 c1h48, long j, TimeUnit timeUnit);

    public long LIZ() {
        return System.currentTimeMillis();
    }

    public void LIZLLL(C1H48 c1h48, long j, long j2, TimeUnit timeUnit) {
        C1HAM.LIZ(this, c1h48, j, j2, timeUnit, null);
    }
}
