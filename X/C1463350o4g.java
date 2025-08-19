package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0o4g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463350o4g {
    public int LIZ;
    public int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1463350o4g) {
            return CheckNpe.checkEqual(((C1463350o4g) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveOpenFeatureChooseListFragmentV3$ItemVisibleBound:%s,%s", LIZ());
    }

    public C1463350o4g() {
        this(-1, -1);
    }

    public C1463350o4g(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
