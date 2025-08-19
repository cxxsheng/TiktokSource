package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesMaintainAction;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10GE, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10GE {
    public static final /* synthetic */ int LJJIII = 0;
    public C10GH LIZ;
    public String LIZIZ;
    public String LIZJ;
    public List<String> LIZLLL;
    public List<? extends Aweme> LJ;
    public FavoritesFolderInfo LJFF;
    public FavoritesFolderInfo LJI;
    public FavoritesFolderInfo LJII;
    public FavoritesFolderInfo LJIIIIZZ;
    public FavoritesFolderInfo LJIIIZ;
    public boolean LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public boolean LJIILIIL;
    public FavoritesMaintainAction LJIILJJIL;
    public Integer LJIILL;
    public boolean LJIILLIIL;
    public Bundle LJIIZILJ;
    public final List<Object> LJIJ;
    public String LJIJI;
    public boolean LJIJJ;
    public final Boolean LJIJJLI;
    public String LJIL;
    public String LJJ;
    public Boolean LJJI;
    public boolean LJJIFFI;
    public String LJJII;

    public C10GE() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10GE)) {
            return false;
        }
        C10GE c10ge = (C10GE) obj;
        return Intrinsics.areEqual(this.LIZ, c10ge.LIZ) && Intrinsics.areEqual(this.LIZIZ, c10ge.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c10ge.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c10ge.LIZLLL) && Intrinsics.areEqual(this.LJ, c10ge.LJ) && Intrinsics.areEqual(this.LJFF, c10ge.LJFF) && Intrinsics.areEqual(this.LJI, c10ge.LJI) && Intrinsics.areEqual(this.LJII, c10ge.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c10ge.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c10ge.LJIIIZ) && this.LJIIJ == c10ge.LJIIJ && this.LJIIJJI == c10ge.LJIIJJI && this.LJIIL == c10ge.LJIIL && this.LJIILIIL == c10ge.LJIILIIL && this.LJIILJJIL == c10ge.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c10ge.LJIILL) && this.LJIILLIIL == c10ge.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, c10ge.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c10ge.LJIJ) && Intrinsics.areEqual(this.LJIJI, c10ge.LJIJI) && this.LJIJJ == c10ge.LJIJJ && Intrinsics.areEqual(this.LJIJJLI, c10ge.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c10ge.LJIL) && Intrinsics.areEqual(this.LJJ, c10ge.LJJ) && Intrinsics.areEqual(this.LJJI, c10ge.LJJI) && this.LJJIFFI == c10ge.LJJIFFI && Intrinsics.areEqual(this.LJJII, c10ge.LJJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        FavoritesFolderInfo favoritesFolderInfo = this.LJFF;
        int iHashCode2 = (iHashCode + (favoritesFolderInfo == null ? 0 : favoritesFolderInfo.hashCode())) * 31;
        FavoritesFolderInfo favoritesFolderInfo2 = this.LJI;
        int iHashCode3 = (iHashCode2 + (favoritesFolderInfo2 == null ? 0 : favoritesFolderInfo2.hashCode())) * 31;
        FavoritesFolderInfo favoritesFolderInfo3 = this.LJII;
        int iHashCode4 = (iHashCode3 + (favoritesFolderInfo3 == null ? 0 : favoritesFolderInfo3.hashCode())) * 31;
        FavoritesFolderInfo favoritesFolderInfo4 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (favoritesFolderInfo4 == null ? 0 : favoritesFolderInfo4.hashCode())) * 31;
        FavoritesFolderInfo favoritesFolderInfo5 = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (favoritesFolderInfo5 == null ? 0 : favoritesFolderInfo5.hashCode())) * 31;
        int i = this.LJIIJ ? 1231 : 1237;
        long j = this.LJIIJJI;
        int i2 = (((iHashCode6 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJIIL;
        int i3 = (((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31;
        FavoritesMaintainAction favoritesMaintainAction = this.LJIILJJIL;
        int iHashCode7 = (i3 + (favoritesMaintainAction == null ? 0 : favoritesMaintainAction.hashCode())) * 31;
        Integer num = this.LJIILL;
        int iHashCode8 = (((((((((((iHashCode7 + (num == null ? 0 : num.hashCode())) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31) + this.LJIIZILJ.hashCode()) * 31) + this.LJIJ.hashCode()) * 31) + this.LJIJI.hashCode()) * 31) + (this.LJIJJ ? 1231 : 1237)) * 31;
        Boolean bool = this.LJIJJLI;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.LJIL;
        int iHashCode10 = (iHashCode9 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJJ;
        int iHashCode11 = (iHashCode10 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.LJJI;
        return ((((iHashCode11 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + (this.LJJIFFI ? 1231 : 1237)) * 31) + this.LJJII.hashCode();
    }

    public final String toString() {
        return "FavoritesFolderPayload(step=" + this.LIZ + ", enterFrom=" + this.LIZIZ + ", clickFrom=" + this.LIZJ + ", itemIds=" + this.LIZLLL + ", itemList=" + this.LJ + ", currentFolder=" + this.LJFF + ", removeFromFolder=" + this.LJI + ", toFolder=" + this.LJII + ", rookieFolder=" + this.LJIIIIZZ + ", hiddenFolder=" + this.LJIIIZ + ", updateSort=" + this.LJIIJ + ", videoDuration=" + this.LJIIJJI + ", videoProgress=" + this.LJIIL + ", dialogBgMaskEnable=" + this.LJIILIIL + ", maintainAction=" + this.LJIILJJIL + ", videoIndexInFolder=" + this.LJIILL + ", autoOpenCreateDialog=" + this.LJIILLIIL + ", extra=" + this.LJIIZILJ + ", curNodeList=" + this.LJIJ + ", enterMethod=" + this.LJIJI + ", userHasCollects=" + this.LJIJJ + ", guideUserCollectConfirm=" + this.LJIJJLI + ", mobToastType=" + this.LJIL + ", fromTab=" + this.LJJ + ", isRedBg=" + this.LJJI + ", needAutoShowSeeLaterSnackBar=" + this.LJJIFFI + ", goToSeeSnackbarLeftTxt=" + this.LJJII + ')';
    }

    public final void LIZ(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZLLL = list;
    }

    public C10GE(C10GG step) {
        List<String> itemIds = CollectionsKt__CollectionsKt.emptyList();
        List<? extends Aweme> itemList = CollectionsKt__CollectionsKt.emptyList();
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        Boolean bool = Boolean.FALSE;
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(itemIds, "itemIds");
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.LIZ = step;
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = itemIds;
        this.LJ = itemList;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = false;
        this.LJIIJJI = 0L;
        this.LJIIL = 0L;
        this.LJIILIIL = false;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = false;
        this.LJIIZILJ = bundle;
        this.LJIJ = arrayList;
        this.LJIJI = "";
        this.LJIJJ = false;
        this.LJIJJLI = bool;
        this.LJIL = "";
        this.LJJ = "";
        this.LJJI = null;
        this.LJJIFFI = false;
        this.LJJII = "";
    }
}
