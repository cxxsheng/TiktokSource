package X;

import com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16x3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20982616x3 {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final InterfaceC20984416xL LJ;
    public final InterfaceC20948216rV LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20982616x3) {
            return CheckNpe.checkEqual(((C20982616x3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StartAutoMatchParams:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20982616x3(int i, String activityType, String source, int i2, IRecommendAutoMatchInfo autoMatchInfo, C20985416xV jsbInvitePkCallback, String gameAppId) {
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(autoMatchInfo, "autoMatchInfo");
        Intrinsics.checkNotNullParameter(jsbInvitePkCallback, "jsbInvitePkCallback");
        Intrinsics.checkNotNullParameter(gameAppId, "gameAppId");
        this.LIZ = i;
        this.LIZIZ = activityType;
        this.LIZJ = source;
        this.LIZLLL = i2;
        this.LJ = autoMatchInfo;
        this.LJFF = jsbInvitePkCallback;
        this.LJI = gameAppId;
    }
}
