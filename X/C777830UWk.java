package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UWk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777830UWk {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C777830UWk) {
            return CheckNpe.checkEqual(((C777830UWk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NowShootConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C777830UWk(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = z;
        this.LJFF = z2;
        if (i <= 0 || i2 <= 0) {
            if (i3 > 0 && i4 > 0) {
                return;
            }
            "shoot width & height must greater than 0".toString();
            throw new IllegalArgumentException("shoot width & height must greater than 0");
        }
    }
}
