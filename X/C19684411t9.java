package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11t9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19684411t9 implements DetailPageViewItemProps {
    public final String LIZ;
    public final int LIZIZ;
    public final Float LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final GameImageBundler LJFF;
    public final List<String> LJI;
    public final Boolean LJII;
    public final Boolean LJIIIIZZ;
    public final C19684311t8 LJIIIZ;
    public final Boolean LJIIJ;
    public final String LJIIJJI;
    public final C19684911tE LJIIL;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19684411t9)) {
            return false;
        }
        C19684411t9 c19684411t9 = (C19684411t9) obj;
        return Intrinsics.areEqual(this.LIZ, c19684411t9.LIZ) && this.LIZIZ == c19684411t9.LIZIZ && Intrinsics.areEqual((Object) this.LIZJ, (Object) c19684411t9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19684411t9.LIZLLL) && Intrinsics.areEqual(this.LJ, c19684411t9.LJ) && Intrinsics.areEqual(this.LJFF, c19684411t9.LJFF) && Intrinsics.areEqual(this.LJI, c19684411t9.LJI) && Intrinsics.areEqual(this.LJII, c19684411t9.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19684411t9.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19684411t9.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19684411t9.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c19684411t9.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c19684411t9.LJIIL);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 5;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        Float f = this.LIZJ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        GameImageBundler gameImageBundler = this.LJFF;
        int iHashCode5 = (iHashCode4 + (gameImageBundler == null ? 0 : gameImageBundler.hashCode())) * 31;
        List<String> list = this.LJI;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.LJII;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        C19684311t8 c19684311t8 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (c19684311t8 == null ? 0 : c19684311t8.hashCode())) * 31;
        Boolean bool3 = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str3 = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C19684911tE c19684911tE = this.LJIIL;
        return iHashCode11 + (c19684911tE != null ? c19684911tE.hashCode() : 0);
    }

    public final String toString() {
        return "AudienceGameDetailInfoProps(ID=" + this.LIZ + ", style=" + this.LIZIZ + ", dialogSlideOffset=" + this.LIZJ + ", name=" + this.LIZLLL + ", icon=" + this.LJ + ", iconBundler=" + this.LJFF + ", tags=" + this.LJI + ", showCommentSummary=" + this.LJII + ", showSafeTag=" + this.LJIIIIZZ + ", commentInfo=" + this.LJIIIZ + ", hasMiniGame=" + this.LJIIJ + ", shortAdditionalDesc=" + this.LJIIJJI + ", notice=" + this.LJIIL + ')';
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC19673111rK
    public final boolean LIZIZ(InterfaceC19673111rK item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, this);
    }

    public static C19684411t9 LIZJ(C19684411t9 c19684411t9, int i, Float f, int i2) {
        String ID;
        String str;
        String str2;
        GameImageBundler gameImageBundler;
        List<String> list;
        Boolean bool;
        Boolean bool2;
        C19684311t8 c19684311t8;
        Boolean bool3;
        String str3;
        Float f2 = f;
        int i3 = i;
        C19684911tE c19684911tE = null;
        if ((i2 & 1) != 0) {
            ID = c19684411t9.LIZ;
        } else {
            ID = null;
        }
        if ((i2 & 2) != 0) {
            i3 = c19684411t9.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            f2 = c19684411t9.LIZJ;
        }
        if ((i2 & 8) != 0) {
            str = c19684411t9.LIZLLL;
        } else {
            str = null;
        }
        if ((i2 & 16) != 0) {
            str2 = c19684411t9.LJ;
        } else {
            str2 = null;
        }
        if ((i2 & 32) != 0) {
            gameImageBundler = c19684411t9.LJFF;
        } else {
            gameImageBundler = null;
        }
        if ((i2 & 64) != 0) {
            list = c19684411t9.LJI;
        } else {
            list = null;
        }
        if ((i2 & 128) != 0) {
            bool = c19684411t9.LJII;
        } else {
            bool = null;
        }
        if ((i2 & 256) != 0) {
            bool2 = c19684411t9.LJIIIIZZ;
        } else {
            bool2 = null;
        }
        if ((i2 & 512) != 0) {
            c19684311t8 = c19684411t9.LJIIIZ;
        } else {
            c19684311t8 = null;
        }
        if ((i2 & 1024) != 0) {
            bool3 = c19684411t9.LJIIJ;
        } else {
            bool3 = null;
        }
        if ((i2 & 2048) != 0) {
            str3 = c19684411t9.LJIIJJI;
        } else {
            str3 = null;
        }
        if ((i2 & 4096) != 0) {
            c19684911tE = c19684411t9.LJIIL;
        }
        c19684411t9.getClass();
        Intrinsics.checkNotNullParameter(ID, "ID");
        return new C19684411t9(ID, i3, f2, str, str2, gameImageBundler, list, bool, bool2, c19684311t8, bool3, str3, c19684911tE);
    }

    public C19684411t9(String ID, int i, Float f, String str, String str2, GameImageBundler gameImageBundler, List<String> list, Boolean bool, Boolean bool2, C19684311t8 c19684311t8, Boolean bool3, String str3, C19684911tE c19684911tE) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = gameImageBundler;
        this.LJI = list;
        this.LJII = bool;
        this.LJIIIIZZ = bool2;
        this.LJIIIZ = c19684311t8;
        this.LJIIJ = bool3;
        this.LJIIJJI = str3;
        this.LJIIL = c19684911tE;
    }
}
