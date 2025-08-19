package X;

import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.gesture.LPModalGestureDetector;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tWB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1672600tWB extends AbstractC1672610tWC {
    public final LPModalGestureDetector.SwipeDirection LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LPModalGestureDetector$GestureState$Swiping:%s", this.LIZ);
    }

    public C1672600tWB(LPModalGestureDetector.SwipeDirection direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        this.LIZ = direction;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1672600tWB)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1672600tWB) obj).LIZ}, new Object[]{this.LIZ});
    }
}
