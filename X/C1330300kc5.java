package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kc5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1330300kc5 {
    public final int LIZ;
    public final int LIZIZ;
    public final Drawable LIZJ;
    public final Drawable LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1330300kc5)) {
            return false;
        }
        C1330300kc5 c1330300kc5 = (C1330300kc5) obj;
        return this.LIZ == c1330300kc5.LIZ && this.LIZIZ == c1330300kc5.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1330300kc5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1330300kc5.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Drawable drawable = this.LIZJ;
        int iHashCode = (i + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Drawable drawable2 = this.LIZLLL;
        return iHashCode + (drawable2 != null ? drawable2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WidgetColorInfo(darkColor=");
        sb.append(this.LIZ);
        sb.append(", lightColor=");
        sb.append(this.LIZIZ);
        sb.append(", lightDrawable=");
        sb.append(this.LIZJ);
        sb.append(", darkDrawable=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1330300kc5(int i, int i2, Drawable drawable, Drawable drawable2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = drawable;
        this.LIZLLL = drawable2;
    }
}
