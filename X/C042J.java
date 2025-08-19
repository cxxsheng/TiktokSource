package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.042J, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C042J {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;

    public C042J() {
        this(0, 0, 0.0f, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C042J) {
            return CheckNpe.checkEqual(((C042J) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FontPreviewViewOpt$ViewInfo:%s,%s,%s", LIZ());
    }

    public C042J(int i, int i2, float f, int i3) {
        i = (i3 & 1) != 0 ? 0 : i;
        i2 = (i3 & 2) != 0 ? 0 : i2;
        f = (i3 & 4) != 0 ? 0.0f : f;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
    }
}
