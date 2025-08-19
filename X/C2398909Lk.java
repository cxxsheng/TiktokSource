package X;

import com.ss.android.ugc.aweme.lvideo.filter.PageStatus;
import com.ss.android.ugc.aweme.lvideo.filter.ResultType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Lk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2398909Lk {
    public static final C2398909Lk LIZLLL = new C2398909Lk(PageStatus.LOADING, CollectionsKt__CollectionsKt.emptyList(), new C2398509Lg(ResultType.REFRESH, CollectionsKt__CollectionsKt.emptyList()));
    public final PageStatus LIZ;
    public final List<C782502uq> LIZIZ;
    public final C2398509Lg LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2398909Lk) {
            return CheckNpe.checkEqual(((C2398909Lk) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterPageState:%s,%s,%s", LIZIZ());
    }

    public C2398909Lk(PageStatus pageStatus, List<C782502uq> filterCategory, C2398509Lg filterResult) {
        Intrinsics.checkNotNullParameter(pageStatus, "pageStatus");
        Intrinsics.checkNotNullParameter(filterCategory, "filterCategory");
        Intrinsics.checkNotNullParameter(filterResult, "filterResult");
        this.LIZ = pageStatus;
        this.LIZIZ = filterCategory;
        this.LIZJ = filterResult;
    }

    public static C2398909Lk LIZ(C2398909Lk c2398909Lk, PageStatus pageStatus, List filterCategory, C2398509Lg filterResult, int i) {
        if ((i & 1) != 0) {
            pageStatus = c2398909Lk.LIZ;
        }
        if ((i & 2) != 0) {
            filterCategory = c2398909Lk.LIZIZ;
        }
        if ((i & 4) != 0) {
            filterResult = c2398909Lk.LIZJ;
        }
        c2398909Lk.getClass();
        Intrinsics.checkNotNullParameter(pageStatus, "pageStatus");
        Intrinsics.checkNotNullParameter(filterCategory, "filterCategory");
        Intrinsics.checkNotNullParameter(filterResult, "filterResult");
        return new C2398909Lk(pageStatus, filterCategory, filterResult);
    }
}
