package X;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bLw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974330bLw {
    public final Context LIZ;
    public final NearbyPageType LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C974330bLw) {
            return CheckNpe.checkEqual(((C974330bLw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Page:%s,%s", LIZ());
    }

    public C974330bLw(Context context, NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        this.LIZ = context;
        this.LIZIZ = nearbyPageType;
    }
}
