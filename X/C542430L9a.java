package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0L9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542430L9a {
    public final boolean LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final int LJFF;
    public final int LJI;

    public C542430L9a() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C542430L9a) {
            return CheckNpe.checkEqual(((C542430L9a) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DetectResult:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C542430L9a(int i) {
        this(false, -1.0f, -1.0f, -1.0f, -1.0f, 0, 0);
    }

    public C542430L9a(boolean z, float f, float f2, float f3, float f4, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
        this.LJFF = i;
        this.LJI = i2;
    }
}
