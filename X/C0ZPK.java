package X;

import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPK, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPK {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final Rect LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ZPK)) {
            return false;
        }
        C0ZPK c0zpk = (C0ZPK) obj;
        return this.LIZ == c0zpk.LIZ && this.LIZIZ == c0zpk.LIZIZ && this.LIZJ == c0zpk.LIZJ && this.LIZLLL == c0zpk.LIZLLL && this.LJ == c0zpk.LJ && Intrinsics.areEqual(this.LJFF, c0zpk.LJFF) && this.LJI == c0zpk.LJI;
    }

    public final int hashCode() {
        int i = ((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        Rect rect = this.LJFF;
        return ((i + (rect == null ? 0 : rect.hashCode())) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerGameExtraLayoutConfig(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", top=");
        sb.append(this.LIZJ);
        sb.append(", left=");
        sb.append(this.LIZLLL);
        sb.append(", gravity=");
        sb.append(this.LJ);
        sb.append(", cropRect=");
        sb.append(this.LJFF);
        sb.append(", landStyle=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0ZPK() {
        this(0, 0, 0, 0, 0, null, false);
    }

    public C0ZPK(int i, int i2, int i3, int i4, int i5, Rect rect, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = rect;
        this.LJI = z;
    }
}
