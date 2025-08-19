package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0VDn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798400VDn {
    public long LIZ;
    public long LIZIZ;

    public C798400VDn() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C798400VDn) {
            return CheckNpe.checkEqual(((C798400VDn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoginFinishedDuration:%s,%s", LIZ());
    }

    public C798400VDn(int i) {
        this.LIZ = 0L;
        this.LIZIZ = 0L;
    }
}
