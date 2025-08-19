package X;

import com.bytedance.android.live.browser.jsbridge.event.RoomBannerBarEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s0t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614760s0t extends AbstractC1614710s0o {
    public final RoomBannerBarEvent LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActivityBannerViewState$BannerNameBarEventViewState:%s", this.LIZ);
    }

    public C1614760s0t(RoomBannerBarEvent roomBannerBarEvent) {
        Intrinsics.checkNotNullParameter(roomBannerBarEvent, "roomBannerBarEvent");
        this.LIZ = roomBannerBarEvent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1614760s0t)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1614760s0t) obj).LIZ}, new Object[]{this.LIZ});
    }
}
