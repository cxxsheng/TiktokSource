package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0cY4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020290cY4 {
    public final long LIZ;
    public long LIZIZ;
    public long LIZJ;

    public C1020290cY4() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1020290cY4) {
            return CheckNpe.checkEqual(((C1020290cY4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TetrisHandlerLogger$TimeCost:%s,%s,%s", LIZ());
    }

    public C1020290cY4(int i) {
        this.LIZ = System.currentTimeMillis();
        this.LIZIZ = -1L;
        this.LIZJ = 0L;
    }
}
