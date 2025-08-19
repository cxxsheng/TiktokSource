package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07Ps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1900507Ps {
    public final boolean LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1900507Ps) {
            return CheckNpe.checkEqual(((C1900507Ps) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReplayKeyBoardResult:%s,%s", LIZ());
    }

    public C1900507Ps(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
