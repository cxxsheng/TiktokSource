package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0y71, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849200y71 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public C1849200y71() {
        this(false, 0, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1849200y71) {
            return CheckNpe.checkEqual(((C1849200y71) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EmojiAreaColorParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C1849200y71(boolean z, int i, int i2) {
        z = (i2 & 1) != 0 ? true : z;
        i = (i2 & 16) != 0 ? 0 : i;
        this.LIZ = z;
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LIZLLL = 0;
        this.LJ = i;
    }
}
