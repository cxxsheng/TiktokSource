package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sLE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627370sLE {
    public final int LIZ;
    public final View LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1627370sLE)) {
            return false;
        }
        C1627370sLE c1627370sLE = (C1627370sLE) obj;
        return this.LIZ == c1627370sLE.LIZ && Intrinsics.areEqual(this.LIZIZ, c1627370sLE.LIZIZ) && this.LIZJ == c1627370sLE.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1627370sLE.LIZLLL) && this.LJ == c1627370sLE.LJ && this.LJFF == c1627370sLE.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShortTermIcon(typeId=");
        sb.append(this.LIZ);
        sb.append(", view=");
        sb.append(this.LIZIZ);
        sb.append(", blockingEntryMs=");
        sb.append(this.LIZJ);
        sb.append(", iconDesc=");
        sb.append(this.LIZLLL);
        sb.append(", isEnhancedTouch=");
        sb.append(this.LJ);
        sb.append(", dynamicPriority=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode = (this.LIZ * 31) + (this.LIZIZ.hashCode() * 31);
        long j = this.LIZJ;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public C1627370sLE(int i, View view, long j, String iconDesc, boolean z, long j2) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(iconDesc, "iconDesc");
        this.LIZ = i;
        this.LIZIZ = view;
        this.LIZJ = j;
        this.LIZLLL = iconDesc;
        this.LJ = z;
        this.LJFF = j2;
        view.setTag(Boolean.valueOf(z));
    }
}
