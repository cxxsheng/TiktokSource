package X;

import com.bytedance.ies.popviewmanager.Trigger;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ux4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793070Ux4 {
    public final C112J LIZ;
    public final Trigger LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C793070Ux4) {
            return CheckNpe.checkEqual(((C793070Ux4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnCollectPopViewParam:%s,%s", LIZ());
    }

    public C793070Ux4(C112J context, Trigger trigger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.LIZ = context;
        this.LIZIZ = trigger;
    }
}
