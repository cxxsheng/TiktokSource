package X;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F51, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F51 extends C1F52 {
    public final long LIZIZ;

    @Override // X.C1F52
    public final boolean LIZ() {
        if (SystemClock.uptimeMillis() > this.LIZIZ) {
            return true;
        }
        return false;
    }

    public C1F51(long j, long j2, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        this.LIZIZ = j + timeUnit.toMillis(j2);
    }
}
