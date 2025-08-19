package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ubc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1714410ubc extends C1713660uaP {
    public final int LIZ;
    public final List<CellInteract> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1714410ubc) {
            return CheckNpe.checkEqual(((C1714410ubc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RemoveCacheListData:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1714410ubc(int i, List<? extends CellInteract> finalList) {
        Intrinsics.checkNotNullParameter(finalList, "finalList");
        this.LIZ = i;
        this.LIZIZ = finalList;
    }
}
