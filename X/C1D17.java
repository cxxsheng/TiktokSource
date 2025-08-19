package X;

import com.ss.android.ugc.aweme.familiar.tab.framework.factory.SocialTabStatusViewProxy;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D17, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D17 {
    public final SocialTabStatusViewProxy LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SocialTabStatusData:%s", this.LIZ);
    }

    public C1D17(SocialTabStatusViewProxy proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.LIZ = proxy;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1D17)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1D17) obj).LIZ}, new Object[]{this.LIZ});
    }
}
