package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0k5G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309950k5G {
    public int LIZ;
    public final int LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public C1309950k5G() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1309950k5G) {
            return CheckNpe.checkEqual(((C1309950k5G) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoAreaVisibleBean:%s,%s,%s,%s", LIZ());
    }

    public C1309950k5G(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 0;
    }
}
