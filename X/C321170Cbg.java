package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cbg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321170Cbg {
    public final int LIZ;
    public final List<C325290CiK> LIZIZ;

    public C321170Cbg() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C321170Cbg) {
            return CheckNpe.checkEqual(((C321170Cbg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareBtnAnimRecord:%s,%s", LIZ());
    }

    public /* synthetic */ C321170Cbg(int i) {
        this(-1, CollectionsKt__CollectionsKt.emptyList());
    }

    public C321170Cbg(int i, List<C325290CiK> recordList) {
        Intrinsics.checkNotNullParameter(recordList, "recordList");
        this.LIZ = i;
        this.LIZIZ = recordList;
    }
}
