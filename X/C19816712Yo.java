package X;

import O.O;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Yo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19816712Yo {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final int LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final int LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19816712Yo)) {
            return false;
        }
        C19816712Yo c19816712Yo = (C19816712Yo) obj;
        return this.LIZ == c19816712Yo.LIZ && this.LIZIZ == c19816712Yo.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19816712Yo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19816712Yo.LIZLLL) && this.LJ == c19816712Yo.LJ && Intrinsics.areEqual(this.LJFF, c19816712Yo.LJFF) && this.LJI == c19816712Yo.LJI && Intrinsics.areEqual(this.LJII, c19816712Yo.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19816712Yo.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19816712Yo.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19816712Yo.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31) + this.LJI) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31;
        String str = this.LJIIJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return O.C("UpdateDialogConfig(style=", Integer.valueOf(this.LIZ), ", pauseVideoOnShow=", Boolean.valueOf(this.LIZIZ), ", title=", this.LIZJ, ", detailMessage=", this.LIZLLL, ", detailAlignment=", Integer.valueOf(this.LJ), ", downLoadedDetailMessage=", this.LJFF, ", downLoadedDetailAlignment=", Integer.valueOf(this.LJI), ", confirmBtnTitle=", this.LJII, ", downloadedConfirmBtnTitle=", this.LJIIIIZZ, ", cancelBtnTile=", this.LJIIIZ, ", imageUrl=", this.LJIIJ, ')');
    }

    public C19816712Yo(int i, boolean z, String title, String detailMessage, int i2, String downLoadedDetailMessage, int i3, String confirmBtnTitle, String downloadedConfirmBtnTitle, String cancelBtnTile, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
        Intrinsics.checkNotNullParameter(downLoadedDetailMessage, "downLoadedDetailMessage");
        Intrinsics.checkNotNullParameter(confirmBtnTitle, "confirmBtnTitle");
        Intrinsics.checkNotNullParameter(downloadedConfirmBtnTitle, "downloadedConfirmBtnTitle");
        Intrinsics.checkNotNullParameter(cancelBtnTile, "cancelBtnTile");
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = title;
        this.LIZLLL = detailMessage;
        this.LJ = i2;
        this.LJFF = downLoadedDetailMessage;
        this.LJI = i3;
        this.LJII = confirmBtnTitle;
        this.LJIIIIZZ = downloadedConfirmBtnTitle;
        this.LJIIIZ = cancelBtnTile;
        this.LJIIJ = str;
    }
}
