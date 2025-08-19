package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Fe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20021113Fe {
    public final String LIZ;
    public final String LIZIZ;
    public final Aweme LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20021113Fe) {
            return CheckNpe.checkEqual(((C20021113Fe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContextTargetAwemeManager$ObservableAweme:%s,%s,%s", LIZ());
    }

    public C20021113Fe(Aweme contextTargetAd, String awemeId, String groupId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(contextTargetAd, "contextTargetAd");
        this.LIZ = awemeId;
        this.LIZIZ = groupId;
        this.LIZJ = contextTargetAd;
    }
}
