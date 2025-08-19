package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07B3, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07B3 extends AbstractC1128204Mr {
    public final InterfaceC1865507Cg LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MorePanelGuideCommand:%s", this.LIZ);
    }

    public C07B3(InterfaceC1865507Cg bubble) {
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        this.LIZ = bubble;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07B3)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C07B3) obj).LIZ}, new Object[]{this.LIZ});
    }
}
