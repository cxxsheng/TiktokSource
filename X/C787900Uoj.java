package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uoj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787900Uoj {
    public final NearbyPageType LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyOrGrouponSwitchCityDialogDismissEvent:%s", this.LIZ);
    }

    public C787900Uoj(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C787900Uoj)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C787900Uoj) obj).LIZ}, new Object[]{this.LIZ});
    }
}
