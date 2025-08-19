package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M01, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M01 {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0M01) {
            return CheckNpe.checkEqual(((C0M01) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GetAlbumMediaInfoListRequest:%s,%s,%s,%s", LIZ());
    }

    public C0M01(String albumId, String activityId, long j) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        this.LIZ = albumId;
        this.LIZIZ = activityId;
        this.LIZJ = j;
        this.LIZLLL = 10L;
    }
}
