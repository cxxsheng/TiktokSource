package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Uu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21590519Uu {
    public final View LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final double LIZLLL;
    public final double LJ;
    public final int LJFF;

    public C21590519Uu() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21590519Uu)) {
            return false;
        }
        C21590519Uu c21590519Uu = (C21590519Uu) obj;
        return Intrinsics.areEqual(this.LIZ, c21590519Uu.LIZ) && this.LIZIZ == c21590519Uu.LIZIZ && this.LIZJ == c21590519Uu.LIZJ && Double.compare(this.LIZLLL, c21590519Uu.LIZLLL) == 0 && Double.compare(this.LJ, c21590519Uu.LJ) == 0 && this.LJFF == c21590519Uu.LJFF;
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (((((view == null ? 0 : view.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZLLL);
        int i = (iHashCode + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.LJ);
        return ((i + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlurCoverViewParams(blurCoverView=");
        sb.append(this.LIZ);
        sb.append(", originColouringWidth=");
        sb.append(this.LIZIZ);
        sb.append(", originColouringHeight=");
        sb.append(this.LIZJ);
        sb.append(", originColouringViewRatio=");
        sb.append(this.LIZLLL);
        sb.append(", originColouringContainerRatio=");
        sb.append(this.LJ);
        sb.append(", videoViewTopDistance=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C21590519Uu(int i) {
        this(null, 0, 0, 0.0d, 0.0d, 0);
    }

    public C21590519Uu(View view, int i, int i2, double d, double d2, int i3) {
        this.LIZ = view;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = d;
        this.LJ = d2;
        this.LJFF = i3;
    }
}
