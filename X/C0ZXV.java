package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZXV, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZXV extends C0ZYG {
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public Context LJII;
    public String LJIIIIZZ;

    public C0ZXV() {
        this(false, false, false, false, false, false, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ZXV)) {
            return false;
        }
        C0ZXV c0zxv = (C0ZXV) obj;
        return this.LIZIZ == c0zxv.LIZIZ && this.LIZJ == c0zxv.LIZJ && this.LIZLLL == c0zxv.LIZLLL && this.LJ == c0zxv.LJ && this.LJFF == c0zxv.LJFF && this.LJI == c0zxv.LJI && Intrinsics.areEqual(this.LJII, c0zxv.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0zxv.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = (((((((((((this.LIZIZ ? 1231 : 1237) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        Context context = this.LJII;
        return ((i + (context == null ? 0 : context.hashCode())) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Preparing(renderViewBound=");
        sb.append(this.LIZIZ);
        sb.append(", surfaceReady=");
        sb.append(this.LIZJ);
        sb.append(", playerPrepared=");
        sb.append(this.LIZLLL);
        sb.append(", firstFrame=");
        sb.append(this.LJ);
        sb.append(", reset=");
        sb.append(this.LJFF);
        sb.append(", preCreateSurface=");
        sb.append(this.LJI);
        sb.append(", activity=");
        sb.append(this.LJII);
        sb.append(", resolution=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0ZXV(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i) {
        String resolution;
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        z3 = (i & 4) != 0 ? false : z3;
        z4 = (i & 8) != 0 ? false : z4;
        z5 = (i & 16) != 0 ? false : z5;
        z6 = (i & 32) != 0 ? false : z6;
        if ((i & 128) != 0) {
            resolution = "";
        } else {
            resolution = null;
        }
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = z6;
        this.LJII = null;
        this.LJIIIIZZ = resolution;
    }
}
