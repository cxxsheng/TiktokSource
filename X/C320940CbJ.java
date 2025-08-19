package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320940CbJ {
    public final List<C0CYD> LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C320940CbJ) {
            return CheckNpe.checkEqual(((C320940CbJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorV4VideoImageIndicator$IndicatorState:%s,%s,%s,%s", LIZ());
    }

    public C320940CbJ() {
        this(CollectionsKt__CollectionsKt.emptyList(), 0, false, 0);
    }

    public C320940CbJ(List<C0CYD> groupImages, int i, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(groupImages, "groupImages");
        this.LIZ = groupImages;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = i2;
    }
}
