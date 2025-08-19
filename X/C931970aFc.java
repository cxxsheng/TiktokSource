package X;

import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0aFc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931970aFc {
    public final int LIZ;
    public final int LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C931970aFc) {
            return CheckNpe.checkEqual(((C931970aFc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveTabViewHolderPreloadConfig:%s,%s,%s", LIZ());
    }

    public C931970aFc(int i, int i2) {
        long jLIZ = LiveTabPerformanceOptSetting.LIZIZ().LIZ();
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = jLIZ;
    }
}
