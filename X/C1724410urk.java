package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0urk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724410urk {
    public final boolean LIZ;
    public final CharSequence LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1724410urk)) {
            return false;
        }
        C1724410urk c1724410urk = (C1724410urk) obj;
        return this.LIZ == c1724410urk.LIZ && Intrinsics.areEqual(this.LIZIZ, c1724410urk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1724410urk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1724410urk.LIZLLL) && Intrinsics.areEqual(this.LJ, c1724410urk.LJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        CharSequence charSequence = this.LIZIZ;
        int iHashCode = (i + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClubState(show=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append((Object) this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(", resId=");
        sb.append(this.LIZLLL);
        sb.append(", iconWidth=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1724410urk() {
        this(false, "", null, null, null);
    }

    public C1724410urk(boolean z, CharSequence charSequence, String str, Integer num, Integer num2) {
        this.LIZ = z;
        this.LIZIZ = charSequence;
        this.LIZJ = str;
        this.LIZLLL = num;
        this.LJ = num2;
    }
}
