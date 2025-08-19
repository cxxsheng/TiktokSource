package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MNO, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MNO {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0MNO) {
            return CheckNpe.checkEqual(((C0MNO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatBubbleReqeustSuccessEvent:%s,%s", LIZ());
    }

    public C0MNO(String bubbleId) {
        Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
        this.LIZ = "text_only";
        this.LIZIZ = bubbleId;
    }
}
