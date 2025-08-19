package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02uS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C780102uS {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final int LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C780102uS) {
            return CheckNpe.checkEqual(((C780102uS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECMarqueeStyleUIData:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C780102uS() {
        this(0, 0, 0, 0, 0L, 0L, 0);
    }

    public C780102uS(int i, int i2, int i3, int i4, long j, long j2, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = j;
        this.LJFF = j2;
        this.LJI = i5;
    }
}
