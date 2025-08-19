package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969960bEt {
    public final int LIZ;
    public final String LIZIZ;
    public final InterfaceC970000bEx LIZJ;
    public final long LIZLLL;
    public final long LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C969960bEt) {
            return CheckNpe.checkEqual(((C969960bEt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcRetModel:%s,%s,%s,%s,%s", LIZ());
    }

    public C969960bEt(InterfaceC970000bEx coreRet) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(coreRet, "coreRet");
        this.LIZ = 0;
        this.LIZIZ = "";
        this.LIZJ = coreRet;
        this.LIZLLL = jCurrentTimeMillis;
        this.LJ = -1L;
    }
}
