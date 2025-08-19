package X;

import android.view.View;
import android.widget.FrameLayout;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06fR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1706206fR {
    public final View LIZ;
    public final FrameLayout LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1706206fR) {
            return CheckNpe.checkEqual(((C1706206fR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReplayInteractionMasterViewUIStateResult:%s,%s", LIZ());
    }

    public C1706206fR(View layoutView, FrameLayout layerMasterView) {
        Intrinsics.checkNotNullParameter(layoutView, "layoutView");
        Intrinsics.checkNotNullParameter(layerMasterView, "layerMasterView");
        this.LIZ = layoutView;
        this.LIZIZ = layerMasterView;
    }
}
