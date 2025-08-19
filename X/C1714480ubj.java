package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ubj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1714480ubj extends C1713660uaP {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final List<CellInteract> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1714480ubj) {
            return CheckNpe.checkEqual(((C1714480ubj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InsertCacheListData:%s,%s,%s,%s", LIZ());
    }

    public C1714480ubj(List finalList, int i, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(finalList, "finalList");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = finalList;
    }
}
