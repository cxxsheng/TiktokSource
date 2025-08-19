package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XpH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864680XpH {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C864680XpH) {
            return CheckNpe.checkEqual(((C864680XpH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DiggData:%s,%s,%s", LIZ());
    }

    public C864680XpH(String diggCountStr, long j, int i) {
        Intrinsics.checkNotNullParameter(diggCountStr, "diggCountStr");
        this.LIZ = diggCountStr;
        this.LIZIZ = j;
        this.LIZJ = i;
    }
}
