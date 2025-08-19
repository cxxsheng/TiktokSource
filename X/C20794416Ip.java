package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20794416Ip {
    public Pair<String, String> LIZ;
    public Pair<String, String> LIZIZ;
    public Pair<String, String> LIZJ;
    public Pair<String, String> LIZLLL;
    public String LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20794416Ip) {
            return CheckNpe.checkEqual(((C20794416Ip) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterData:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20794416Ip(Pair<String, String> floor, Pair<String, String> category, Pair<String, String> subCategory, Pair<String, String> sort, String filterSessionId, String pageSessionId) {
        Intrinsics.checkNotNullParameter(floor, "floor");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(subCategory, "subCategory");
        Intrinsics.checkNotNullParameter(sort, "sort");
        Intrinsics.checkNotNullParameter(filterSessionId, "filterSessionId");
        Intrinsics.checkNotNullParameter(pageSessionId, "pageSessionId");
        this.LIZ = floor;
        this.LIZIZ = category;
        this.LIZJ = subCategory;
        this.LIZLLL = sort;
        this.LJ = filterSessionId;
        this.LJFF = pageSessionId;
    }
}
