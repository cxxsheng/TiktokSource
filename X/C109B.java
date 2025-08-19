package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.109B, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C109B implements C109M {
    public final int LIZ;
    public final int LIZIZ;
    public final C815570VsG LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C109B)) {
            return false;
        }
        C109B c109b = (C109B) obj;
        return this.LIZ == c109b.LIZ && this.LIZIZ == c109b.LIZIZ && Intrinsics.areEqual(this.LIZJ, c109b.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        C815570VsG c815570VsG = this.LIZJ;
        return i + (c815570VsG == null ? 0 : c815570VsG.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GridHeightLightCardConfig(gridSpan=");
        sb.append(this.LIZ);
        sb.append(", maxRow=");
        sb.append(this.LIZIZ);
        sb.append(", nestedGridConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C109M
    public final int LIZ() {
        return this.LIZIZ;
    }

    @Override // X.C109M
    public final int LIZIZ() {
        return this.LIZ;
    }

    public C109B(int i, C815570VsG c815570VsG, int i2) {
        int i3;
        if ((i2 & 2) != 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        c815570VsG = (i2 & 4) != 0 ? null : c815570VsG;
        this.LIZ = i;
        this.LIZIZ = i3;
        this.LIZJ = c815570VsG;
    }
}
