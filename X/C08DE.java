package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08DE, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08DE {
    public final NearbyPageType LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LeaveGrouponTabEvent:%s", this.LIZ);
    }

    public C08DE(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C08DE)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C08DE) obj).LIZ}, new Object[]{this.LIZ});
    }
}
