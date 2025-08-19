package X;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fnf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321761Fnf<T> {
    public volatile T value;

    public final T LIZ() {
        return this.value;
    }

    public final String toString() {
        return String.valueOf(this.value);
    }

    static {
        AtomicReferenceFieldUpdater.newUpdater(C2321761Fnf.class, Object.class, "value");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2321761Fnf(Object obj, C2321781Fnh trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        this.value = obj;
    }
}
