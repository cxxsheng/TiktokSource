package X;

import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xXE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1827010xXE extends SearchPropMobEvent {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1827010xXE) {
            return CheckNpe.checkEqual(((C1827010xXE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchPropMobEvent$PropSearchRecommendList:%s,%s,%s,%s,%s", LIZ());
    }

    public C1827010xXE(int i, String errorCode, String errorDesc, String duration, int i2) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        Intrinsics.checkNotNullParameter(duration, "duration");
        this.LIZ = i;
        this.LIZIZ = errorCode;
        this.LIZJ = errorDesc;
        this.LIZLLL = duration;
        this.LJ = i2;
    }
}
