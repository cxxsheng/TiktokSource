package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rdu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704750Rdu {
    public final String LIZ;
    public final List<InterfaceC1377400lq3> LIZIZ;

    public C704750Rdu() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C704750Rdu) {
            return CheckNpe.checkEqual(((C704750Rdu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DefaultByteBenchCaptureSessionContextProvider$SessionStrategy:%s,%s", LIZ());
    }

    public C704750Rdu(String spaceId) {
        List<InterfaceC1377400lq3> factors = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(spaceId, "spaceId");
        Intrinsics.checkNotNullParameter(factors, "factors");
        this.LIZ = spaceId;
        this.LIZIZ = factors;
    }
}
