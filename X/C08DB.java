package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08DB, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08DB {
    public final NearbyPageType LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyFMPFinishedEvent:%s", this.LIZ);
    }

    public C08DB(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C08DB)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C08DB) obj).LIZ}, new Object[]{this.LIZ});
    }
}
