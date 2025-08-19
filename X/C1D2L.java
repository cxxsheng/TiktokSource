package X;

import android.view.View;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D2L, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D2L {
    public String LIZ;
    public int LIZIZ;
    public int LIZJ;
    public Integer LIZLLL;
    public final Function1<? super Integer, ? extends C1D2W> LJ;
    public TextView.OnEditorActionListener LJFF;
    public final View.OnFocusChangeListener LJI;
    public final Function0<Unit> LJII;
    public Function0<Unit> LJIIIIZZ;

    public C1D2L() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1D2L)) {
            return false;
        }
        C1D2L c1d2l = (C1D2L) obj;
        return Intrinsics.areEqual(this.LIZ, c1d2l.LIZ) && this.LIZIZ == c1d2l.LIZIZ && this.LIZJ == c1d2l.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1d2l.LIZLLL) && Intrinsics.areEqual(this.LJ, c1d2l.LJ) && Intrinsics.areEqual(this.LJFF, c1d2l.LJFF) && Intrinsics.areEqual(this.LJI, c1d2l.LJI) && Intrinsics.areEqual(this.LJII, c1d2l.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1d2l.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        Integer num = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Function1<? super Integer, ? extends C1D2W> function1 = this.LJ;
        int iHashCode3 = (iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        TextView.OnEditorActionListener onEditorActionListener = this.LJFF;
        int iHashCode4 = (iHashCode3 + (onEditorActionListener == null ? 0 : onEditorActionListener.hashCode())) * 31;
        View.OnFocusChangeListener onFocusChangeListener = this.LJI;
        return ((((iHashCode4 + (onFocusChangeListener != null ? onFocusChangeListener.hashCode() : 0)) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoteBubbleInputConfig(inputHint=");
        sb.append(this.LIZ);
        sb.append(", hintColor=");
        sb.append(this.LIZIZ);
        sb.append(", maxCount=");
        sb.append(this.LIZJ);
        sb.append(", cursorDrawable=");
        sb.append(this.LIZLLL);
        sb.append(", filterCreator=");
        sb.append(this.LJ);
        sb.append(", onEditorActionListener=");
        sb.append(this.LJFF);
        sb.append(", onFocusChangeListener=");
        sb.append(this.LJI);
        sb.append(", onKeyBoardShowListener=");
        sb.append(this.LJII);
        sb.append(", onKeyBoardHideListener=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1D2L(Object obj) {
        AFLambdaS346S0000000_48 onKeyBoardShowListener = AFLambdaS346S0000000_48.get$arr$(424);
        AFLambdaS346S0000000_48 onKeyBoardHideListener = AFLambdaS346S0000000_48.get$arr$(425);
        Intrinsics.checkNotNullParameter(onKeyBoardShowListener, "onKeyBoardShowListener");
        Intrinsics.checkNotNullParameter(onKeyBoardHideListener, "onKeyBoardHideListener");
        this.LIZ = "";
        this.LIZIZ = 0;
        this.LIZJ = -1;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = onKeyBoardShowListener;
        this.LJIIIIZZ = onKeyBoardHideListener;
    }
}
