package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14Yf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20325414Yf {
    public float LIZ;
    public int LIZIZ;
    public float LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public long LJI;

    public C20325414Yf() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Long.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20325414Yf) {
            return CheckNpe.checkEqual(((C20325414Yf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HunterFpsMonitor$Data:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20325414Yf(int i) {
        this.LIZ = 0.0f;
        this.LIZIZ = 0;
        this.LIZJ = 0.0f;
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJFF = 0;
        this.LJI = 0L;
    }
}
