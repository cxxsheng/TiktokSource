package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bsv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994780bsv {
    public final String LIZ;
    public final boolean LIZIZ;
    public final NearbyPageType LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final boolean LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C994780bsv) {
            return CheckNpe.checkEqual(((C994780bsv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedCommonDialogUrlParams:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C994780bsv() {
        this("", false, NearbyPageType.TAB_GROUP_BUY, 0, 0, 0, true);
    }

    public C994780bsv(String sessionId, boolean z, NearbyPageType pageType, int i, int i2, int i3, boolean z2) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = sessionId;
        this.LIZIZ = z;
        this.LIZJ = pageType;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = z2;
    }
}
