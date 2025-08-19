package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MoL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C583820MoL {
    public final View LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final View LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C583820MoL)) {
            return false;
        }
        C583820MoL c583820MoL = (C583820MoL) obj;
        return Intrinsics.areEqual(this.LIZ, c583820MoL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c583820MoL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c583820MoL.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c583820MoL.LIZLLL) && Intrinsics.areEqual(this.LJ, c583820MoL.LJ) && Intrinsics.areEqual(this.LJFF, c583820MoL.LJFF);
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (view == null ? 0 : view.hashCode()) * 31;
        View view2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (view2 == null ? 0 : view2.hashCode())) * 31;
        View view3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (view3 == null ? 0 : view3.hashCode())) * 31;
        View view4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (view4 == null ? 0 : view4.hashCode())) * 31;
        View view5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (view5 == null ? 0 : view5.hashCode())) * 31;
        View view6 = this.LJFF;
        return iHashCode5 + (view6 != null ? view6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrayView(globalView=");
        sb.append(this.LIZ);
        sb.append(", popupView=");
        sb.append(this.LIZIZ);
        sb.append(", topBarView=");
        sb.append(this.LIZJ);
        sb.append(", pendPopupView=");
        sb.append(this.LIZLLL);
        sb.append(", shortBg=");
        sb.append(this.LJ);
        sb.append(", longBg=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C583820MoL() {
        this(null, null, null, null, null, null);
    }

    public C583820MoL(View view, View view2, View view3, View view4, View view5, View view6) {
        this.LIZ = view;
        this.LIZIZ = view2;
        this.LIZJ = view3;
        this.LIZLLL = view4;
        this.LJ = view5;
        this.LJFF = view6;
    }
}
