package X;

import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325280kTz {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final FollowShotDetailParam LJIIJJI;
    public final String LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1325280kTz)) {
            return false;
        }
        C1325280kTz c1325280kTz = (C1325280kTz) obj;
        return this.LIZ == c1325280kTz.LIZ && Intrinsics.areEqual(this.LIZIZ, c1325280kTz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1325280kTz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1325280kTz.LIZLLL) && Intrinsics.areEqual(this.LJ, c1325280kTz.LJ) && Intrinsics.areEqual(this.LJFF, c1325280kTz.LJFF) && Intrinsics.areEqual(this.LJI, c1325280kTz.LJI) && Intrinsics.areEqual(this.LJII, c1325280kTz.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1325280kTz.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1325280kTz.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1325280kTz.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1325280kTz.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1325280kTz.LJIIL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
        String str = this.LJIIIIZZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIZ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        FollowShotDetailParam followShotDetailParam = this.LJIIJJI;
        int iHashCode5 = (iHashCode4 + (followShotDetailParam == null ? 0 : followShotDetailParam.hashCode())) * 31;
        String str4 = this.LJIIL;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return "VideoCutDetailPageActivityV2Param(templateId=" + this.LIZ + ", awemeId=" + this.LIZIZ + ", topicId=" + this.LIZJ + ", enterFrom=" + this.LIZLLL + ", activityMobJson=" + this.LJ + ", diversionEnterFrom=" + this.LJFF + ", fromEntrance=" + this.LJI + ", awemeAuthorId=" + this.LJII + ", downloadUrl=" + this.LJIIIIZZ + ", serverJumpSchema=" + this.LJIIIZ + ", lvLogExtra=" + this.LJIIJ + ", followShotDetailParam=" + this.LJIIJJI + ", outerAnchorInfoLogExtra=" + this.LJIIL + ')';
    }

    public C1325280kTz(long j, String awemeId, String topicId, String enterFrom, String activityMobJson, String diversionEnterFrom, String fromEntrance, String awemeAuthorId, String str, String str2, String str3, FollowShotDetailParam followShotDetailParam, String str4) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(topicId, "topicId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(activityMobJson, "activityMobJson");
        Intrinsics.checkNotNullParameter(diversionEnterFrom, "diversionEnterFrom");
        Intrinsics.checkNotNullParameter(fromEntrance, "fromEntrance");
        Intrinsics.checkNotNullParameter(awemeAuthorId, "awemeAuthorId");
        this.LIZ = j;
        this.LIZIZ = awemeId;
        this.LIZJ = topicId;
        this.LIZLLL = enterFrom;
        this.LJ = activityMobJson;
        this.LJFF = diversionEnterFrom;
        this.LJI = fromEntrance;
        this.LJII = awemeAuthorId;
        this.LJIIIIZZ = str;
        this.LJIIIZ = str2;
        this.LJIIJ = str3;
        this.LJIIJJI = followShotDetailParam;
        this.LJIIL = str4;
    }
}
