package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0caC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021610caC {
    public final AbstractC1021500ca1 LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MsgReachRequestFinish:%s", this.LIZ);
    }

    public C1021610caC(AbstractC1021500ca1 trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.LIZ = trigger;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1021610caC)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1021610caC) obj).LIZ}, new Object[]{this.LIZ});
    }
}
