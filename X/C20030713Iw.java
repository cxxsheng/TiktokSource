package X;

import com.ss.android.ugc.aweme.xiaoyi.FeatureType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Iw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20030713Iw {
    public final FeatureType LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20030713Iw) {
            return CheckNpe.checkEqual(((C20030713Iw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CardShowParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C20030713Iw(FeatureType featureType, String donationId, String videoId, String authorId, String donationTiming) {
        Intrinsics.checkNotNullParameter(featureType, "featureType");
        Intrinsics.checkNotNullParameter(donationId, "donationId");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(donationTiming, "donationTiming");
        this.LIZ = featureType;
        this.LIZIZ = donationId;
        this.LIZJ = videoId;
        this.LIZLLL = authorId;
        this.LJ = donationTiming;
    }
}
