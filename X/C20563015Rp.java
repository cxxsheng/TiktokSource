package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Rp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20563015Rp implements C15SU {
    public final long LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final C20563615Rv LIZLLL;
    public final Function0<Unit> LJ;
    public final Function1<? super Integer, Unit> LJFF;
    public final View LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20563015Rp)) {
            return false;
        }
        C20563015Rp c20563015Rp = (C20563015Rp) obj;
        return this.LIZ == c20563015Rp.LIZ && this.LIZIZ == c20563015Rp.LIZIZ && this.LIZJ == c20563015Rp.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20563015Rp.LIZLLL) && Intrinsics.areEqual(this.LJ, c20563015Rp.LJ) && Intrinsics.areEqual(this.LJFF, c20563015Rp.LJFF) && Intrinsics.areEqual(this.LJI, c20563015Rp.LJI);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        Function1<? super Integer, Unit> function1 = this.LJFF;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        View view = this.LJI;
        return iHashCode2 + (view != null ? view.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterExpandParams(animTime=");
        sb.append(this.LIZ);
        sb.append(", foldHeight=");
        sb.append(this.LIZIZ);
        sb.append(", expandHeight=");
        sb.append(this.LIZJ);
        sb.append(", foldStatus=");
        sb.append(this.LIZLLL);
        sb.append(", animEndListener=");
        sb.append(this.LJ);
        sb.append(", tabHeightListener=");
        sb.append(this.LJFF);
        sb.append(", animView=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20563015Rp(long j, int i, int i2, C20563615Rv foldStatus, Function0 animEndListener, Function1 function1, C15SV c15sv) {
        Intrinsics.checkNotNullParameter(foldStatus, "foldStatus");
        Intrinsics.checkNotNullParameter(animEndListener, "animEndListener");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = foldStatus;
        this.LJ = animEndListener;
        this.LJFF = function1;
        this.LJI = c15sv;
    }
}
