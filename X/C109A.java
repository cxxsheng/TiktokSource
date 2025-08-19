package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pad_impl.channel.child.config.GridVajraInteractType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.109A, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C109A {
    public final GridVajraInteractType LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final C815570VsG LJ;
    public final float LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C109A)) {
            return false;
        }
        C109A c109a = (C109A) obj;
        return this.LIZ == c109a.LIZ && this.LIZIZ == c109a.LIZIZ && this.LIZJ == c109a.LIZJ && this.LIZLLL == c109a.LIZLLL && Intrinsics.areEqual(this.LJ, c109a.LJ) && Float.compare(this.LJFF, c109a.LJFF) == 0;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        C815570VsG c815570VsG = this.LJ;
        return ((iHashCode + (c815570VsG == null ? 0 : c815570VsG.hashCode())) * 31) + Float.floatToIntBits(this.LJFF);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GridVajraConfig(interactType=");
        sb.append(this.LIZ);
        sb.append(", itemGutter=");
        sb.append(this.LIZIZ);
        sb.append(", iconSizeDp=");
        sb.append(this.LIZJ);
        sb.append(", maxItemSize=");
        sb.append(this.LIZLLL);
        sb.append(", nestedGridConfig=");
        sb.append(this.LJ);
        sb.append(", titleSize=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C109A LIZ(C109A c109a, C815570VsG c815570VsG) {
        GridVajraInteractType interactType = c109a.LIZ;
        int i = c109a.LIZIZ;
        int i2 = c109a.LIZJ;
        int i3 = c109a.LIZLLL;
        float f = c109a.LJFF;
        Intrinsics.checkNotNullParameter(interactType, "interactType");
        return new C109A(interactType, i, i2, i3, c815570VsG, f);
    }

    public /* synthetic */ C109A(GridVajraInteractType gridVajraInteractType, int i, int i2, int i3, C815570VsG c815570VsG) {
        this(gridVajraInteractType, i, i2, i3, c815570VsG, 14.0f);
    }

    public C109A(GridVajraInteractType interactType, int i, int i2, int i3, C815570VsG c815570VsG, float f) {
        Intrinsics.checkNotNullParameter(interactType, "interactType");
        this.LIZ = interactType;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = c815570VsG;
        this.LJFF = f;
    }
}
