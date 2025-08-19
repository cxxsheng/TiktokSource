package X;

import com.ss.android.ugc.aweme.shortvideo.edit.newcover.revert.QuantityType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IGY, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IGY implements C0U1B {
    public final QuantityType LIZ;
    public final C1IGX LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1IGY) {
            return CheckNpe.checkEqual(((C1IGY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("QuantityModify:%s,%s", LIZ());
    }

    public C1IGY(QuantityType type, C1IGX layerInfo) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(layerInfo, "layerInfo");
        this.LIZ = type;
        this.LIZIZ = layerInfo;
    }
}
