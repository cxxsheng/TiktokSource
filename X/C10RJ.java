package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10RJ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10RJ {
    public final Drawable LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10RJ)) {
            return false;
        }
        C10RJ c10rj = (C10RJ) obj;
        return Intrinsics.areEqual(this.LIZ, c10rj.LIZ) && this.LIZIZ == c10rj.LIZIZ && this.LIZJ == c10rj.LIZJ && this.LIZLLL == c10rj.LIZLLL && this.LJ == c10rj.LJ;
    }

    public final int hashCode() {
        Drawable drawable = this.LIZ;
        return ((((((((drawable == null ? 0 : drawable.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageResConfig(imageRes=");
        sb.append(this.LIZ);
        sb.append(", marginLeft=");
        sb.append(this.LIZIZ);
        sb.append(", marginRight=");
        sb.append(this.LIZJ);
        sb.append(", drawableWidth=");
        sb.append(this.LIZLLL);
        sb.append(", drawableHeight=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C10RJ(Drawable drawable, int i, int i2, int i3, int i4) {
        this.LIZ = drawable;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
    }
}
