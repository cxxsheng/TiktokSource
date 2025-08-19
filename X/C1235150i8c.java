package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0i8c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235150i8c {
    public volatile C1233470i5u LIZ;
    public volatile C1233470i5u LIZIZ;
    public final AtomicInteger LIZJ;

    public C1235150i8c() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235150i8c) {
            return CheckNpe.checkEqual(((C1235150i8c) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LinkDesc:%s,%s,%s", LIZ());
    }

    public C1235150i8c(int i) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = atomicInteger;
    }
}
