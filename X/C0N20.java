package X;

import android.widget.FrameLayout;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCard;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N20, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N20 {
    public final FrameLayout LIZ;
    public final IECLynxCard LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0N20) {
            return CheckNpe.checkEqual(((C0N20) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LynxPendant:%s,%s", LIZ());
    }

    public C0N20(FrameLayout lynxViewContainer, IECLynxCard lynxCard) {
        Intrinsics.checkNotNullParameter(lynxViewContainer, "lynxViewContainer");
        Intrinsics.checkNotNullParameter(lynxCard, "lynxCard");
        this.LIZ = lynxViewContainer;
        this.LIZIZ = lynxCard;
    }
}
