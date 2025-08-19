package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F0L, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F0L {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0F0L) {
            return CheckNpe.checkEqual(((C0F0L) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StaggerLiveCardInfo$BottomConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C0F0L() {
        this("", "", "", -1, "");
    }

    public C0F0L(String avatarUrl, String anchorName, String roomDesc, int i, String featureDesc) {
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(anchorName, "anchorName");
        Intrinsics.checkNotNullParameter(roomDesc, "roomDesc");
        Intrinsics.checkNotNullParameter(featureDesc, "featureDesc");
        this.LIZ = avatarUrl;
        this.LIZIZ = anchorName;
        this.LIZJ = roomDesc;
        this.LIZLLL = i;
        this.LJ = featureDesc;
    }
}
