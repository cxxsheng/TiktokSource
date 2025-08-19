package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0i7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234580i7h {
    public final String LIZ;
    public String LIZIZ;
    public final int LIZJ;
    public final Throwable LIZLLL;
    public final long LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1234580i7h) {
            return CheckNpe.checkEqual(((C1234580i7h) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LogAdapter$LogModel:%s,%s,%s,%s,%s", LIZ());
    }

    public C1234580i7h(String str, String str2, int i, Throwable th) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = th;
        this.LJ = jCurrentTimeMillis;
    }
}
