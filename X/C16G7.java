package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16G7, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16G7 {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public String LIZLLL;
    public final List<C207595165e> LJ;
    public final String LJFF;
    public final Map<String, String> LJI;
    public boolean LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF, this.LJI, Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16G7) {
            return CheckNpe.checkEqual(((C16G7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentData:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C16G7(String rateId, String innerFeedItemId, int i, String rawData, List photoList, String order, Map trackParams) {
        Intrinsics.checkNotNullParameter(rateId, "rateId");
        Intrinsics.checkNotNullParameter(innerFeedItemId, "innerFeedItemId");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        Intrinsics.checkNotNullParameter(photoList, "photoList");
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        this.LIZ = rateId;
        this.LIZIZ = innerFeedItemId;
        this.LIZJ = i;
        this.LIZLLL = rawData;
        this.LJ = photoList;
        this.LJFF = order;
        this.LJI = trackParams;
        this.LJII = false;
    }
}
