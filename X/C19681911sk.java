package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11sk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19681911sk implements DetailPageViewItemProps {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final GameImageBundler LIZLLL;
    public final List<String> LJ;
    public final C19684211t7 LJFF;
    public final String LJI;
    public final List<String> LJII;
    public final C19678111s8 LJIIIIZZ;
    public final C19682311so LJIIIZ;
    public final List<C963220b41> LJIIJ;
    public final C963810b4y LJIIJJI;
    public final List<C962330b2a> LJIIL;
    public final C19682811st LJIILIIL;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19681911sk)) {
            return false;
        }
        C19681911sk c19681911sk = (C19681911sk) obj;
        return Intrinsics.areEqual(this.LIZ, c19681911sk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19681911sk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19681911sk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19681911sk.LIZLLL) && Intrinsics.areEqual(this.LJ, c19681911sk.LJ) && Intrinsics.areEqual(this.LJFF, c19681911sk.LJFF) && Intrinsics.areEqual(this.LJI, c19681911sk.LJI) && Intrinsics.areEqual(this.LJII, c19681911sk.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19681911sk.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19681911sk.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19681911sk.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c19681911sk.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c19681911sk.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c19681911sk.LJIILIIL);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 56;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        GameImageBundler gameImageBundler = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (gameImageBundler == null ? 0 : gameImageBundler.hashCode())) * 31;
        List<String> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        C19684211t7 c19684211t7 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c19684211t7 == null ? 0 : c19684211t7.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        C19678111s8 c19678111s8 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c19678111s8 == null ? 0 : c19678111s8.hashCode())) * 31;
        C19682311so c19682311so = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (c19682311so == null ? 0 : c19682311so.hashCode())) * 31;
        List<C963220b41> list3 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (list3 == null ? 0 : list3.hashCode())) * 31;
        C963810b4y c963810b4y = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (c963810b4y == null ? 0 : c963810b4y.hashCode())) * 31;
        List<C962330b2a> list4 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (list4 == null ? 0 : list4.hashCode())) * 31;
        C19682811st c19682811st = this.LJIILIIL;
        return iHashCode13 + (c19682811st != null ? c19682811st.hashCode() : 0);
    }

    public final String toString() {
        return "AudienceGameDetailInfoV5Props(ID=" + this.LIZ + ", gameId=" + this.LIZIZ + ", name=" + this.LIZJ + ", iconBundler=" + this.LIZLLL + ", tags=" + this.LJ + ", commentInfo=" + this.LJFF + ", shortAdditionalDesc=" + this.LJI + ", additionalDescList=" + this.LJII + ", gameStatus=" + this.LJIIIIZZ + ", fiveElement=" + this.LJIIIZ + ", pcConfigsInfo=" + this.LJIIJ + ", officialSamePackageTips=" + this.LJIIJJI + ", additionalDescriptionList=" + this.LJIIL + ", videoRankListEntrance=" + this.LJIILIIL + ')';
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

    public C19681911sk(String ID, String str, String str2, GameImageBundler gameImageBundler, List<String> list, C19684211t7 c19684211t7, String str3, List<String> list2, C19678111s8 c19678111s8, C19682311so c19682311so, List<C963220b41> list3, C963810b4y c963810b4y, List<C962330b2a> list4, C19682811st c19682811st) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = gameImageBundler;
        this.LJ = list;
        this.LJFF = c19684211t7;
        this.LJI = str3;
        this.LJII = list2;
        this.LJIIIIZZ = c19678111s8;
        this.LJIIIZ = c19682311so;
        this.LJIIJ = list3;
        this.LJIIJJI = c963810b4y;
        this.LJIIL = list4;
        this.LJIILIIL = c19682811st;
    }
}
