package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xpt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838580xpt {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final boolean LJ;
    public final Drawable LJFF;
    public final Function1<C1842120xvb, C0ADM> LJI;

    public C1838580xpt() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1838580xpt)) {
            return false;
        }
        C1838580xpt c1838580xpt = (C1838580xpt) obj;
        return Intrinsics.areEqual(this.LIZ, c1838580xpt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1838580xpt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1838580xpt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1838580xpt.LIZLLL) && this.LJ == c1838580xpt.LJ && Intrinsics.areEqual(this.LJFF, c1838580xpt.LJFF) && Intrinsics.areEqual(this.LJI, c1838580xpt.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Drawable drawable = this.LJFF;
        int iHashCode4 = (iHashCode3 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Function1<C1842120xvb, C0ADM> function1 = this.LJI;
        return iHashCode4 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ButtonState(id=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", textColor=");
        sb.append(this.LIZJ);
        sb.append(", background=");
        sb.append(this.LIZLLL);
        sb.append(", isEnable=");
        sb.append(this.LJ);
        sb.append(", iconDrawable=");
        sb.append(this.LJFF);
        sb.append(", customUiStateGenerator=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1838580xpt(String id, String text, Integer num, Integer num2, boolean z, int i) {
        num = (i & 4) != 0 ? null : num;
        num2 = (i & 8) != 0 ? null : num2;
        z = (i & 16) != 0 ? true : z;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = id;
        this.LIZIZ = text;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = z;
        this.LJFF = null;
        this.LJI = null;
    }
}
