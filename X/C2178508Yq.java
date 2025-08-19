package X;

import Y.ACListenerS42S0100000_4;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Yq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2178508Yq {
    public final int LIZ = 4;
    public final int LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final View.OnClickListener LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2178508Yq)) {
            return false;
        }
        C2178508Yq c2178508Yq = (C2178508Yq) obj;
        return this.LIZ == c2178508Yq.LIZ && this.LIZIZ == c2178508Yq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2178508Yq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2178508Yq.LIZLLL) && Intrinsics.areEqual(this.LJ, c2178508Yq.LJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        View.OnClickListener onClickListener = this.LJ;
        return iHashCode2 + (onClickListener != null ? onClickListener.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SuffixColor(fromIndex=");
        sb.append(this.LIZ);
        sb.append(", toIndex=");
        sb.append(this.LIZIZ);
        sb.append(", color=");
        sb.append(this.LIZJ);
        sb.append(", style=");
        sb.append(this.LIZLLL);
        sb.append(", listener=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2178508Yq(int i, Integer num, Integer num2, ACListenerS42S0100000_4 aCListenerS42S0100000_4) {
        this.LIZIZ = i;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = aCListenerS42S0100000_4;
    }
}
