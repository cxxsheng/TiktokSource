package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19OQ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19OQ {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19OQ) {
            return CheckNpe.checkEqual(((C19OQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RetainInfo:%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C19OQ(String str, int i, String str2) {
        this(str, i, str2, "");
    }

    public C19OQ(String retainTip, int i, String unit, String retainTime) {
        Intrinsics.checkNotNullParameter(retainTip, "retainTip");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(retainTime, "retainTime");
        this.LIZ = retainTip;
        this.LIZIZ = i;
        this.LIZJ = unit;
        this.LIZLLL = retainTime;
    }
}
