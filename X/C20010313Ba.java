package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Ba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20010313Ba {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20010313Ba) {
            return CheckNpe.checkEqual(((C20010313Ba) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DailyPerformance:%s,%s,%s,%s,%s", LIZ());
    }

    public final String[] LIZIZ() {
        return new String[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public C20010313Ba(String tp, String tn, String fp, String fn, String dayString) {
        Intrinsics.checkNotNullParameter(tp, "tp");
        Intrinsics.checkNotNullParameter(tn, "tn");
        Intrinsics.checkNotNullParameter(fp, "fp");
        Intrinsics.checkNotNullParameter(fn, "fn");
        Intrinsics.checkNotNullParameter(dayString, "dayString");
        this.LIZ = tp;
        this.LIZIZ = tn;
        this.LIZJ = fp;
        this.LIZLLL = fn;
        this.LJ = dayString;
    }
}
