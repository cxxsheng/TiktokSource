package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0mCG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391170mCG {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;

    public C1391170mCG() {
        this(0.0f, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1391170mCG) {
            return CheckNpe.checkEqual(((C1391170mCG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CKBeautyPanelViewConfig:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1391170mCG(float f, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(z, (i & 2) != 0, (i & 4) != 0 ? 203.0f : f, 0.0f);
    }

    public C1391170mCG(boolean z, boolean z2, float f, float f2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = f;
        this.LIZLLL = f2;
    }
}
