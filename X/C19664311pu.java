package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.11pu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19664311pu {
    public final float LIZ;
    public final float LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public C19664311pu() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19664311pu) {
            return CheckNpe.checkEqual(((C19664311pu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OuterRVScrollData:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C19664311pu(int i) {
        this(0.0f, 0.0f, 0.0f, 0, false, false);
    }

    public C19664311pu(float f, float f2, float f3, int i, boolean z, boolean z2) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = i;
        this.LIZLLL = f3;
        this.LJ = z;
        this.LJFF = z2;
    }
}
