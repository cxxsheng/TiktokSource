package X;

import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18qd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21452418qd {
    public final List<VideoAd> LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21452418qd) {
            return CheckNpe.checkEqual(((C21452418qd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DrawLoadMoreResult:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C21452418qd(List<? extends VideoAd> adList, boolean z, int i) {
        Intrinsics.checkNotNullParameter(adList, "adList");
        this.LIZ = adList;
        this.LIZIZ = z;
        this.LIZJ = i;
    }
}
