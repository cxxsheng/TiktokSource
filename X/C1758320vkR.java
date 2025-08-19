package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vkR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758320vkR {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final long LJ;

    public C1758320vkR() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758320vkR) {
            return CheckNpe.checkEqual(((C1758320vkR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HangoutInnerCacheConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C1758320vkR(int i) {
        this.LIZ = true;
        this.LIZIZ = 10;
        this.LIZJ = 2;
        this.LIZLLL = 1;
        this.LJ = 1200L;
    }
}
