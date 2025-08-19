package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0g5C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156150g5C {
    public final C1156160g5D LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1156150g5C) {
            return CheckNpe.checkEqual(((C1156150g5C) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Settings:%s,%s", LIZ());
    }

    public C1156150g5C(C1156160g5D c1156160g5D, String str) {
        this.LIZ = c1156160g5D;
        this.LIZIZ = str;
    }
}
