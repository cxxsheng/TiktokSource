package X;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.EditText;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y6z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849180y6z {
    public final ViewGroup LIZ;
    public final EditText LIZIZ;
    public final ViewStub LIZJ;
    public final ViewStub LIZLLL;
    public final Context LJ;
    public final InterfaceC1739370vFs LJFF;
    public final int LJI;
    public final C1849200y71 LJII;
    public final Boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final boolean LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1849180y6z)) {
            return false;
        }
        C1849180y6z c1849180y6z = (C1849180y6z) obj;
        return Intrinsics.areEqual(this.LIZ, c1849180y6z.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1849180y6z.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1849180y6z.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1849180y6z.LIZLLL) && Intrinsics.areEqual(this.LJ, c1849180y6z.LJ) && Intrinsics.areEqual(this.LJFF, c1849180y6z.LJFF) && this.LJI == c1849180y6z.LJI && Intrinsics.areEqual(this.LJII, c1849180y6z.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1849180y6z.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1849180y6z.LJIIIZ) && this.LJIIJ == c1849180y6z.LJIIJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        ViewStub viewStub = this.LIZJ;
        int iHashCode2 = (iHashCode + (viewStub == null ? 0 : viewStub.hashCode())) * 31;
        ViewStub viewStub2 = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (viewStub2 == null ? 0 : viewStub2.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        InterfaceC1739370vFs interfaceC1739370vFs = this.LJFF;
        int iHashCode4 = (((iHashCode3 + (interfaceC1739370vFs == null ? 0 : interfaceC1739370vFs.hashCode())) * 31) + this.LJI) * 31;
        C1849200y71 c1849200y71 = this.LJII;
        int iHashCode5 = (iHashCode4 + (c1849200y71 == null ? 0 : c1849200y71.hashCode())) * 31;
        Boolean bool = this.LJIIIIZZ;
        return ((((iHashCode5 + (bool != null ? bool.hashCode() : 0)) * 31) + this.LJIIIZ.hashCode()) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "EmojiPanelComponentParams(rootView=" + this.LIZ + ", editView=" + this.LIZIZ + ", bigEmojiInputViewStub=" + this.LIZJ + ", bigEmojiCoverViewStub=" + this.LIZLLL + ", realContext=" + this.LJ + ", onEmojiAreaListener=" + this.LJFF + ", paddingBottom=" + this.LJI + ", colorParams=" + this.LJII + ", disableBigEmoji=" + this.LJIIIIZZ + ", enterFrom=" + this.LJIIIZ + ", iconNeedPadding=" + this.LJIIJ + ')';
    }

    public C1849180y6z(ViewGroup rootView, EditText editView, ViewStub viewStub, ViewStub viewStub2, Context realContext, InterfaceC1739370vFs interfaceC1739370vFs, int i, C1849200y71 c1849200y71, Boolean bool, String enterFrom, int i2) {
        viewStub = (i2 & 4) != 0 ? null : viewStub;
        viewStub2 = (i2 & 8) != 0 ? null : viewStub2;
        i = (i2 & 64) != 0 ? 0 : i;
        c1849200y71 = (i2 & 128) != 0 ? null : c1849200y71;
        bool = (i2 & 256) != 0 ? null : bool;
        enterFrom = (i2 & 512) != 0 ? "" : enterFrom;
        boolean z = (i2 & 1024) != 0;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(editView, "editView");
        Intrinsics.checkNotNullParameter(realContext, "realContext");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = rootView;
        this.LIZIZ = editView;
        this.LIZJ = viewStub;
        this.LIZLLL = viewStub2;
        this.LJ = realContext;
        this.LJFF = interfaceC1739370vFs;
        this.LJI = i;
        this.LJII = c1849200y71;
        this.LJIIIIZZ = bool;
        this.LJIIIZ = enterFrom;
        this.LJIIJ = z;
    }
}
