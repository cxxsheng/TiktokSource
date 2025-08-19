package X;

import android.graphics.Typeface;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S0f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718500S0f {
    public final Integer LIZ;
    public final CharSequence LIZIZ;
    public final Integer LIZJ;
    public final Typeface LIZLLL;
    public final Function2<InterfaceC428000Gjb, View, Unit> LJ;

    public C718500S0f() {
        this(null, null, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C718500S0f)) {
            return false;
        }
        C718500S0f c718500S0f = (C718500S0f) obj;
        return Intrinsics.areEqual(this.LIZ, c718500S0f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c718500S0f.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c718500S0f.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c718500S0f.LIZLLL) && Intrinsics.areEqual(this.LJ, c718500S0f.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        CharSequence charSequence = this.LIZIZ;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Typeface typeface = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (typeface == null ? 0 : typeface.hashCode())) * 31;
        Function2<InterfaceC428000Gjb, View, Unit> function2 = this.LJ;
        return iHashCode4 + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogButton(icon=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append((Object) this.LIZIZ);
        sb.append(", textColor=");
        sb.append(this.LIZJ);
        sb.append(", textTypeface=");
        sb.append(this.LIZLLL);
        sb.append(", onClick=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C718500S0f(CharSequence charSequence, Integer num, Typeface typeface, Function2 function2, int i) {
        charSequence = (i & 2) != 0 ? null : charSequence;
        num = (i & 4) != 0 ? null : num;
        typeface = (i & 8) != 0 ? null : typeface;
        function2 = (i & 16) != 0 ? null : function2;
        this.LIZ = null;
        this.LIZIZ = charSequence;
        this.LIZJ = num;
        this.LIZLLL = typeface;
        this.LJ = function2;
    }
}
