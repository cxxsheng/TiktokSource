package X;

import android.graphics.RectF;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ybV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868100ybV {
    public final int LIZ;
    public final RectF LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1868100ybV) {
            return CheckNpe.checkEqual(((C1868100ybV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OHRPredictTouchAreaImpl:%s,%s", LIZ());
    }

    public C1868100ybV(int i, RectF area) {
        Intrinsics.checkNotNullParameter(area, "area");
        this.LIZ = i;
        this.LIZIZ = area;
    }
}
