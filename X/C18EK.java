package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18EK, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18EK {
    public final List<String> LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;

    public C18EK() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18EK) {
            return CheckNpe.checkEqual(((C18EK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BatchRequestParams:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C18EK(int i) {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C18EK(List<String> aids, List<String> cids, List<String> validateAids) {
        Intrinsics.checkNotNullParameter(aids, "aids");
        Intrinsics.checkNotNullParameter(cids, "cids");
        Intrinsics.checkNotNullParameter(validateAids, "validateAids");
        this.LIZ = aids;
        this.LIZIZ = cids;
        this.LIZJ = validateAids;
    }
}
