package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o4A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463030o4A {
    public final List<C1462500o3J> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InteractRecentUsedGroupList:%s", this.LIZ);
    }

    public C1463030o4A(List<C1462500o3J> itemList) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.LIZ = itemList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1463030o4A)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1463030o4A) obj).LIZ}, new Object[]{this.LIZ});
    }
}
