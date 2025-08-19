package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14Qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20305114Qk {
    public static final /* synthetic */ int LJI = 0;
    public final String LIZ;
    public final int LIZIZ;
    public transient String LIZJ;
    public transient long LIZLLL;
    public final String LJ;
    public final String LJFF;

    public C20305114Qk() {
        this(null, null, null, null, 0, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, Long.valueOf(this.LIZLLL), this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20305114Qk) {
            return CheckNpe.checkEqual(((C20305114Qk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BadgerRequest:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20305114Qk(String str, String str2, String str3, String str4, int i, int i2) {
        long jCurrentTimeMillis;
        str = (i2 & 1) != 0 ? "" : str;
        i = (i2 & 2) != 0 ? 0 : i;
        str2 = (i2 & 4) != 0 ? "" : str2;
        if ((i2 & 8) != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        str3 = (i2 & 16) != 0 ? "" : str3;
        str4 = (i2 & 32) != 0 ? "" : str4;
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = jCurrentTimeMillis;
        this.LJ = str3;
        this.LJFF = str4;
    }
}
