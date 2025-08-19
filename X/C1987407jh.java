package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07jh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1987407jh {
    public final String LIZ;
    public final String LIZIZ;
    public final double LIZJ;
    public final int LIZLLL;
    public final long LJ;
    public final double LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Double.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Double.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1987407jh) {
            return CheckNpe.checkEqual(((C1987407jh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UrlEntry:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1987407jh(String host, String path, double d, int i, long j, double d2) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = host;
        this.LIZIZ = path;
        this.LIZJ = d;
        this.LIZLLL = i;
        this.LJ = j;
        this.LJFF = d2;
    }
}
