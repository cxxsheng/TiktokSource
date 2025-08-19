package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1134, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1134 {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass1134) {
            return CheckNpe.checkEqual(((AnonymousClass1134) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RelationListRequestParams:%s,%s", LIZ());
    }

    public AnonymousClass1134(String relationTypeList) {
        Intrinsics.checkNotNullParameter(relationTypeList, "relationTypeList");
        this.LIZ = relationTypeList;
        this.LIZIZ = "friend_list";
    }
}
