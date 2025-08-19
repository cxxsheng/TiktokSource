package X;

import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VeK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C806930VeK {
    public String LIZ;
    public CharSequence LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public Function0<Unit> LJ;
    public String LJFF;
    public Integer LJI;
    public Function0<Unit> LJII;
    public final boolean LJIIIIZZ;
    public Function0<Unit> LJIIIZ;
    public Function0<Unit> LJIIJ;
    public Function0<Unit> LJIIJJI;
    public Function0<Unit> LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public Integer LJIILL;
    public Function1<? super C675920QWl, Unit> LJIILLIIL;

    public C806930VeK() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C806930VeK)) {
            return false;
        }
        C806930VeK c806930VeK = (C806930VeK) obj;
        return Intrinsics.areEqual(this.LIZ, c806930VeK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c806930VeK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c806930VeK.LIZJ) && this.LIZLLL == c806930VeK.LIZLLL && Intrinsics.areEqual(this.LJ, c806930VeK.LJ) && Intrinsics.areEqual(this.LJFF, c806930VeK.LJFF) && Intrinsics.areEqual(this.LJI, c806930VeK.LJI) && Intrinsics.areEqual(this.LJII, c806930VeK.LJII) && this.LJIIIIZZ == c806930VeK.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c806930VeK.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c806930VeK.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c806930VeK.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c806930VeK.LJIIL) && this.LJIILIIL == c806930VeK.LJIILIIL && this.LJIILJJIL == c806930VeK.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c806930VeK.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c806930VeK.LJIILLIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CharSequence charSequence = this.LIZIZ;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31;
        Function0<Unit> function0 = this.LJ;
        int iHashCode4 = (iHashCode3 + (function0 == null ? 0 : function0.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJI;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Function0<Unit> function02 = this.LJII;
        int iHashCode7 = (((iHashCode6 + (function02 == null ? 0 : function02.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        Function0<Unit> function03 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (function03 == null ? 0 : function03.hashCode())) * 31;
        Function0<Unit> function04 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (function04 == null ? 0 : function04.hashCode())) * 31;
        Function0<Unit> function05 = this.LJIIJJI;
        int iHashCode10 = (iHashCode9 + (function05 == null ? 0 : function05.hashCode())) * 31;
        Function0<Unit> function06 = this.LJIIL;
        int iHashCode11 = (((((iHashCode10 + (function06 == null ? 0 : function06.hashCode())) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31;
        Integer num2 = this.LJIILL;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Function1<? super C675920QWl, Unit> function1 = this.LJIILLIIL;
        return iHashCode12 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        return "DialogConfig(title=" + this.LIZ + ", desc=" + ((Object) this.LIZIZ) + ", btnText=" + this.LIZJ + ", btnStyle=" + this.LIZLLL + ", btnClickListener=" + this.LJ + ", bottomLinkText=" + this.LJFF + ", bottomLinkColor=" + this.LJI + ", bottomLinkClickListener=" + this.LJII + ", canTouchOutSide=" + this.LJIIIIZZ + ", outSideClickListener=" + this.LJIIIZ + ", dismissListener=" + this.LJIIJ + ", cancelListener=" + this.LJIIJJI + ", closeListener=" + this.LJIIL + ", enableCloseView=" + this.LJIILIIL + ", dismissOnClickButton=" + this.LJIILJJIL + ", descGravity=" + this.LJIILL + ", onContentViewCreate=" + this.LJIILLIIL + ')';
    }

    public C806930VeK(Object obj) {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = R.style.__res_0x7f120379;
        this.LJ = null;
        this.LJFF = "";
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = true;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = true;
        this.LJIILJJIL = true;
        this.LJIILL = null;
        this.LJIILLIIL = null;
    }

    public static void LIZ(C806930VeK c806930VeK, String str, Function0 function0) {
        c806930VeK.LIZJ = str;
        c806930VeK.LIZLLL = R.style.__res_0x7f12047f;
        c806930VeK.LJ = function0;
    }
}
