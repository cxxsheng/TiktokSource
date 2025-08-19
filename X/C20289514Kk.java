package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.comment.iconstyle.IconCommentOrientation;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Kk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20289514Kk {
    public final IconCommentOrientation LIZ;
    public final Function1<QModel, Boolean> LIZIZ;
    public final Function1<QModel, Boolean> LIZJ;
    public final Function2<QModel, Context, Drawable> LIZLLL;
    public final Function2<QModel, Long, String> LJ;
    public final Function1<QModel, DuxTextView.TextSpec> LJFF;
    public final Function4<QModel, ConstraintLayout, DuxImageView, DuxTextView, Unit> LJI;
    public final Integer LJII;
    public final Function2<QModel, Boolean, Unit> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20289514Kk)) {
            return false;
        }
        C20289514Kk c20289514Kk = (C20289514Kk) obj;
        return this.LIZ == c20289514Kk.LIZ && Intrinsics.areEqual(this.LIZIZ, c20289514Kk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20289514Kk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20289514Kk.LIZLLL) && Intrinsics.areEqual(this.LJ, c20289514Kk.LJ) && Intrinsics.areEqual(this.LJFF, c20289514Kk.LJFF) && Intrinsics.areEqual(this.LJI, c20289514Kk.LJI) && Intrinsics.areEqual(this.LJII, c20289514Kk.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20289514Kk.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Function1<QModel, Boolean> function1 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<QModel, Boolean> function12 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function2<QModel, Context, Drawable> function2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function2<QModel, Long, String> function22 = this.LJ;
        int iHashCode5 = (iHashCode4 + (function22 == null ? 0 : function22.hashCode())) * 31;
        Function1<QModel, DuxTextView.TextSpec> function13 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (function13 == null ? 0 : function13.hashCode())) * 31;
        Function4<QModel, ConstraintLayout, DuxImageView, DuxTextView, Unit> function4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (function4 == null ? 0 : function4.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Function2<QModel, Boolean, Unit> function23 = this.LJIIIIZZ;
        return iHashCode8 + (function23 != null ? function23.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconCommentConfig(orientation=");
        sb.append(this.LIZ);
        sb.append(", needHideCommentCount=");
        sb.append(this.LIZIZ);
        sb.append(", disableTouchScale=");
        sb.append(this.LIZJ);
        sb.append(", commentDrawable=");
        sb.append(this.LIZLLL);
        sb.append(", commentCountText=");
        sb.append(this.LJ);
        sb.append(", textSize=");
        sb.append(this.LJFF);
        sb.append(", uiAdvance=");
        sb.append(this.LJI);
        sb.append(", customLayoutId=");
        sb.append(this.LJII);
        sb.append(", commentPanelShowState=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20289514Kk(IconCommentOrientation orientation, Function2 function2, Function2 function22, Function1 function1, Function4 function4, Integer num, Function2 function23) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        this.LIZ = orientation;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = function2;
        this.LJ = function22;
        this.LJFF = function1;
        this.LJI = function4;
        this.LJII = num;
        this.LJIIIIZZ = function23;
    }
}
