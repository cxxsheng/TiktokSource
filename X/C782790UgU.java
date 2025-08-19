package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782790UgU {
    public int LIZ = 1;
    public final String LIZIZ = "";
    public String LIZJ = null;
    public final int LIZLLL = 8;
    public final Function1<? super View, Boolean> LJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C782790UgU)) {
            return false;
        }
        C782790UgU c782790UgU = (C782790UgU) obj;
        return this.LIZ == c782790UgU.LIZ && Intrinsics.areEqual(this.LIZIZ, c782790UgU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c782790UgU.LIZJ) && this.LIZLLL == c782790UgU.LIZLLL && Intrinsics.areEqual(this.LJ, c782790UgU.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31;
        Function1<? super View, Boolean> function1 = this.LJ;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleStatus(status=");
        sb.append(this.LIZ);
        sb.append(", queryText=");
        sb.append(this.LIZIZ);
        sb.append(", finishText=");
        sb.append(this.LIZJ);
        sb.append(", arrowVisible=");
        sb.append(this.LIZLLL);
        sb.append(", copilotClickHandler=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
