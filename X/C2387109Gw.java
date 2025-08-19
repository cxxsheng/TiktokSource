package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Gw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2387109Gw {
    public final C676990QaE LIZ;
    public final List<C1388360m7j> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2387109Gw) {
            return CheckNpe.checkEqual(((C2387109Gw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AggregateResult:%s,%s", LIZ());
    }

    public C2387109Gw(C676990QaE info, List<C1388360m7j> assets) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(assets, "assets");
        this.LIZ = info;
        this.LIZIZ = assets;
    }
}
