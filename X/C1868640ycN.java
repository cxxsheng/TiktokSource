package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ycN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868640ycN {
    public boolean LIZ = false;
    public boolean LIZIZ = true;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1868640ycN) {
            return CheckNpe.checkEqual(((C1868640ycN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Card$FirstCompleteShowData:%s,%s", LIZ());
    }
}
