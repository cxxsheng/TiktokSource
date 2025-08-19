package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XOW, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XOW {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final long LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Long.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0XOW) {
            return CheckNpe.checkEqual(((C0XOW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SideBarCellItemClickEvent:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0XOW(String businessId, String schema, String showPage, String subTitle, String businessTitle, String moduleId, long j) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(showPage, "showPage");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(businessTitle, "businessTitle");
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        this.LIZ = businessId;
        this.LIZIZ = schema;
        this.LIZJ = showPage;
        this.LIZLLL = subTitle;
        this.LJ = businessTitle;
        this.LJFF = moduleId;
        this.LJI = j;
    }
}
