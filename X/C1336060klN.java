package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0klN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336060klN {
    public final long LIZ;
    public final int LIZIZ;
    public final boolean LIZJ = true;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1336060klN) {
            return CheckNpe.checkEqual(((C1336060klN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrendsCollectEnhanceUtils$ParamsTemplateUlike:%s,%s,%s", LIZ());
    }

    public C1336060klN(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
