package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ODb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619920ODb {
    public final int LIZ;
    public final float LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C619920ODb) {
            return CheckNpe.checkEqual(((C619920ODb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchLinearGradientView$GradientStop:%s,%s,%s,%s", LIZ());
    }

    public C619920ODb(float f, boolean z, int i, boolean z2) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C619920ODb(int i, boolean z, float f, int i2) {
        boolean z2;
        if ((i2 & 4) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this(f, z2, i, (i2 & 8) != 0 ? false : z);
    }
}
