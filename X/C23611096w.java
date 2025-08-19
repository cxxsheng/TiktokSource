package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.096w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23611096w {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C23611096w) {
            return CheckNpe.checkEqual(((C23611096w) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabLandGuideFrequencyControlBean:%s,%s", LIZ());
    }

    public C23611096w(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = "homepage_tablive";
        this.LIZIZ = aid;
    }
}
