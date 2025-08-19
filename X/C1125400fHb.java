package X;

import android.graphics.Rect;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125400fHb {
    public final int LIZ;
    public final int LIZIZ;
    public final Rect LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1125400fHb) {
            return CheckNpe.checkEqual(((C1125400fHb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SurfaceInfo:%s,%s,%s", LIZ());
    }

    public C1125400fHb(int i, int i2, Rect marginRect) {
        Intrinsics.checkNotNullParameter(marginRect, "marginRect");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = marginRect;
    }
}
