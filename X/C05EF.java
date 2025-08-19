package X;

import android.graphics.Typeface;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05EF, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05EF {
    public final int LIZ;
    public final Integer LIZIZ;
    public final CharSequence LIZJ;
    public final Integer LIZLLL;
    public final Typeface LJ;
    public final Integer LJFF;
    public final Function1<? super View, Unit> LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C05EF() {
        this(0, (Integer) null, (CharSequence) (0 == true ? 1 : 0), (Integer) (0 == true ? 1 : 0), (Typeface) (0 == true ? 1 : 0), (Function1) (0 == true ? 1 : 0), NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C05EF)) {
            return false;
        }
        C05EF c05ef = (C05EF) obj;
        return this.LIZ == c05ef.LIZ && Intrinsics.areEqual(this.LIZIZ, c05ef.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c05ef.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c05ef.LIZLLL) && Intrinsics.areEqual(this.LJ, c05ef.LJ) && Intrinsics.areEqual(this.LJFF, c05ef.LJFF) && Intrinsics.areEqual(this.LJI, c05ef.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Integer num = this.LIZIZ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        CharSequence charSequence = this.LIZJ;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Typeface typeface = this.LJ;
        int iHashCode4 = (iHashCode3 + (typeface == null ? 0 : typeface.hashCode())) * 31;
        Integer num3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Function1<? super View, Unit> function1 = this.LJI;
        return iHashCode5 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarButtonItem(buttonStyle=");
        sb.append(this.LIZ);
        sb.append(", imageRes=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append((Object) this.LIZJ);
        sb.append(", textColor=");
        sb.append(this.LIZLLL);
        sb.append(", textTypeface=");
        sb.append(this.LJ);
        sb.append(", backGroundColor=");
        sb.append(this.LJFF);
        sb.append(", onClick=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C05EF(int i, Integer num, CharSequence charSequence, Integer num2, Typeface typeface, Integer num3, Function1<? super View, Unit> function1) {
        this.LIZ = i;
        this.LIZIZ = num;
        this.LIZJ = charSequence;
        this.LIZLLL = num2;
        this.LJ = typeface;
        this.LJFF = num3;
        this.LJI = function1;
    }

    public /* synthetic */ C05EF(int i, Integer num, CharSequence charSequence, Integer num2, Typeface typeface, Function1 function1, int i2) {
        this((i2 & 1) != 0 ? 1 : i, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : charSequence, (i2 & 8) != 0 ? null : num2, (i2 & 16) != 0 ? null : typeface, (Integer) null, (Function1<? super View, Unit>) ((i2 & 64) == 0 ? function1 : null));
    }
}
