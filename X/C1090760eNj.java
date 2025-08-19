package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0eNj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090760eNj {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public C1090760eNj() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1090760eNj) {
            return CheckNpe.checkEqual(((C1090760eNj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("JXPinchConfig:%s,%s", LIZ());
    }

    public C1090760eNj(int i) {
        this.LIZ = false;
        this.LIZIZ = false;
    }
}
