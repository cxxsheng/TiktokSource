package X;

import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.gesture.LPModalGestureDetector;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tWA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1672590tWA extends AbstractC1672610tWC {
    public final LPModalGestureDetector.Area LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LPModalGestureDetector$GestureState$HotAreaActive:%s", this.LIZ);
    }

    public C1672590tWA(LPModalGestureDetector.Area area) {
        Intrinsics.checkNotNullParameter(area, "area");
        this.LIZ = area;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1672590tWA)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1672590tWA) obj).LIZ}, new Object[]{this.LIZ});
    }
}
