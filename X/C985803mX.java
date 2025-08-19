package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03mX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C985803mX {
    public final Aweme LIZ;
    public final TabRouteConfig LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C985803mX) {
            return CheckNpe.checkEqual(((C985803mX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StoryFlowClickPublishSnackbarEvent:%s,%s", LIZ());
    }

    public C985803mX(Aweme aweme, TabRouteConfig routeConfig) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        this.LIZ = aweme;
        this.LIZIZ = routeConfig;
    }
}
