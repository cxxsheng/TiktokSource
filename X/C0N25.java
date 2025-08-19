package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N25, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N25 {
    public final Number LIZ;
    public final Number LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Number[] LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0N25)) {
            return false;
        }
        C0N25 c0n25 = (C0N25) obj;
        return Intrinsics.areEqual(this.LIZ, c0n25.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0n25.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0n25.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0n25.LIZLLL) && Intrinsics.areEqual(this.LJ, c0n25.LJ);
    }

    public final int hashCode() {
        return (((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + Arrays.hashCode(this.LJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorPendantLayout(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", showAt=");
        sb.append(this.LIZJ);
        sb.append(", gravity=");
        sb.append(this.LIZLLL);
        sb.append(", margins=");
        sb.append(Arrays.toString(this.LJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0N25(Number width, Number height, String showAt, String gravity, Number[] margins) {
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(height, "height");
        Intrinsics.checkNotNullParameter(showAt, "showAt");
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        Intrinsics.checkNotNullParameter(margins, "margins");
        this.LIZ = width;
        this.LIZIZ = height;
        this.LIZJ = showAt;
        this.LIZLLL = gravity;
        this.LJ = margins;
    }
}
