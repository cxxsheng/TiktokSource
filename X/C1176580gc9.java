package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gc9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176580gc9 {
    public final Drawable LIZ;
    public final Drawable LIZIZ;
    public final Drawable LIZJ;
    public final Drawable LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1176580gc9)) {
            return false;
        }
        C1176580gc9 c1176580gc9 = (C1176580gc9) obj;
        return Intrinsics.areEqual(this.LIZ, c1176580gc9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1176580gc9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1176580gc9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1176580gc9.LIZLLL);
    }

    public final int hashCode() {
        Drawable drawable = this.LIZ;
        int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
        Drawable drawable2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (drawable2 == null ? 0 : drawable2.hashCode())) * 31;
        Drawable drawable3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (drawable3 == null ? 0 : drawable3.hashCode())) * 31;
        Drawable drawable4 = this.LIZLLL;
        return iHashCode3 + (drawable4 != null ? drawable4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EdgePropertyContainer(searchIconDrawable=");
        sb.append(this.LIZ);
        sb.append(", btnClearDrawable=");
        sb.append(this.LIZIZ);
        sb.append(", inputContainerDrawable=");
        sb.append(this.LIZJ);
        sb.append(", searchBackDrawable=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1176580gc9() {
        this(null, null, null, null);
    }

    public C1176580gc9(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        this.LIZ = drawable;
        this.LIZIZ = drawable2;
        this.LIZJ = drawable3;
        this.LIZLLL = drawable4;
    }
}
