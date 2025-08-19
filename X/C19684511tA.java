package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11tA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19684511tA implements DetailPageViewItemProps {
    public final String LIZ;
    public final int LIZIZ;
    public final Float LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final GameImageBundler LJFF;
    public final List<String> LJI;
    public final Boolean LJII;
    public final Boolean LJIIIIZZ;
    public final C19684211t7 LJIIIZ;
    public final Boolean LJIIJ;
    public final String LJIIJJI;
    public final List<C19684911tE> LJIIL;
    public final C19681011sb LJIILIIL;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19684511tA)) {
            return false;
        }
        C19684511tA c19684511tA = (C19684511tA) obj;
        return Intrinsics.areEqual(this.LIZ, c19684511tA.LIZ) && this.LIZIZ == c19684511tA.LIZIZ && Intrinsics.areEqual((Object) this.LIZJ, (Object) c19684511tA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19684511tA.LIZLLL) && Intrinsics.areEqual(this.LJ, c19684511tA.LJ) && Intrinsics.areEqual(this.LJFF, c19684511tA.LJFF) && Intrinsics.areEqual(this.LJI, c19684511tA.LJI) && Intrinsics.areEqual(this.LJII, c19684511tA.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19684511tA.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19684511tA.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19684511tA.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c19684511tA.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c19684511tA.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c19684511tA.LJIILIIL);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 34;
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
        C19684211t7 c19684211t7 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (c19684211t7 == null ? 0 : c19684211t7.hashCode())) * 31;
        Boolean bool3 = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str3 = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<C19684911tE> list2 = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (list2 == null ? 0 : list2.hashCode())) * 31;
        C19681011sb c19681011sb = this.LJIILIIL;
        return iHashCode12 + (c19681011sb != null ? c19681011sb.hashCode() : 0);
    }

    public final String toString() {
        return "AudienceGameDetailInfoV3Props(ID=" + this.LIZ + ", style=" + this.LIZIZ + ", dialogSlideOffset=" + this.LIZJ + ", name=" + this.LIZLLL + ", icon=" + this.LJ + ", iconBundler=" + this.LJFF + ", tags=" + this.LJI + ", showCommentSummary=" + this.LJII + ", showSafeTag=" + this.LJIIIIZZ + ", commentInfo=" + this.LJIIIZ + ", hasMiniGame=" + this.LJIIJ + ", shortAdditionalDesc=" + this.LJIIJJI + ", noticeList=" + this.LJIIL + ", officialAccountInfo=" + this.LJIILIIL + ')';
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

    public C19684511tA(String ID, int i, Float f, String str, String str2, GameImageBundler gameImageBundler, List<String> list, Boolean bool, Boolean bool2, C19684211t7 c19684211t7, Boolean bool3, String str3, List<C19684911tE> list2, C19681011sb c19681011sb) {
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
        this.LJIIIZ = c19684211t7;
        this.LJIIJ = bool3;
        this.LJIIJJI = str3;
        this.LJIIL = list2;
        this.LJIILIIL = c19681011sb;
    }
}
