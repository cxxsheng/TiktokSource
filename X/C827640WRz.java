package X;

import com.bytedance.ies.xelement.overlay.LynxOverlayDialog;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WRz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C827640WRz {
    public final String LIZ;
    public final LynxOverlayDialog LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C827640WRz) {
            return CheckNpe.checkEqual(((C827640WRz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LynxOverlayManager$OverlayData:%s,%s", LIZ());
    }

    public C827640WRz(String id, LynxOverlayDialog dialog) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.LIZ = id;
        this.LIZIZ = dialog;
    }
}
