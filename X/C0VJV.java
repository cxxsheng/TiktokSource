package X;

import android.view.View;
import androidx.constraintlayout.widget.Guideline;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VJV, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VJV implements C0V3H {
    public final View LIZ;
    public final Integer LIZIZ;
    public final Guideline LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final String LJFF;
    public final Boolean LJI;
    public final Integer LJII;

    public C0VJV() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VJV)) {
            return false;
        }
        C0VJV c0vjv = (C0VJV) obj;
        return Intrinsics.areEqual(this.LIZ, c0vjv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vjv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vjv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0vjv.LIZLLL) && Intrinsics.areEqual(this.LJ, c0vjv.LJ) && Intrinsics.areEqual(this.LJFF, c0vjv.LJFF) && Intrinsics.areEqual(this.LJI, c0vjv.LJI) && Intrinsics.areEqual(this.LJII, c0vjv.LJII);
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (view == null ? 0 : view.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Guideline guideline = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (guideline == null ? 0 : guideline.hashCode())) * 31;
        View view2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (view2 == null ? 0 : view2.hashCode())) * 31;
        View view3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (view3 == null ? 0 : view3.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.LJII;
        return iHashCode7 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountFloatingKeyboardUIState(lowerLimitView=");
        sb.append(this.LIZ);
        sb.append(", lowerLimitViewMargin=");
        sb.append(this.LIZIZ);
        sb.append(", guideline=");
        sb.append(this.LIZJ);
        sb.append(", upperLimitView=");
        sb.append(this.LIZLLL);
        sb.append(", content=");
        sb.append(this.LJ);
        sb.append(", mode=");
        sb.append(this.LJFF);
        sb.append(", keyboardOpen=");
        sb.append(this.LJI);
        sb.append(", upperLimitViewMargin=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0VJV(int i) {
        this(null, 0, null, null, null, null, null, 0);
    }

    public C0VJV(View view, Integer num, Guideline guideline, View view2, View view3, String str, Boolean bool, Integer num2) {
        this.LIZ = view;
        this.LIZIZ = num;
        this.LIZJ = guideline;
        this.LIZLLL = view2;
        this.LJ = view3;
        this.LJFF = str;
        this.LJI = bool;
        this.LJII = num2;
    }

    public static C0VJV LIZ(C0VJV c0vjv, View view, Integer num, Guideline guideline, View view2, View view3, String str, Boolean bool, Integer num2, int i) {
        Integer num3 = num2;
        Boolean bool2 = bool;
        String str2 = str;
        View view4 = view3;
        View view5 = view2;
        Guideline guideline2 = guideline;
        Integer num4 = num;
        View view6 = view;
        if ((i & 1) != 0) {
            view6 = c0vjv.LIZ;
        }
        if ((i & 2) != 0) {
            num4 = c0vjv.LIZIZ;
        }
        if ((i & 4) != 0) {
            guideline2 = c0vjv.LIZJ;
        }
        if ((i & 8) != 0) {
            view5 = c0vjv.LIZLLL;
        }
        if ((i & 16) != 0) {
            view4 = c0vjv.LJ;
        }
        if ((i & 32) != 0) {
            str2 = c0vjv.LJFF;
        }
        if ((i & 64) != 0) {
            bool2 = c0vjv.LJI;
        }
        if ((i & 128) != 0) {
            num3 = c0vjv.LJII;
        }
        c0vjv.getClass();
        return new C0VJV(view6, num4, guideline2, view5, view4, str2, bool2, num3);
    }
}
