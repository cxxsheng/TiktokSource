package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.ILinkedUserInfo;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.177q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210207177q {
    public final IImageModel LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final List<IBattleRivalTag> LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Long LJI;
    public final Boolean LJII;
    public final List<ILinkedUserInfo> LJIIIIZZ;
    public final Boolean LJIIIZ;
    public final Boolean LJIIJ;
    public final Boolean LJIIJJI;
    public final Map<String, Long> LJIIL;
    public final String LJIILIIL;
    public final Boolean LJIILJJIL;
    public final Boolean LJIILL;
    public final Boolean LJIILLIIL;
    public final Runnable LJIIZILJ;
    public final String LJIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C210207177q)) {
            return false;
        }
        C210207177q c210207177q = (C210207177q) obj;
        return Intrinsics.areEqual(this.LIZ, c210207177q.LIZ) && Intrinsics.areEqual(this.LIZIZ, c210207177q.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c210207177q.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c210207177q.LIZLLL) && Intrinsics.areEqual(this.LJ, c210207177q.LJ) && Intrinsics.areEqual(this.LJFF, c210207177q.LJFF) && Intrinsics.areEqual(this.LJI, c210207177q.LJI) && Intrinsics.areEqual(this.LJII, c210207177q.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c210207177q.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c210207177q.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c210207177q.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c210207177q.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c210207177q.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c210207177q.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c210207177q.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c210207177q.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c210207177q.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c210207177q.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c210207177q.LJIJ);
    }

    public final int hashCode() {
        IImageModel iImageModel = this.LIZ;
        int iHashCode = (iImageModel == null ? 0 : iImageModel.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<IBattleRivalTag> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l = this.LJI;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.LJII;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<ILinkedUserInfo> list2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool2 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Map<String, Long> map = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool5 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Runnable runnable = this.LJIIZILJ;
        int iHashCode18 = (iHashCode17 + (runnable == null ? 0 : runnable.hashCode())) * 31;
        String str3 = this.LJIJ;
        return iHashCode18 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "AnchorLinkUserUiState(avatarThumb=" + this.LIZ + ", nickName=" + this.LIZIZ + ", gender=" + this.LIZJ + ", battleRivalTags=" + this.LIZLLL + ", inviteType=" + this.LJ + ", userCount=" + this.LJFF + ", followCount=" + this.LJI + ", pannelOpt=" + this.LJII + ", linkedUserInfos=" + this.LJIIIIZZ + ", roomInVoteMode=" + this.LJIIIZ + ", roomInBreakThrough=" + this.LJIIJ + ", roomInPkMode=" + this.LJIIJJI + ", linkMap=" + this.LJIIL + ", linkText=" + this.LJIILIIL + ", inApplicantList=" + this.LJIILJJIL + ", inInviteeList=" + this.LJIILL + ", fromBanner=" + this.LJIILLIIL + ", inviteOrApplyHandler=" + this.LJIIZILJ + ", roomStatusDesc=" + this.LJIJ + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C210207177q(IImageModel iImageModel, String str, Integer num, List<? extends IBattleRivalTag> list, Integer num2, Integer num3, Long l, Boolean bool, List<? extends ILinkedUserInfo> list2, Boolean bool2, Boolean bool3, Boolean bool4, Map<String, Long> map, String str2, Boolean bool5, Boolean bool6, Boolean bool7, Runnable runnable, String str3) {
        this.LIZ = iImageModel;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = list;
        this.LJ = num2;
        this.LJFF = num3;
        this.LJI = l;
        this.LJII = bool;
        this.LJIIIIZZ = list2;
        this.LJIIIZ = bool2;
        this.LJIIJ = bool3;
        this.LJIIJJI = bool4;
        this.LJIIL = map;
        this.LJIILIIL = str2;
        this.LJIILJJIL = bool5;
        this.LJIILL = bool6;
        this.LJIILLIIL = bool7;
        this.LJIIZILJ = runnable;
        this.LJIJ = str3;
    }
}
