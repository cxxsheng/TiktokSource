package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pxr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666160Pxr {
    public final String LIZ;
    public final List<C665270PwQ> LIZIZ;
    public final List<C665270PwQ> LIZJ;
    public final List<C665270PwQ> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C666160Pxr) {
            return CheckNpe.checkEqual(((C666160Pxr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SeatDynamicData:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C666160Pxr(String bizId, List<? extends C665270PwQ> updateByUidList, List<? extends C665270PwQ> updateByPosList, List<? extends C665270PwQ> updateAllList) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(updateByUidList, "updateByUidList");
        Intrinsics.checkNotNullParameter(updateByPosList, "updateByPosList");
        Intrinsics.checkNotNullParameter(updateAllList, "updateAllList");
        this.LIZ = bizId;
        this.LIZIZ = updateByUidList;
        this.LIZJ = updateByPosList;
        this.LIZLLL = updateAllList;
    }
}
