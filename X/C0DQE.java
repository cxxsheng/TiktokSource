package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DQE, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DQE {
    public final ECUrlModel LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0DQE) {
            return CheckNpe.checkEqual(((C0DQE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveConfig:%s,%s", LIZ());
    }

    public C0DQE(ECUrlModel liveHead, String liveTitle) {
        Intrinsics.checkNotNullParameter(liveHead, "liveHead");
        Intrinsics.checkNotNullParameter(liveTitle, "liveTitle");
        this.LIZ = liveHead;
        this.LIZIZ = liveTitle;
    }
}
