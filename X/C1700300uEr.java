package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uEr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700300uEr {
    public float LIZ;
    public float LIZIZ;
    public int LIZJ = 0;
    public View LIZLLL = null;
    public boolean LJ;
    public boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1700300uEr)) {
            return false;
        }
        C1700300uEr c1700300uEr = (C1700300uEr) obj;
        return Float.compare(this.LIZ, c1700300uEr.LIZ) == 0 && Float.compare(this.LIZIZ, c1700300uEr.LIZIZ) == 0 && this.LIZJ == c1700300uEr.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1700300uEr.LIZLLL);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + this.LIZJ) * 31;
        View view = this.LIZLLL;
        return iFloatToIntBits + (view == null ? 0 : view.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentTransYAnimParams(from=");
        sb.append(this.LIZ);
        sb.append(", to=");
        sb.append(this.LIZIZ);
        sb.append(", headerHeight=");
        sb.append(this.LIZJ);
        sb.append(", videoView=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1700300uEr(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
