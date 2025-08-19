package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pbq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522350pbq {
    public boolean LIZ;
    public Map<String, String[]> LIZIZ;
    public boolean LIZJ;

    public C1522350pbq() {
        this(false, false, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1522350pbq) {
            return CheckNpe.checkEqual(((C1522350pbq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WebAuthStrategyConfig:%s,%s,%s", LIZ());
    }

    public C1522350pbq(boolean z, boolean z2, int i) {
        Map<String, String[]> privateDomains;
        z = (i & 1) != 0 ? false : z;
        if ((i & 2) != 0) {
            privateDomains = MapsKt__MapsKt.emptyMap();
        } else {
            privateDomains = null;
        }
        z2 = (i & 4) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(privateDomains, "privateDomains");
        this.LIZ = z;
        this.LIZIZ = privateDomains;
        this.LIZJ = z2;
    }
}
