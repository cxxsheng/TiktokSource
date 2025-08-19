package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1345, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1345 {
    public final Map<String, C501140JeH> LIZ;
    public final AnonymousClass1344 LIZIZ;

    public AnonymousClass1345() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass1345) {
            return CheckNpe.checkEqual(((AnonymousClass1345) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CollectManager$Config:%s,%s", LIZ());
    }

    public AnonymousClass1345(Map collectorConfigs) {
        Intrinsics.checkNotNullParameter(collectorConfigs, "collectorConfigs");
        this.LIZ = collectorConfigs;
        this.LIZIZ = null;
    }
}
