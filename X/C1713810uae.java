package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713810uae extends C1713660uaP {
    public final List<CellInteract> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FinalListData:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1713810uae(List<? extends CellInteract> finalList) {
        Intrinsics.checkNotNullParameter(finalList, "finalList");
        this.LIZ = finalList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1713810uae)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1713810uae) obj).LIZ}, new Object[]{this.LIZ});
    }
}
