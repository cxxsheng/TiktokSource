package X;

import android.graphics.RectF;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ShF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732300ShF {
    public final RectF LIZ;
    public final float LIZIZ;
    public final Pair<Float, Float> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C732300ShF) {
            return CheckNpe.checkEqual(((C732300ShF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GestureBorderData:%s,%s,%s", LIZ());
    }

    public C732300ShF(RectF boxRectF, float f, Pair<Float, Float> pixelWH) {
        Intrinsics.checkNotNullParameter(boxRectF, "boxRectF");
        Intrinsics.checkNotNullParameter(pixelWH, "pixelWH");
        this.LIZ = boxRectF;
        this.LIZIZ = f;
        this.LIZJ = pixelWH;
    }
}
