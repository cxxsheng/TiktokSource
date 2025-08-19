package X;

import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QcT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C678380QcT {
    public final String LIZ;
    public final IFlowControlUIEditor LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C678380QcT) {
            return CheckNpe.checkEqual(((C678380QcT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniCustomBottomBarStates:%s,%s", LIZ());
    }

    public C678380QcT(IFlowControlUIEditor customView) {
        Intrinsics.checkNotNullParameter(customView, "customView");
        this.LIZ = "default";
        this.LIZIZ = customView;
    }
}
