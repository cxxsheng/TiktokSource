package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379590Eni {
    public final List<C379630Enm> LIZ;
    public final List<C379630Enm> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C379590Eni) {
            return CheckNpe.checkEqual(((C379590Eni) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UCUpdateStruct:%s,%s", LIZ());
    }

    public C379590Eni(List<C379630Enm> modifyList, List<C379630Enm> deleteList) {
        Intrinsics.checkNotNullParameter(modifyList, "modifyList");
        Intrinsics.checkNotNullParameter(deleteList, "deleteList");
        this.LIZ = modifyList;
        this.LIZIZ = deleteList;
    }
}
