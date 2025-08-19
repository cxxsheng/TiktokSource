package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uTK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709270uTK {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final float LJ;

    public C1709270uTK() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1709270uTK) {
            return CheckNpe.checkEqual(((C1709270uTK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CardViewParams:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1709270uTK(int i) {
        this(0.0f, 0.0f, 0, 0, 0);
    }

    public C1709270uTK(float f, float f2, int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = f;
        this.LJ = f2;
    }
}
