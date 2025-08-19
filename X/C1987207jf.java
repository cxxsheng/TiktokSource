package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1987207jf {
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1987207jf) {
            return CheckNpe.checkEqual(((C1987207jf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NewUserBehavior:%s,%s,%s,%s", LIZ());
    }

    public C1987207jf(String gid, int i, long j, String eventType) {
        Intrinsics.checkNotNullParameter(gid, "gid");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = gid;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = eventType;
        this.LJ = "";
    }
}
