package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m4P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386300m4P {
    public final boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final Drawable LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1386300m4P)) {
            return false;
        }
        C1386300m4P c1386300m4P = (C1386300m4P) obj;
        return this.LIZ == c1386300m4P.LIZ && this.LIZIZ == c1386300m4P.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1386300m4P.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1386300m4P.LIZLLL) && this.LJ == c1386300m4P.LJ;
    }

    public final int hashCode() {
        int iHashCode = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        Drawable drawable = this.LIZLLL;
        return ((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendsDailyBtnStatus(visibility=");
        sb.append(this.LIZ);
        sb.append(", iconType=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(", background=");
        sb.append(this.LIZLLL);
        sb.append(", textColor=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1386300m4P(boolean z, int i, String text, Drawable drawable, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = text;
        this.LIZLLL = drawable;
        this.LJ = i2;
    }
}
