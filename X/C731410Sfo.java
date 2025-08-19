package X;

import android.graphics.Rect;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731410Sfo {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final Rect LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C731410Sfo) {
            return CheckNpe.checkEqual(((C731410Sfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FusionCoverInfo:%s,%s,%s,%s", LIZ());
    }

    public C731410Sfo(float f, float f2, float f3, Rect cropRect) {
        Intrinsics.checkNotNullParameter(cropRect, "cropRect");
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = cropRect;
    }
}
