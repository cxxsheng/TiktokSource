package X;

import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TEm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747690TEm {
    public final int LIZ;
    public final List<User> LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final List<User> LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final int LJIIIZ;
    public final boolean LJIIJ;
    public final List<String> LJIIJJI;
    public final boolean LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C747690TEm)) {
            return false;
        }
        C747690TEm c747690TEm = (C747690TEm) obj;
        return this.LIZ == c747690TEm.LIZ && Intrinsics.areEqual(this.LIZIZ, c747690TEm.LIZIZ) && this.LIZJ == c747690TEm.LIZJ && Intrinsics.areEqual(this.LIZLLL, c747690TEm.LIZLLL) && this.LJ == c747690TEm.LJ && this.LJFF == c747690TEm.LJFF && Intrinsics.areEqual(this.LJI, c747690TEm.LJI) && this.LJII == c747690TEm.LJII && this.LJIIIIZZ == c747690TEm.LJIIIIZZ && this.LJIIIZ == c747690TEm.LJIIIZ && this.LJIIJ == c747690TEm.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c747690TEm.LJIIJJI) && this.LJIIL == c747690TEm.LJIIL;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<User> list = this.LIZIZ;
        int iHashCode = (((((((((i + (list == null ? 0 : list.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        List<User> list2 = this.LJI;
        int iHashCode2 = (((((((((iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + this.LJIIIZ) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        List<String> list3 = this.LJIIJJI;
        return ((iHashCode2 + (list3 != null ? list3.hashCode() : 0)) * 31) + (this.LJIIL ? 1231 : 1237);
    }

    public final String toString() {
        return "PublishPermissionDialogResult(permission=" + this.LIZ + ", excludeUserList=" + this.LIZIZ + ", allowRecommend=" + this.LIZJ + ", exitMethod=" + this.LIZLLL + ", fromPermission=" + this.LJ + ", nearbyPublishMode=" + this.LJFF + ", partSeeUserList=" + this.LJI + ", useNewUserSelectPanel=" + this.LJII + ", needUpdateCloseFriendsPermission=" + this.LJIIIIZZ + ", xgPermission=" + this.LJIIIZ + ", isNewStory=" + this.LJIIJ + ", dontShareUserList=" + this.LJIIJJI + ", needUpdateDontSharePermission=" + this.LJIIL + ')';
    }

    public /* synthetic */ C747690TEm(int i, List list, String str, int i2, int i3, List list2, boolean z, boolean z2, List list3, boolean z3, int i4) {
        this(i, list, 0, str, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? 1 : i3, (i4 & 64) != 0 ? null : list2, (i4 & 128) != 0 ? false : z, (i4 & 256) != 0 ? false : z2, 0, false, (i4 & 2048) == 0 ? list3 : null, (i4 & 4096) != 0 ? false : z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C747690TEm(int i, List<? extends User> list, int i2, String exitMethod, int i3, int i4, List<? extends User> list2, boolean z, boolean z2, int i5, boolean z3, List<String> list3, boolean z4) {
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = i2;
        this.LIZLLL = exitMethod;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = list2;
        this.LJII = z;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = i5;
        this.LJIIJ = z3;
        this.LJIIJJI = list3;
        this.LJIIL = z4;
    }
}
