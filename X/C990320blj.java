package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0blj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990320blj {
    public final View LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C990320blj)) {
            return false;
        }
        C990320blj c990320blj = (C990320blj) obj;
        return Intrinsics.areEqual(this.LIZ, c990320blj.LIZ) && this.LIZIZ == c990320blj.LIZIZ && this.LIZJ == c990320blj.LIZJ && this.LIZLLL == c990320blj.LIZLLL;
    }

    public final int hashCode() {
        View view = this.LIZ;
        return ((((((view == null ? 0 : view.hashCode()) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiamondTargetViewInfo(targetView=");
        sb.append(this.LIZ);
        sb.append(", scrollDy=");
        sb.append(this.LIZIZ);
        sb.append(", isInScroll=");
        sb.append(this.LIZJ);
        sb.append(", isCovered=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C990320blj(View view, int i, boolean z, boolean z2) {
        this.LIZ = view;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
