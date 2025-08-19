package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12pV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19916612pV extends AbstractC19916112pQ {
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final float LJI;
    public final float LJII;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI), Float.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19916612pV) {
            return CheckNpe.checkEqual(((C19916612pV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PathNode$RelativeCurveTo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C19916612pV(float f, float f2, float f3, float f4, float f5, float f6) {
        super(true, false, 2);
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = f3;
        this.LJFF = f4;
        this.LJI = f5;
        this.LJII = f6;
    }
}
