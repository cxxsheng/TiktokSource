package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0Evh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384540Evh {
    public final List<C384960EwN> LIZ;
    public IntRange LIZIZ;

    public C384540Evh() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C384540Evh) {
            return CheckNpe.checkEqual(((C384540Evh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SkyLightOperationUIState:%s,%s", LIZ());
    }

    public /* synthetic */ C384540Evh(int i) {
        this(new ArrayList(), new IntRange(-1, -1));
    }

    public C384540Evh(List<C384960EwN> operationItems, IntRange indexRange) {
        Intrinsics.checkNotNullParameter(operationItems, "operationItems");
        Intrinsics.checkNotNullParameter(indexRange, "indexRange");
        this.LIZ = operationItems;
        this.LIZIZ = indexRange;
    }
}
