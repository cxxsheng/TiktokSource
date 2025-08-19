package X;

import com.bytedance.ies.xelement.overlay.ng.LynxOverlayDialogNG;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Q7, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14Q7 {
    public final String LIZ;
    public final LynxOverlayDialogNG LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14Q7) {
            return CheckNpe.checkEqual(((C14Q7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LynxOverlayManagerNG$OverlayData:%s,%s", LIZ());
    }

    public C14Q7(String id, LynxOverlayDialogNG dialogNG) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(dialogNG, "dialogNG");
        this.LIZ = id;
        this.LIZIZ = dialogNG;
    }
}
