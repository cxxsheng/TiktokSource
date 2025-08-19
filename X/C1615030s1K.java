package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.ActivityTopBannerViewIntent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s1K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615030s1K extends ActivityTopBannerViewIntent {
    public final ActivityTopBannerViewIntent.LifeCycle LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActivityTopBannerViewIntent$JsBannerLifeCycleViewIntent:%s", this.LIZ);
    }

    public C1615030s1K(ActivityTopBannerViewIntent.LifeCycle cycle) {
        Intrinsics.checkNotNullParameter(cycle, "cycle");
        this.LIZ = cycle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1615030s1K)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1615030s1K) obj).LIZ}, new Object[]{this.LIZ});
    }
}
