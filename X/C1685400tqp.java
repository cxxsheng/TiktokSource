package X;

import android.view.MotionEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tqp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1685400tqp implements InterfaceC534800KrT {
    public final MotionEvent LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OPlayerSeekbarEvent:%s", this.LIZ);
    }

    public C1685400tqp(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        this.LIZ = motionEvent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1685400tqp)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1685400tqp) obj).LIZ}, new Object[]{this.LIZ});
    }
}
