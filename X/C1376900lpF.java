package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0lpF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376900lpF {
    public final String LIZ = "hbget";
    public int LIZIZ = 0;
    public int LIZJ = 0;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1376900lpF) {
            return CheckNpe.checkEqual(((C1376900lpF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SingleRequestStatisticsData:%s,%s,%s", LIZ());
    }
}
