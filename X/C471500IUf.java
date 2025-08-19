package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IUf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471500IUf {
    public final int LIZ;
    public int LIZIZ = 0;
    public int LIZJ = 0;
    public int LIZLLL = 0;
    public int LJ = 0;
    public int LJFF = 0;
    public int LJI = 0;
    public float LJII = 0.0f;
    public int LJIIIIZZ = 0;
    public int LJIIIZ = 0;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Float.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471500IUf) {
            return CheckNpe.checkEqual(((C471500IUf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TMReportCache$ApiCallBatch:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C471500IUf(int i) {
        this.LIZ = i;
    }
}
