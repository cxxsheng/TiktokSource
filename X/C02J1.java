package X;

import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2PrefetchType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02J1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02J1 {
    public final Map<String, Object> LIZ;
    public final Map<String, Object> LIZIZ;
    public final NearbyC2PrefetchType LIZJ;
    public boolean LIZLLL;

    public C02J1() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C02J1) {
            return CheckNpe.checkEqual(((C02J1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyC2RequesterCheckParams:%s,%s,%s,%s", LIZ());
    }

    public C02J1(Map params, Map header, NearbyC2PrefetchType c2PrefetchType) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(c2PrefetchType, "c2PrefetchType");
        this.LIZ = params;
        this.LIZIZ = header;
        this.LIZJ = c2PrefetchType;
        this.LIZLLL = false;
    }
}
