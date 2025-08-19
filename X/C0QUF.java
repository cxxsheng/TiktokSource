package X;

import com.bytedance.ilasdk.jni.Face;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.ss.android.ugc.aweme.album.als.search.SearchPageStatus;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QUF, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QUF {
    public final C526060KdN LIZ;
    public final SearchPageStatus LIZIZ;
    public final List<C0QUG> LIZJ;
    public final String LIZLLL;
    public final Map<String, List<MyMediaModel>> LJ;
    public final Pair<MyMediaModel, Face> LJFF;
    public final Boolean LJI;
    public final Pair<MyMediaModel, Boolean> LJII;
    public final Pair<MyMediaModel, MvImageChooseAdapter.ClickFrom> LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Boolean LJIIJ;
    public final Boolean LJIIJJI;
    public final Integer LJIIL;
    public final JediUnitEvent LJIILIIL;
    public final JediUnitEvent LJIILJJIL;
    public final Boolean LJIILL;
    public final C0QUG LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final Boolean LJIJI;
    public final Map<String, C526220Kdd> LJIJJ;
    public final Boolean LJIJJLI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0QUF)) {
            return false;
        }
        C0QUF c0quf = (C0QUF) obj;
        return Intrinsics.areEqual(this.LIZ, c0quf.LIZ) && this.LIZIZ == c0quf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0quf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0quf.LIZLLL) && Intrinsics.areEqual(this.LJ, c0quf.LJ) && Intrinsics.areEqual(this.LJFF, c0quf.LJFF) && Intrinsics.areEqual(this.LJI, c0quf.LJI) && Intrinsics.areEqual(this.LJII, c0quf.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0quf.LJIIIIZZ) && this.LJIIIZ == c0quf.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c0quf.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0quf.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0quf.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0quf.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c0quf.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c0quf.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c0quf.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c0quf.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c0quf.LJIJ) && Intrinsics.areEqual(this.LJIJI, c0quf.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c0quf.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c0quf.LJIJJLI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        List<C0QUG> list = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        Pair<MyMediaModel, Face> pair = this.LJFF;
        int iHashCode3 = (iHashCode2 + (pair == null ? 0 : pair.hashCode())) * 31;
        Boolean bool = this.LJI;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Pair<MyMediaModel, Boolean> pair2 = this.LJII;
        int iHashCode5 = (iHashCode4 + (pair2 == null ? 0 : pair2.hashCode())) * 31;
        Pair<MyMediaModel, MvImageChooseAdapter.ClickFrom> pair3 = this.LJIIIIZZ;
        int iHashCode6 = (((iHashCode5 + (pair3 == null ? 0 : pair3.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        Boolean bool2 = this.LJIIJ;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJIIJJI;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num = this.LJIIL;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        JediUnitEvent jediUnitEvent = this.LJIILIIL;
        int iHashCode10 = (iHashCode9 + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.LJIILJJIL;
        int iHashCode11 = (iHashCode10 + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31;
        Boolean bool4 = this.LJIILL;
        int iHashCode12 = (iHashCode11 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        C0QUG c0qug = this.LJIILLIIL;
        int iHashCode13 = (iHashCode12 + (c0qug == null ? 0 : c0qug.hashCode())) * 31;
        String str = this.LJIIZILJ;
        int iHashCode14 = (iHashCode13 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIJ;
        int iHashCode15 = (iHashCode14 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool5 = this.LJIJI;
        int iHashCode16 = (iHashCode15 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Map<String, C526220Kdd> map = this.LJIJJ;
        int iHashCode17 = (iHashCode16 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool6 = this.LJIJJLI;
        return iHashCode17 + (bool6 != null ? bool6.hashCode() : 0);
    }

    public final String toString() {
        return "AlbumSearchState(allMediaList=" + this.LIZ + ", status=" + this.LIZIZ + ", recData=" + this.LIZJ + ", tagSearchTitle=" + this.LIZLLL + ", allRecData=" + this.LJ + ", coverData=" + this.LJFF + ", showStatus=" + this.LJI + ", selectedMedia=" + this.LJII + ", handleMediaSelected=" + this.LJIIIIZZ + ", fastScrollBarVisible=" + this.LJIIIZ + ", enableMultiple=" + this.LJIIJ + ", adapterClickEnable=" + this.LJIIJJI + ", scrollToTargetPosition=" + this.LJIIL + ", notifyDataChangeEvent=" + this.LJIILIIL + ", notifyRefreshView=" + this.LJIILJJIL + ", bottomTabMixedViewShowEvent=" + this.LJIILL + ", categoryData=" + this.LJIILLIIL + ", curSearchKey=" + this.LJIIZILJ + ", selectedCategoryTag=" + this.LJIJ + ", showStatusNoAnima=" + this.LJIJI + ", categoryTagRecData=" + this.LJIJJ + ", hasClearInput=" + this.LJIJJLI + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0QUF(C526060KdN allMediaList, SearchPageStatus status, List<C0QUG> list, String tagSearchTitle, Map<String, ? extends List<MyMediaModel>> allRecData, Pair<MyMediaModel, ? extends Face> pair, Boolean bool, Pair<MyMediaModel, Boolean> pair2, Pair<MyMediaModel, ? extends MvImageChooseAdapter.ClickFrom> pair3, boolean z, Boolean bool2, Boolean bool3, Integer num, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, Boolean bool4, C0QUG c0qug, String str, String str2, Boolean bool5, Map<String, C526220Kdd> map, Boolean bool6) {
        Intrinsics.checkNotNullParameter(allMediaList, "allMediaList");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(tagSearchTitle, "tagSearchTitle");
        Intrinsics.checkNotNullParameter(allRecData, "allRecData");
        this.LIZ = allMediaList;
        this.LIZIZ = status;
        this.LIZJ = list;
        this.LIZLLL = tagSearchTitle;
        this.LJ = allRecData;
        this.LJFF = pair;
        this.LJI = bool;
        this.LJII = pair2;
        this.LJIIIIZZ = pair3;
        this.LJIIIZ = z;
        this.LJIIJ = bool2;
        this.LJIIJJI = bool3;
        this.LJIIL = num;
        this.LJIILIIL = jediUnitEvent;
        this.LJIILJJIL = jediUnitEvent2;
        this.LJIILL = bool4;
        this.LJIILLIIL = c0qug;
        this.LJIIZILJ = str;
        this.LJIJ = str2;
        this.LJIJI = bool5;
        this.LJIJJ = map;
        this.LJIJJLI = bool6;
    }

    public static C0QUF LIZ(C0QUF c0quf, C526060KdN c526060KdN, SearchPageStatus searchPageStatus, List list, String str, Map map, Pair pair, Boolean bool, Pair pair2, Pair pair3, boolean z, Boolean bool2, Boolean bool3, Integer num, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, Boolean bool4, C0QUG c0qug, String str2, String str3, Boolean bool5, Map map2, Boolean bool6, int i) {
        Boolean bool7 = bool6;
        String str4 = str3;
        Map map3 = map2;
        String str5 = str2;
        C0QUG c0qug2 = c0qug;
        Integer num2 = num;
        Boolean bool8 = bool2;
        Boolean bool9 = bool4;
        Boolean bool10 = bool3;
        boolean z2 = z;
        Pair pair4 = pair3;
        Boolean bool11 = bool;
        JediUnitEvent jediUnitEvent3 = jediUnitEvent2;
        Pair pair5 = pair2;
        Pair pair6 = pair;
        Boolean bool12 = bool5;
        String tagSearchTitle = str;
        JediUnitEvent jediUnitEvent4 = jediUnitEvent;
        Map allRecData = map;
        List list2 = list;
        SearchPageStatus status = searchPageStatus;
        C526060KdN allMediaList = c526060KdN;
        if ((i & 1) != 0) {
            allMediaList = c0quf.LIZ;
        }
        if ((i & 2) != 0) {
            status = c0quf.LIZIZ;
        }
        if ((i & 4) != 0) {
            list2 = c0quf.LIZJ;
        }
        if ((i & 8) != 0) {
            tagSearchTitle = c0quf.LIZLLL;
        }
        if ((i & 16) != 0) {
            allRecData = c0quf.LJ;
        }
        if ((i & 32) != 0) {
            pair6 = c0quf.LJFF;
        }
        if ((i & 64) != 0) {
            bool11 = c0quf.LJI;
        }
        if ((i & 128) != 0) {
            pair5 = c0quf.LJII;
        }
        if ((i & 256) != 0) {
            pair4 = c0quf.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            z2 = c0quf.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            bool8 = c0quf.LJIIJ;
        }
        if ((i & 2048) != 0) {
            bool10 = c0quf.LJIIJJI;
        }
        if ((i & 4096) != 0) {
            num2 = c0quf.LJIIL;
        }
        if ((i & 8192) != 0) {
            jediUnitEvent4 = c0quf.LJIILIIL;
        }
        if ((i & 16384) != 0) {
            jediUnitEvent3 = c0quf.LJIILJJIL;
        }
        if ((32768 & i) != 0) {
            bool9 = c0quf.LJIILL;
        }
        if ((65536 & i) != 0) {
            c0qug2 = c0quf.LJIILLIIL;
        }
        if ((131072 & i) != 0) {
            str5 = c0quf.LJIIZILJ;
        }
        if ((262144 & i) != 0) {
            str4 = c0quf.LJIJ;
        }
        if ((524288 & i) != 0) {
            bool12 = c0quf.LJIJI;
        }
        if ((1048576 & i) != 0) {
            map3 = c0quf.LJIJJ;
        }
        if ((i & 2097152) != 0) {
            bool7 = c0quf.LJIJJLI;
        }
        c0quf.getClass();
        Intrinsics.checkNotNullParameter(allMediaList, "allMediaList");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(tagSearchTitle, "tagSearchTitle");
        Intrinsics.checkNotNullParameter(allRecData, "allRecData");
        Pair pair7 = pair4;
        boolean z3 = z2;
        Boolean bool13 = bool8;
        Boolean bool14 = bool10;
        Integer num3 = num2;
        return new C0QUF(allMediaList, status, list2, tagSearchTitle, allRecData, pair6, bool11, pair5, pair7, z3, bool13, bool14, num3, jediUnitEvent4, jediUnitEvent3, bool9, c0qug2, str5, str4, bool12, map3, bool7);
    }
}
