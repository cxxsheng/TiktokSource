package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A0u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260010A0u {
    public final int LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final long LJ;

    public C260010A0u() {
        this(0L, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C260010A0u) {
            return CheckNpe.checkEqual(((C260010A0u) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RadioContentConfig:%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C260010A0u(long j, int i) {
        int i2;
        String str;
        long j2;
        long j3 = j;
        if ((i & 1) != 0) {
            i2 = 17;
        } else {
            i2 = 0;
        }
        j3 = (i & 2) != 0 ? 12L : j3;
        if ((i & 4) != 0) {
            str = "#FFFFFF";
        } else {
            str = null;
        }
        boolean z = (i & 8) != 0;
        if ((i & 16) != 0) {
            j2 = 2000;
        } else {
            j2 = 0;
        }
        this(i2, str, j3, j2, z);
    }

    public C260010A0u(int i, String textColor, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = textColor;
        this.LIZLLL = z;
        this.LJ = j2;
    }
}
