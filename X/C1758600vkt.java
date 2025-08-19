package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vkt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758600vkt {
    public int LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public final boolean LJ;

    public C1758600vkt() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758600vkt) {
            return CheckNpe.checkEqual(((C1758600vkt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnimState$ViewProperty:%s,%s,%s,%s,%s", LIZ());
    }

    public C1758600vkt(int i) {
        this.LIZ = -1;
        this.LIZIZ = 1.0f;
        this.LIZJ = 0.0f;
        this.LIZLLL = 0.0f;
        this.LJ = false;
    }
}
