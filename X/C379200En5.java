package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0En5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379200En5 {
    public final Map<String, C379630Enm> LIZ;
    public final List<C379630Enm> LIZIZ;
    public final List<String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C379200En5) {
            return CheckNpe.checkEqual(((C379200En5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UCDataUpdateStruct:%s,%s,%s", LIZ());
    }

    public C379200En5(Map<String, C379630Enm> oldRowMap, List<C379630Enm> modifyList, List<String> deleteIds) {
        Intrinsics.checkNotNullParameter(oldRowMap, "oldRowMap");
        Intrinsics.checkNotNullParameter(modifyList, "modifyList");
        Intrinsics.checkNotNullParameter(deleteIds, "deleteIds");
        this.LIZ = oldRowMap;
        this.LIZIZ = modifyList;
        this.LIZJ = deleteIds;
    }
}
