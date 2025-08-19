package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11sl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19682011sl implements DetailPageViewItemProps {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final GameImageBundler LIZLLL;
    public final C2029307qS LJ;
    public final C19684211t7 LJFF;
    public final C19678111s8 LJI;
    public final C19681811sj LJII;
    public final C963650b4i LJIIIIZZ;
    public final C19682811st LJIIIZ;
    public final C19682711ss LJIIJ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19682011sl)) {
            return false;
        }
        C19682011sl c19682011sl = (C19682011sl) obj;
        return Intrinsics.areEqual(this.LIZ, c19682011sl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19682011sl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19682011sl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19682011sl.LIZLLL) && Intrinsics.areEqual(this.LJ, c19682011sl.LJ) && Intrinsics.areEqual(this.LJFF, c19682011sl.LJFF) && Intrinsics.areEqual(this.LJI, c19682011sl.LJI) && Intrinsics.areEqual(this.LJII, c19682011sl.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19682011sl.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19682011sl.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19682011sl.LJIIJ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 57;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        GameImageBundler gameImageBundler = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (gameImageBundler == null ? 0 : gameImageBundler.hashCode())) * 31;
        C2029307qS c2029307qS = this.LJ;
        int iHashCode5 = (iHashCode4 + (c2029307qS == null ? 0 : c2029307qS.hashCode())) * 31;
        C19684211t7 c19684211t7 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c19684211t7 == null ? 0 : c19684211t7.hashCode())) * 31;
        C19678111s8 c19678111s8 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c19678111s8 == null ? 0 : c19678111s8.hashCode())) * 31;
        C19681811sj c19681811sj = this.LJII;
        int iHashCode8 = (iHashCode7 + (c19681811sj == null ? 0 : c19681811sj.hashCode())) * 31;
        C963650b4i c963650b4i = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c963650b4i == null ? 0 : c963650b4i.hashCode())) * 31;
        C19682811st c19682811st = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (c19682811st == null ? 0 : c19682811st.hashCode())) * 31;
        C19682711ss c19682711ss = this.LJIIJ;
        return iHashCode10 + (c19682711ss != null ? c19682711ss.hashCode() : 0);
    }

    public final String toString() {
        return "AudienceGameDetailInfoV6Props(ID=" + this.LIZ + ", gameId=" + this.LIZIZ + ", name=" + this.LIZJ + ", iconBundler=" + this.LIZLLL + ", tags=" + this.LJ + ", commentInfo=" + this.LJFF + ", gameStatus=" + this.LJI + ", fiveElement=" + this.LJII + ", descriptions=" + this.LJIIIIZZ + ", videoRankListEntrance=" + this.LJIIIZ + ", gameRankEntranceInfo=" + this.LJIIJ + ')';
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

    public C19682011sl(String ID, String str, String str2, GameImageBundler gameImageBundler, C2029307qS c2029307qS, C19684211t7 c19684211t7, C19678111s8 c19678111s8, C19681811sj c19681811sj, C963650b4i c963650b4i, C19682811st c19682811st, C19682711ss c19682711ss) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = gameImageBundler;
        this.LJ = c2029307qS;
        this.LJFF = c19684211t7;
        this.LJI = c19678111s8;
        this.LJII = c19681811sj;
        this.LJIIIIZZ = c963650b4i;
        this.LJIIIZ = c19682811st;
        this.LJIIJ = c19682711ss;
    }
}
