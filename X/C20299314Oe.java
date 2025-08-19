package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14Oe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20299314Oe {
    public long LIZ;
    public Boolean LIZIZ;
    public final boolean LIZJ = true;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20299314Oe) {
            return CheckNpe.checkEqual(((C20299314Oe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DialogFragModel:%s", LIZ());
    }
}
