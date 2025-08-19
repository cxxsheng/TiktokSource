package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S0Y, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S0Y {
    public final CharSequence LIZ;
    public final Integer LIZIZ;
    public final boolean LIZJ;
    public final Integer LIZLLL;
    public final Function1<View, Unit> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0S0Y)) {
            return false;
        }
        C0S0Y c0s0y = (C0S0Y) obj;
        return Intrinsics.areEqual(this.LIZ, c0s0y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0s0y.LIZIZ) && this.LIZJ == c0s0y.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0s0y.LIZLLL) && Intrinsics.areEqual(this.LJ, c0s0y.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Function1<View, Unit> function1 = this.LJ;
        return iHashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DuxPromptButtonItem(title=");
        sb.append((Object) this.LIZ);
        sb.append(", iconRes=");
        sb.append(this.LIZIZ);
        sb.append(", isHighlight=");
        sb.append(this.LIZJ);
        sb.append(", titleTextDpSize=");
        sb.append(this.LIZLLL);
        sb.append(", listener=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C0S0Y LIZ(C0S0Y c0s0y, CharSequence charSequence, Function1 function1, int i) {
        Integer num;
        boolean z;
        Function1 function12 = function1;
        CharSequence title = charSequence;
        if ((i & 1) != 0) {
            title = c0s0y.LIZ;
        }
        Integer num2 = null;
        if ((i & 2) != 0) {
            num = c0s0y.LIZIZ;
        } else {
            num = null;
        }
        if ((i & 4) != 0) {
            z = c0s0y.LIZJ;
        } else {
            z = false;
        }
        if ((i & 8) != 0) {
            num2 = c0s0y.LIZLLL;
        }
        if ((i & 16) != 0) {
            function12 = c0s0y.LJ;
        }
        c0s0y.getClass();
        Intrinsics.checkNotNullParameter(title, "title");
        return new C0S0Y(title, num, z, num2, function12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0S0Y(CharSequence title, Integer num, boolean z, Integer num2, Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
        this.LIZIZ = num;
        this.LIZJ = z;
        this.LIZLLL = num2;
        this.LJ = function1;
    }

    public /* synthetic */ C0S0Y(CharSequence charSequence, Integer num, boolean z, Integer num2, Function1 function1, int i) {
        this(charSequence, (i & 2) != 0 ? null : num, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : num2, (i & 16) == 0 ? function1 : null);
    }
}
