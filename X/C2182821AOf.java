package X;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AOf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182821AOf {
    public final Bitmap LIZ;
    public final Rect LIZIZ;
    public final Matrix LIZJ;
    public final int LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2182821AOf)) {
            return false;
        }
        C2182821AOf c2182821AOf = (C2182821AOf) obj;
        return Intrinsics.areEqual(this.LIZ, c2182821AOf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2182821AOf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2182821AOf.LIZJ) && this.LIZLLL == c2182821AOf.LIZLLL && this.LJ == c2182821AOf.LJ;
    }

    public final int hashCode() {
        Bitmap bitmap = this.LIZ;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        Rect rect = this.LIZIZ;
        int iHashCode2 = (iHashCode + (rect == null ? 0 : rect.hashCode())) * 31;
        Matrix matrix = this.LIZJ;
        return ((((iHashCode2 + (matrix != null ? matrix.hashCode() : 0)) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DisplayParams(currentDisplayBitmap=");
        sb.append(this.LIZ);
        sb.append(", cutLimitAreaRect=");
        sb.append(this.LIZIZ);
        sb.append(", adjustOuterMatrix=");
        sb.append(this.LIZJ);
        sb.append(", selectedRatioIndex=");
        sb.append(this.LIZLLL);
        sb.append(", fromInit=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2182821AOf() {
        this(null, null, null, 0, false);
    }

    public C2182821AOf(Bitmap bitmap, Rect rect, Matrix matrix, int i, boolean z) {
        this.LIZ = bitmap;
        this.LIZIZ = rect;
        this.LIZJ = matrix;
        this.LIZLLL = i;
        this.LJ = z;
    }
}
