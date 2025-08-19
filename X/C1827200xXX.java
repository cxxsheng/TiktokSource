package X;

import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xXX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1827200xXX extends SearchPropMobEvent {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF), this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1827200xXX) {
            return CheckNpe.checkEqual(((C1827200xXX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchPropMobEvent$PropSearchSuccess:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1827200xXX(int i, int i2, String errorCode, String errorDesc, String duration, String searchId, String searchMethod) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(searchMethod, "searchMethod");
        this.LIZ = i;
        this.LIZIZ = errorCode;
        this.LIZJ = errorDesc;
        this.LIZLLL = duration;
        this.LJ = searchId;
        this.LJFF = i2;
        this.LJI = searchMethod;
    }
}
