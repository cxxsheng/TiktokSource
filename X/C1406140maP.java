package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0maP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406140maP {
    public String LIZ;
    public final String LIZIZ;
    public String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1406140maP) {
            return CheckNpe.checkEqual(((C1406140maP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImColorRingActionDelegate$MobData:%s,%s,%s", LIZ());
    }

    public C1406140maP(String momentEnterFrom, String previousPage, String mobEnterFrom) {
        Intrinsics.checkNotNullParameter(momentEnterFrom, "momentEnterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(mobEnterFrom, "mobEnterFrom");
        this.LIZ = momentEnterFrom;
        this.LIZIZ = previousPage;
        this.LIZJ = mobEnterFrom;
    }
}
