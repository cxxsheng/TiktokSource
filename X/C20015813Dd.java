package X;

import com.bytedance.locallife.aweme.groupon.ai.NearbyClientAiBusiness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Dd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20015813Dd {
    public final NearbyClientAiBusiness LIZ;
    public final C13HV LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20015813Dd) {
            return CheckNpe.checkEqual(((C20015813Dd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyClientAiEvent:%s,%s", LIZ());
    }

    public C20015813Dd(NearbyClientAiBusiness business, C13HV param) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = business;
        this.LIZIZ = param;
    }
}
