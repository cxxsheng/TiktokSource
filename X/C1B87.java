package X;

import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B87, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B87 {
    public final int LIZ;
    public final int LIZIZ;
    public final ViewGroup.LayoutParams LIZJ;
    public final boolean LIZLLL;
    public final String LJ;

    public C1B87() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1B87)) {
            return false;
        }
        C1B87 c1b87 = (C1B87) obj;
        return this.LIZ == c1b87.LIZ && this.LIZIZ == c1b87.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1b87.LIZJ) && this.LIZLLL == c1b87.LIZLLL && Intrinsics.areEqual(this.LJ, c1b87.LJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        ViewGroup.LayoutParams layoutParams = this.LIZJ;
        int iHashCode = (((i + (layoutParams == null ? 0 : layoutParams.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContainerConfig(layoutId=");
        sb.append(this.LIZ);
        sb.append(", parentViewId=");
        sb.append(this.LIZIZ);
        sb.append(", feedLayoutParams=");
        sb.append(this.LIZJ);
        sb.append(", needDoubleBallSwipeRefreshLayout=");
        sb.append(this.LIZLLL);
        sb.append(", nitaViewTag=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1B87(int i) {
        this(-1, -1, null, true, null);
    }

    public C1B87(int i, int i2, ViewGroup.LayoutParams layoutParams, boolean z, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = layoutParams;
        this.LIZLLL = z;
        this.LJ = str;
    }
}
