package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FnQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404890FnQ {
    public final boolean LIZ;
    public final List<C08D4> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C404890FnQ) {
            return CheckNpe.checkEqual(((C404890FnQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DQSGroupModel:%s,%s", LIZ());
    }

    public C404890FnQ() {
        this(true, CollectionsKt__CollectionsKt.emptyList());
    }

    public C404890FnQ(boolean z, List<C08D4> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZ = z;
        this.LIZIZ = items;
    }
}
