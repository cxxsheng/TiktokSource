package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B9B, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B9B {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0B9B) {
            return CheckNpe.checkEqual(((C0B9B) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreviewWidgetContext$PanelEvent:%s,%s", LIZ());
    }

    public C0B9B(String enterFromMerge, String manageEnter) {
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(manageEnter, "manageEnter");
        this.LIZ = enterFromMerge;
        this.LIZIZ = manageEnter;
    }
}
