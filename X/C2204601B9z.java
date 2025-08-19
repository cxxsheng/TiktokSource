package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204601B9z {
    public final C1BA0 LIZ;
    public final Map<String, C1BA0> LIZIZ;

    public C2204601B9z() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2204601B9z) {
            return CheckNpe.checkEqual(((C2204601B9z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("C2CoverSizeRuleConfig:%s,%s", LIZ());
    }

    public /* synthetic */ C2204601B9z(int i) {
        this(C1BA2.LIZ(C1BA2.LIZIZ()), MapsKt__MapsKt.emptyMap());
    }

    public C2204601B9z(C1BA0 defaultRule, Map<String, C1BA0> rulesMap) {
        Intrinsics.checkNotNullParameter(defaultRule, "defaultRule");
        Intrinsics.checkNotNullParameter(rulesMap, "rulesMap");
        this.LIZ = defaultRule;
        this.LIZIZ = rulesMap;
    }
}
