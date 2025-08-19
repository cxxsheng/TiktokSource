package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qf6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680010Qf6 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Pair<Integer, Integer> LIZLLL;
    public final Pair<Integer, Integer> LJ;
    public final boolean LJFF;
    public final Function1<? super View, Unit> LJI;
    public final Function2<? super Context, ? super Function0<Unit>, Unit> LJII;
    public final Function1<? super Boolean, Boolean> LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final Function1<? super C680050QfA, Unit> LJIIJJI;
    public final boolean LJIIL;
    public final Drawable LJIILIIL;

    public C680010Qf6() {
        this(0, 0, false, null, null, null, 0, 16383);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C680010Qf6)) {
            return false;
        }
        C680010Qf6 c680010Qf6 = (C680010Qf6) obj;
        return this.LIZ == c680010Qf6.LIZ && this.LIZIZ == c680010Qf6.LIZIZ && this.LIZJ == c680010Qf6.LIZJ && Intrinsics.areEqual(this.LIZLLL, c680010Qf6.LIZLLL) && Intrinsics.areEqual(this.LJ, c680010Qf6.LJ) && this.LJFF == c680010Qf6.LJFF && Intrinsics.areEqual(this.LJI, c680010Qf6.LJI) && Intrinsics.areEqual(this.LJII, c680010Qf6.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c680010Qf6.LJIIIIZZ) && this.LJIIIZ == c680010Qf6.LJIIIZ && this.LJIIJ == c680010Qf6.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c680010Qf6.LJIIJJI) && this.LJIIL == c680010Qf6.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c680010Qf6.LJIILIIL);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        Pair<Integer, Integer> pair = this.LIZLLL;
        int iHashCode = (i + (pair == null ? 0 : pair.hashCode())) * 31;
        Pair<Integer, Integer> pair2 = this.LJ;
        int iHashCode2 = (((iHashCode + (pair2 == null ? 0 : pair2.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        Function1<? super View, Unit> function1 = this.LJI;
        int iHashCode3 = (iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function2<? super Context, ? super Function0<Unit>, Unit> function2 = this.LJII;
        int iHashCode4 = (iHashCode3 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function1<? super Boolean, Boolean> function12 = this.LJIIIIZZ;
        int iHashCode5 = (((((iHashCode4 + (function12 == null ? 0 : function12.hashCode())) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31;
        Function1<? super C680050QfA, Unit> function13 = this.LJIIJJI;
        int iHashCode6 = (((iHashCode5 + (function13 == null ? 0 : function13.hashCode())) * 31) + (this.LJIIL ? 1231 : 1237)) * 31;
        Drawable drawable = this.LJIILIIL;
        return iHashCode6 + (drawable != null ? drawable.hashCode() : 0);
    }

    public final String toString() {
        return "ReverseCameraConfigure(topMargin=" + this.LIZ + ", rightMargin=" + this.LIZIZ + ", reverseViewWidth=" + this.LIZJ + ", iconSize=" + this.LIZLLL + ", iconBgSize=" + this.LJ + ", usingTextInToolBar=" + this.LJFF + ", onSwitchCamera=" + this.LJI + ", clickTips=" + this.LJII + ", interceptCameraReverse=" + this.LJIIIIZZ + ", cameraIconResId=" + this.LJIIIZ + ", cameraIconBgResId=" + this.LJIIJ + ", viewConfigureBuilder=" + this.LJIIJJI + ", disableSwitchCameraFromOut=" + this.LJIIL + ", cameraIconRawDrawable=" + this.LJIILIIL + ')';
    }

    public C680010Qf6(int i, int i2, boolean z, Function1 function1, Function2 function2, Function1 function12, int i3, int i4) {
        int i5;
        i = (i4 & 1) != 0 ? (int) UIUtils.dip2Px(32.0f) : i;
        i2 = (i4 & 2) != 0 ? (int) UIUtils.dip2Px(10.0f) : i2;
        if ((i4 & 4) != 0) {
            i5 = -2;
        } else {
            i5 = 0;
        }
        z = (i4 & 32) != 0 ? true : z;
        function1 = (i4 & 64) != 0 ? null : function1;
        function2 = (i4 & 128) != 0 ? null : function2;
        function12 = (i4 & 256) != 0 ? null : function12;
        i3 = (i4 & 512) != 0 ? R.drawable.__res_0x7f083297 : i3;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i5;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = z;
        this.LJI = function1;
        this.LJII = function2;
        this.LJIIIIZZ = function12;
        this.LJIIIZ = i3;
        this.LJIIJ = 0;
        this.LJIIJJI = null;
        this.LJIIL = false;
        this.LJIILIIL = null;
    }
}
