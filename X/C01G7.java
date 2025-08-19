package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01G7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01G7 {
    public final int LIZ = 0;
    public final String LIZIZ = "";

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01G7) {
            return CheckNpe.checkEqual(((C01G7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RelationTitle:%s,%s", LIZ());
    }
}
