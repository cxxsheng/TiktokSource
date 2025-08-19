package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fnm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321831Fnm {
    public static final AtomicIntegerFieldUpdater<C2321831Fnm> LIZIZ = AtomicIntegerFieldUpdater.newUpdater(C2321831Fnm.class, "_value");
    public final C2321791Fni LIZ;
    public volatile int _value;

    public final boolean LIZIZ() {
        if (this._value != 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return String.valueOf(LIZIZ());
    }

    public final void LIZJ() {
        this._value = 0;
        C2321791Fni c2321791Fni = this.LIZ;
        if (c2321791Fni != C2321781Fnh.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set(");
            sb.append(false);
            sb.append(')');
            String event = StringBuilderCache.release(sb);
            c2321791Fni.getClass();
            Intrinsics.checkNotNullParameter(event, "event");
        }
    }

    public C2321831Fnm(C2321781Fnh trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        this.LIZ = trace;
        this._value = 0;
    }

    public final boolean LIZ(boolean z, boolean z2) {
        C2321791Fni c2321791Fni;
        boolean zCompareAndSet = LIZIZ.compareAndSet(this, z ? 1 : 0, z2 ? 1 : 0);
        if (zCompareAndSet && (c2321791Fni = this.LIZ) != C2321781Fnh.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CAS(");
            sb.append(z);
            sb.append(", ");
            sb.append(z2);
            sb.append(')');
            String event = StringBuilderCache.release(sb);
            c2321791Fni.getClass();
            Intrinsics.checkNotNullParameter(event, "event");
        }
        return zCompareAndSet;
    }
}
