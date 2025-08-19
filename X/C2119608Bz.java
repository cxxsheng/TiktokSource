package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.08Bz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2119608Bz {
    public long LIZ;
    public final StringBuilder LIZIZ;

    public C2119608Bz() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2119608Bz) {
            return CheckNpe.checkEqual(((C2119608Bz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AbnormalProcessDuration:%s,%s", LIZ());
    }

    public C2119608Bz(int i) {
        StringBuilder sb = new StringBuilder("");
        this.LIZ = 0L;
        this.LIZIZ = sb;
    }
}
