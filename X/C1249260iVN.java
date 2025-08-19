package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iVN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249260iVN {
    public String LIZ;
    public final byte LIZIZ;
    public final byte LIZJ;
    public final byte LIZLLL;
    public final int LJ;
    public final byte LJFF;
    public final int LJI;

    public final Object[] LIZ() {
        return new Object[]{Byte.valueOf(this.LIZIZ), Byte.valueOf(this.LIZJ), Byte.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Byte.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1249260iVN) {
            return CheckNpe.checkEqual(((C1249260iVN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StackCache$Header:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1249260iVN(byte b, byte b2, byte b3, int i, byte b4, int i2) {
        this.LIZIZ = b;
        this.LIZJ = b2;
        this.LIZLLL = b3;
        this.LJ = i;
        this.LJFF = b4;
        this.LJI = i2;
    }
}
