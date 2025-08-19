package X;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321771Fng {
    public static final AtomicIntegerFieldUpdater<C2321771Fng> LIZIZ = AtomicIntegerFieldUpdater.newUpdater(C2321771Fng.class, "value");
    public final C2321791Fni LIZ;
    public volatile int value;

    public final String toString() {
        return String.valueOf(this.value);
    }

    public C2321771Fng(C2321781Fnh trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        this.LIZ = trace;
        this.value = 0;
    }
}
