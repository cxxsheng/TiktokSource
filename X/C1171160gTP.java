package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gTP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171160gTP {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1171160gTP) {
            return CheckNpe.checkEqual(((C1171160gTP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReportMaskedSearchEcomParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1171160gTP(String enterFrom, String enterFromSecond, String enterMethod, String previousPage, String searchType, String ecommerceSubTabName, String searchId, String searchKeyword, String groupId, String reportType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterFromSecond, "enterFromSecond");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        Intrinsics.checkNotNullParameter(ecommerceSubTabName, "ecommerceSubTabName");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(reportType, "reportType");
        this.LIZ = enterFrom;
        this.LIZIZ = enterFromSecond;
        this.LIZJ = enterMethod;
        this.LIZLLL = previousPage;
        this.LJ = searchType;
        this.LJFF = ecommerceSubTabName;
        this.LJI = searchId;
        this.LJII = searchKeyword;
        this.LJIIIIZZ = groupId;
        this.LJIIIZ = reportType;
    }
}
