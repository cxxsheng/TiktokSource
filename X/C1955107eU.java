package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.room.api.report.ReportObject;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07eU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1955107eU {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final ReportConstant$BusinessSource LIZ;
    public final User LIZIZ;
    public final IRoom LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final C076L LJI;
    public final C1955507eY LJII;
    public final boolean LJIIIIZZ;
    public final ReportObject LJIIIZ;
    public final Map<String, String> LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1955107eU)) {
            return false;
        }
        C1955107eU c1955107eU = (C1955107eU) obj;
        return this.LIZ == c1955107eU.LIZ && Intrinsics.areEqual(this.LIZIZ, c1955107eU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1955107eU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1955107eU.LIZLLL) && Intrinsics.areEqual(this.LJ, c1955107eU.LJ) && Intrinsics.areEqual(this.LJFF, c1955107eU.LJFF) && Intrinsics.areEqual(this.LJI, c1955107eU.LJI) && Intrinsics.areEqual(this.LJII, c1955107eU.LJII) && this.LJIIIIZZ == c1955107eU.LJIIIIZZ && this.LJIIIZ == c1955107eU.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1955107eU.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        C076L c076l = this.LJI;
        int iHashCode2 = (iHashCode + (c076l == null ? 0 : c076l.hashCode())) * 31;
        C1955507eY c1955507eY = this.LJII;
        int iHashCode3 = (((iHashCode2 + (c1955507eY == null ? 0 : c1955507eY.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        ReportObject reportObject = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (reportObject == null ? 0 : reportObject.hashCode())) * 31;
        Map<String, String> map = this.LJIIJ;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "ReportParams(businessSource=" + this.LIZ + ", targetUser=" + this.LIZIZ + ", room=" + this.LIZJ + ", fromSource=" + this.LIZLLL + ", reportSource=" + this.LJ + ", reportTypeForLog=" + this.LJFF + ", commentReportModel=" + this.LJI + ", channelLinkReportModel=" + this.LJII + ", targetUserIsAnchor=" + this.LJIIIIZZ + ", reportObject=" + this.LJIIIZ + ", extraParams=" + this.LJIIJ + ')';
    }

    public /* synthetic */ C1955107eU(ReportConstant$BusinessSource reportConstant$BusinessSource, User user, IRoom iRoom, String str, String str2, String str3, C076L c076l, C1955507eY c1955507eY, boolean z) {
        this(reportConstant$BusinessSource, user, iRoom, str, str2, str3, c076l, c1955507eY, z, null, null);
    }

    public C1955107eU(ReportConstant$BusinessSource businessSource, User targetUser, IRoom room, String fromSource, String reportSource, String reportTypeForLog, C076L c076l, C1955507eY c1955507eY, boolean z, ReportObject reportObject, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(businessSource, "businessSource");
        Intrinsics.checkNotNullParameter(targetUser, "targetUser");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(reportSource, "reportSource");
        Intrinsics.checkNotNullParameter(reportTypeForLog, "reportTypeForLog");
        this.LIZ = businessSource;
        this.LIZIZ = targetUser;
        this.LIZJ = room;
        this.LIZLLL = fromSource;
        this.LJ = reportSource;
        this.LJFF = reportTypeForLog;
        this.LJI = c076l;
        this.LJII = c1955507eY;
        this.LJIIIIZZ = z;
        this.LJIIIZ = reportObject;
        this.LJIIJ = map;
    }
}
