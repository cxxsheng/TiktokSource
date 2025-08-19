package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0rYK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1597050rYK {
    public int LIZ = 0;
    public int LIZIZ = 0;
    public int LIZJ = 0;
    public int LIZLLL = 0;
    public int LJ = 0;
    public int LJFF = 0;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1597050rYK) {
            return CheckNpe.checkEqual(((C1597050rYK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResourceCache$CacheState:%s,%s,%s,%s,%s,%s", LIZ());
    }
}
