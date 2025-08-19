package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C772020UAb {
    public final boolean LIZ;
    public final View LIZIZ;
    public final float LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C772020UAb)) {
            return false;
        }
        C772020UAb c772020UAb = (C772020UAb) obj;
        return this.LIZ == c772020UAb.LIZ && Intrinsics.areEqual(this.LIZIZ, c772020UAb.LIZIZ) && Float.compare(this.LIZJ, c772020UAb.LIZJ) == 0 && this.LIZLLL == c772020UAb.LIZLLL && this.LJ == c772020UAb.LJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        View view = this.LIZIZ;
        return ((((((i + (view == null ? 0 : view.hashCode())) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlideBubbleShowEvent(show=");
        sb.append(this.LIZ);
        sb.append(", itemView=");
        sb.append(this.LIZIZ);
        sb.append(", arrowOffset=");
        sb.append(this.LIZJ);
        sb.append(", xOffset=");
        sb.append(this.LIZLLL);
        sb.append(", yOffset=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C772020UAb(boolean z, View view, float f, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = view;
        this.LIZJ = f;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
