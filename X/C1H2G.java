package X;

import android.view.MotionEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1H2G, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H2G {
    public MotionEvent LIZ;
    public float LIZIZ;
    public float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1H2G) {
            return CheckNpe.checkEqual(((C1H2G) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreviewGesturePolymerizeDetector$MoveData:%s,%s,%s", LIZ());
    }

    public C1H2G(MotionEvent moveEvent, float f, float f2) {
        Intrinsics.checkNotNullParameter(moveEvent, "moveEvent");
        this.LIZ = moveEvent;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
