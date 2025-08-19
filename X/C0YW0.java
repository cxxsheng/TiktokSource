package X;

import android.text.SpannableString;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YW0, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YW0 {
    public final SpannableString LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final C879630YVy LIZLLL;
    public final C879630YVy LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0YW0)) {
            return false;
        }
        C0YW0 c0yw0 = (C0YW0) obj;
        return Intrinsics.areEqual(this.LIZ, c0yw0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0yw0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0yw0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0yw0.LIZLLL) && Intrinsics.areEqual(this.LJ, c0yw0.LJ);
    }

    public final int hashCode() {
        SpannableString spannableString = this.LIZ;
        int iHashCode = (spannableString == null ? 0 : spannableString.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        C879630YVy c879630YVy = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c879630YVy == null ? 0 : c879630YVy.hashCode())) * 31;
        C879630YVy c879630YVy2 = this.LJ;
        return iHashCode4 + (c879630YVy2 != null ? c879630YVy2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Text(text=");
        sb.append((Object) this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(", testSizeSp=");
        sb.append(this.LIZJ);
        sb.append(", compoundDrawableLeft=");
        sb.append(this.LIZLLL);
        sb.append(", compoundDrawableRight=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0YW0(SpannableString spannableString, Integer num, Integer num2, C879630YVy c879630YVy, C879630YVy c879630YVy2, int i) {
        num = (i & 2) != 0 ? null : num;
        num2 = (i & 4) != 0 ? null : num2;
        c879630YVy = (i & 8) != 0 ? null : c879630YVy;
        c879630YVy2 = (i & 16) != 0 ? null : c879630YVy2;
        this.LIZ = spannableString;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = c879630YVy;
        this.LJ = c879630YVy2;
    }
}
