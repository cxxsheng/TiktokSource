package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zbb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906600zbb {
    public final String LIZ;
    public final C1906610zbc LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1906600zbb) {
            return CheckNpe.checkEqual(((C1906600zbb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiCardFmpInfoRecord:%s,%s", LIZ());
    }

    public C1906600zbb(String nodeTag, C1906610zbc fmpCardInfo) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(fmpCardInfo, "fmpCardInfo");
        this.LIZ = nodeTag;
        this.LIZIZ = fmpCardInfo;
    }
}
