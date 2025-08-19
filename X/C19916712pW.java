package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12pW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19916712pW extends AbstractC19916112pQ {
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final float LJFF;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19916712pW) {
            return CheckNpe.checkEqual(((C19916712pW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PathNode$RelativeQuadTo:%s,%s,%s,%s", LIZ());
    }

    public C19916712pW(float f, float f2, float f3, float f4) {
        super(false, true, 1);
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = f3;
        this.LJFF = f4;
    }
}
