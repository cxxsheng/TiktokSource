package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12pL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19915612pL extends AbstractC19916112pQ {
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
        if (obj instanceof C19915612pL) {
            return CheckNpe.checkEqual(((C19915612pL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PathNode$ReflectiveCurveTo:%s,%s,%s,%s", LIZ());
    }

    public C19915612pL(float f, float f2, float f3, float f4) {
        super(true, false, 2);
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = f3;
        this.LJFF = f4;
    }
}
