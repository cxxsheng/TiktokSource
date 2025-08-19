package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.TrendsMaterial;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kjR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334860kjR {
    public final TrendsMaterial LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrendsDetailMaterialModel:%s", this.LIZ);
    }

    public C1334860kjR(TrendsMaterial trendsMaterial) {
        Intrinsics.checkNotNullParameter(trendsMaterial, "trendsMaterial");
        this.LIZ = trendsMaterial;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1334860kjR)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1334860kjR) obj).LIZ}, new Object[]{this.LIZ});
    }
}
