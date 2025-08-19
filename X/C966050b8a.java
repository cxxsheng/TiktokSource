package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0b8a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966050b8a {
    public final AtomicBoolean LIZ;
    public int LIZIZ;
    public int LIZJ;

    public C966050b8a() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C966050b8a) {
            return CheckNpe.checkEqual(((C966050b8a) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PositionByPageType:%s,%s,%s", LIZ());
    }

    public C966050b8a(int i) {
        this.LIZ = new AtomicBoolean(false);
        this.LIZIZ = -1;
        this.LIZJ = 0;
    }
}
