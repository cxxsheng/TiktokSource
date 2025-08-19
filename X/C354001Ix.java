package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Ix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C354001Ix {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C354001Ix) {
            return CheckNpe.checkEqual(((C354001Ix) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HalfDialogShowStatus:%s", LIZ());
    }

    public C354001Ix(boolean z) {
        this.LIZ = z;
    }
}
