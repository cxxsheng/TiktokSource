package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0o4f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463340o4f {
    public int LIZ;
    public int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1463340o4f) {
            return CheckNpe.checkEqual(((C1463340o4f) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveOpenFeatureChooseListFragment$ItemVisibleBound:%s,%s", LIZ());
    }

    public C1463340o4f() {
        this(-1, -1);
    }

    public C1463340o4f(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
