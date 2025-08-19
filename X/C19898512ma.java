package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19898512ma {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;

    public C19898512ma() {
        this(false, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19898512ma) {
            return CheckNpe.checkEqual(((C19898512ma) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdVideoViewInitConfig:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C19898512ma(boolean z, int i) {
        long j;
        z = (i & 2) != 0 ? false : z;
        if ((i & 4) != 0) {
            j = 500;
        } else {
            j = 0;
        }
        this(false, z, j);
    }

    public C19898512ma(boolean z, boolean z2, long j) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = j;
    }
}
