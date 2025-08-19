package X;

import com.ss.android.ugc.aweme.o.oplayer.modules.physical.OPhysicalArea;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.093r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23528093r {
    public final long LIZ;
    public final OPhysicalArea LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C23528093r) {
            return CheckNpe.checkEqual(((C23528093r) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OPhysicalTipHideEvent:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C23528093r(long j, OPhysicalArea oPhysicalArea, int i) {
        this(j, (i & 2) != 0 ? OPhysicalArea.ALL : oPhysicalArea, false);
    }

    public C23528093r(long j, OPhysicalArea area, boolean z) {
        Intrinsics.checkNotNullParameter(area, "area");
        this.LIZ = j;
        this.LIZIZ = area;
        this.LIZJ = z;
    }
}
