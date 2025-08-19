package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bLA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973850bLA {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C973850bLA) {
            return CheckNpe.checkEqual(((C973850bLA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyC2FeedReqParams$FeedTransParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C973850bLA(int i, String feedOriginGidInfo, String fromNearbyTransExtra, String bubbleGuideParam, String commonTransInfo) {
        Intrinsics.checkNotNullParameter(feedOriginGidInfo, "feedOriginGidInfo");
        Intrinsics.checkNotNullParameter(fromNearbyTransExtra, "fromNearbyTransExtra");
        Intrinsics.checkNotNullParameter(bubbleGuideParam, "bubbleGuideParam");
        Intrinsics.checkNotNullParameter(commonTransInfo, "commonTransInfo");
        this.LIZ = i;
        this.LIZIZ = feedOriginGidInfo;
        this.LIZJ = fromNearbyTransExtra;
        this.LIZLLL = bubbleGuideParam;
        this.LJ = commonTransInfo;
    }
}
