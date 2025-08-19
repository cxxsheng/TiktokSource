package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15AZ, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C15AZ implements C0LRA {
    public final List<C159Q> LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;

    public C15AZ() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15AZ) {
            return CheckNpe.checkEqual(((C15AZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoticePageMultiContentState:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C15AZ(int i) {
        this(CollectionsKt__CollectionsKt.emptyList(), 0, false);
    }

    public C15AZ(List<C159Q> list, int i, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
        this.LIZIZ = i;
        this.LIZJ = z;
    }
}
