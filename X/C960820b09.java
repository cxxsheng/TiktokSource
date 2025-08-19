package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b09, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960820b09 {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960820b09) {
            return CheckNpe.checkEqual(((C960820b09) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublishProgressStates:%s,%s", LIZIZ());
    }

    public C960820b09() {
        this(0, false);
    }

    public C960820b09(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }

    public static C960820b09 LIZ(C960820b09 c960820b09, int i, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            i = c960820b09.LIZ;
        }
        if ((i2 & 2) != 0) {
            z = c960820b09.LIZIZ;
        }
        c960820b09.getClass();
        return new C960820b09(i, z);
    }
}
