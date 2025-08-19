package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Yq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19816912Yq {
    public static final /* synthetic */ int LJIIL = 0;
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Drawable LJI;
    public final Runnable LJII;
    public final Runnable LJIIIIZZ;
    public final Runnable LJIIIZ;
    public final Runnable LJIIJ;
    public final Runnable LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19816912Yq)) {
            return false;
        }
        C19816912Yq c19816912Yq = (C19816912Yq) obj;
        return Intrinsics.areEqual(this.LIZ, c19816912Yq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19816912Yq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19816912Yq.LIZJ) && this.LIZLLL == c19816912Yq.LIZLLL && Intrinsics.areEqual(this.LJ, c19816912Yq.LJ) && Intrinsics.areEqual(this.LJFF, c19816912Yq.LJFF) && Intrinsics.areEqual(this.LJI, c19816912Yq.LJI) && Intrinsics.areEqual(this.LJII, c19816912Yq.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19816912Yq.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19816912Yq.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19816912Yq.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c19816912Yq.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        Runnable runnable = this.LJII;
        int iHashCode2 = (iHashCode + (runnable == null ? 0 : runnable.hashCode())) * 31;
        Runnable runnable2 = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (runnable2 == null ? 0 : runnable2.hashCode())) * 31;
        Runnable runnable3 = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (runnable3 == null ? 0 : runnable3.hashCode())) * 31;
        Runnable runnable4 = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (runnable4 == null ? 0 : runnable4.hashCode())) * 31;
        Runnable runnable5 = this.LJIIJJI;
        return iHashCode5 + (runnable5 != null ? runnable5.hashCode() : 0);
    }

    public final String toString() {
        return "UpdateDialogUIConfig(context=" + this.LIZ + ", title=" + this.LIZIZ + ", detailMessage=" + this.LIZJ + ", detailAlignment=" + this.LIZLLL + ", confirmBtnTitle=" + this.LJ + ", cancelBtnTile=" + this.LJFF + ", drawable=" + this.LJI + ", showListener=" + this.LJII + ", dismissListener=" + this.LJIIIIZZ + ", positiveClickListener=" + this.LJIIIZ + ", negativeClickListener=" + this.LJIIJ + ", closeClickListener=" + this.LJIIJJI + ')';
    }

    public C19816912Yq(Context context, String title, String detailMessage, int i, String confirmBtnTitle, String cancelBtnTile, Drawable drawable, C12FQ c12fq, C12FR c12fr, C12GQ c12gq, C12FM c12fm, C12FH c12fh) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
        Intrinsics.checkNotNullParameter(confirmBtnTitle, "confirmBtnTitle");
        Intrinsics.checkNotNullParameter(cancelBtnTile, "cancelBtnTile");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.LIZ = context;
        this.LIZIZ = title;
        this.LIZJ = detailMessage;
        this.LIZLLL = i;
        this.LJ = confirmBtnTitle;
        this.LJFF = cancelBtnTile;
        this.LJI = drawable;
        this.LJII = c12fq;
        this.LJIIIIZZ = c12fr;
        this.LJIIIZ = c12gq;
        this.LJIIJ = c12fm;
        this.LJIIJJI = c12fh;
    }
}
