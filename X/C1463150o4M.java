package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o4M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463150o4M {
    public final List<List<C1462500o3J>> LIZ;
    public final List<String> LIZIZ;
    public final List<C1463380o4j> LIZJ;
    public final List<C1463200o4R> LIZLLL;
    public final long LJ;
    public final boolean LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Long.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1463150o4M) {
            return CheckNpe.checkEqual(((C1463150o4M) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabListData:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1463150o4M(List<List<C1462500o3J>> groupIconList, List<String> groupNameList, List<C1463380o4j> tabIconList, List<C1463200o4R> tabNameList, long j, boolean z) {
        Intrinsics.checkNotNullParameter(groupIconList, "groupIconList");
        Intrinsics.checkNotNullParameter(groupNameList, "groupNameList");
        Intrinsics.checkNotNullParameter(tabIconList, "tabIconList");
        Intrinsics.checkNotNullParameter(tabNameList, "tabNameList");
        this.LIZ = groupIconList;
        this.LIZIZ = groupNameList;
        this.LIZJ = tabIconList;
        this.LIZLLL = tabNameList;
        this.LJ = j;
        this.LJFF = z;
    }
}
