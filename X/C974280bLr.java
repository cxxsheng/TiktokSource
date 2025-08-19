package X;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bLr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974280bLr {
    public final Context LIZ;
    public final NearbyPageType LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C974280bLr) {
            return CheckNpe.checkEqual(((C974280bLr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Page:%s,%s", LIZ());
    }

    public C974280bLr(Context context, NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        this.LIZ = context;
        this.LIZIZ = nearbyPageType;
    }
}
