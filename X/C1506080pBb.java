package X;

import com.bytedance.ies.bullet.core.kit.bridge.BridgeRegistry;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pBb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1506080pBb {
    public final InterfaceC1506120pBf LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1506080pBb) {
            return CheckNpe.checkEqual(((C1506080pBb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BridgeMergeOperation:%s,%s", LIZ());
    }

    public C1506080pBb(BridgeRegistry otherRegistry, boolean z) {
        Intrinsics.checkNotNullParameter(otherRegistry, "otherRegistry");
        this.LIZ = otherRegistry;
        this.LIZIZ = z;
    }
}
