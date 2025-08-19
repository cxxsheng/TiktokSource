package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ax1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958880ax1 {
    public String LIZ = "";
    public String LIZIZ = "";

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958880ax1) {
            return CheckNpe.checkEqual(((C958880ax1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RetainModel:%s,%s", LIZ());
    }
}
