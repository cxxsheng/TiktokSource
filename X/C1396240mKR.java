package X;

import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mKR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396240mKR {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final ViewGroup.MarginLayoutParams LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1396240mKR)) {
            return false;
        }
        C1396240mKR c1396240mKR = (C1396240mKR) obj;
        return this.LIZ == c1396240mKR.LIZ && this.LIZIZ == c1396240mKR.LIZIZ && this.LIZJ == c1396240mKR.LIZJ && this.LIZLLL == c1396240mKR.LIZLLL && this.LJ == c1396240mKR.LJ && Intrinsics.areEqual(this.LJFF, c1396240mKR.LJFF);
    }

    public final int hashCode() {
        int i = ((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        ViewGroup.MarginLayoutParams marginLayoutParams = this.LJFF;
        return i + (marginLayoutParams == null ? 0 : marginLayoutParams.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SurfaceViewParam(statusHeight=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(", marginTop=");
        sb.append(this.LIZLLL);
        sb.append(", marginLeft=");
        sb.append(this.LJ);
        sb.append(", param=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1396240mKR(int i, int i2, int i3, int i4, int i5, ViewGroup.MarginLayoutParams marginLayoutParams) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = marginLayoutParams;
    }
}
