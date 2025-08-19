package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04B7, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04B7 {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final List<Bitmap> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C04B7) {
            return CheckNpe.checkEqual(((C04B7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StackImagesLayout$DisplayParams:%s,%s,%s,%s", LIZ());
    }

    public C04B7(List bitmaps, float f, int i, int i2) {
        Intrinsics.checkNotNullParameter(bitmaps, "bitmaps");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = bitmaps;
    }
}
