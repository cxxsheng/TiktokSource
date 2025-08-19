package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1GGo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333711GGo {
    public long LIZ = 0;
    public long LIZIZ = 0;
    public long LIZJ = 0;
    public long LIZLLL = 0;
    public long LJ = 0;
    public long LJFF = 0;
    public long LJI = 0;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2333711GGo) {
            return CheckNpe.checkEqual(((C2333711GGo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwemeCacheStats:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }
}
