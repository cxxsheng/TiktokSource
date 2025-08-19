package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b22, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961990b22 {
    public float LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public int LJ;

    public C961990b22() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961990b22) {
            return CheckNpe.checkEqual(((C961990b22) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FullScreenTouchParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C961990b22(int i) {
        this.LIZ = 0.0f;
        this.LIZIZ = 0.0f;
        this.LIZJ = 0.0f;
        this.LIZLLL = 0.0f;
        this.LJ = 0;
    }
}
