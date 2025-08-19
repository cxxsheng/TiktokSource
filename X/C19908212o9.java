package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12o9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19908212o9 {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Drawable LIZLLL;

    public C19908212o9() {
        this(null, null, null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19908212o9)) {
            return false;
        }
        C19908212o9 c19908212o9 = (C19908212o9) obj;
        return Intrinsics.areEqual(this.LIZ, c19908212o9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19908212o9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19908212o9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19908212o9.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Drawable drawable = this.LIZLLL;
        return iHashCode3 + (drawable != null ? drawable.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabDefaultContent(title=");
        sb.append(this.LIZ);
        sb.append(", warnIconResId=");
        sb.append(this.LIZIZ);
        sb.append(", iconResId=");
        sb.append(this.LIZJ);
        sb.append(", iconResDrawable=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19908212o9(String str, Integer num, Integer num2, Drawable drawable, int i) {
        str = (i & 1) != 0 ? null : str;
        num = (i & 2) != 0 ? null : num;
        num2 = (i & 4) != 0 ? null : num2;
        drawable = (i & 8) != 0 ? null : drawable;
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = drawable;
    }
}
