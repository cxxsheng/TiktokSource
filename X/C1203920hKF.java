package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hKF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203920hKF {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1203920hKF) {
            return CheckNpe.checkEqual(((C1203920hKF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchMaskParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1203920hKF(String authorId, String duration, String contentType, String feedDuration, String feedTotalPlayDuration, String commentPanelIsOpened) {
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(feedDuration, "feedDuration");
        Intrinsics.checkNotNullParameter(feedTotalPlayDuration, "feedTotalPlayDuration");
        Intrinsics.checkNotNullParameter(commentPanelIsOpened, "commentPanelIsOpened");
        this.LIZ = authorId;
        this.LIZIZ = duration;
        this.LIZJ = contentType;
        this.LIZLLL = feedDuration;
        this.LJ = feedTotalPlayDuration;
        this.LJFF = commentPanelIsOpened;
    }
}
