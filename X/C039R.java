package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.039R, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C039R {
    public final Aweme LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("C2DislikeSwipeEvent:%s", this.LIZ);
    }

    public C039R(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C039R)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C039R) obj).LIZ}, new Object[]{this.LIZ});
    }
}
