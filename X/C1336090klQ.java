package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0klQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336090klQ {
    public final List<String> LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1336090klQ) {
            return CheckNpe.checkEqual(((C1336090klQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrendsCollectEnhanceUtils$ParamsEffect:%s,%s", LIZ());
    }

    public C1336090klQ(List effectIds) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        this.LIZ = effectIds;
        this.LIZIZ = true;
    }
}
