package X;

import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QtY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C688970QtY {
    public final boolean LIZ;
    public final RecordingSpeed LIZIZ;
    public final boolean LIZJ;

    public C688970QtY() {
        this(false, null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C688970QtY) {
            return CheckNpe.checkEqual(((C688970QtY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordSpeedConfigure:%s,%s,%s", LIZ());
    }

    public C688970QtY(boolean z, RecordingSpeed currentSpeed, int i) {
        z = (i & 1) != 0 ? false : z;
        currentSpeed = (i & 2) != 0 ? RecordingSpeed.NORMAL : currentSpeed;
        boolean z2 = (i & 4) != 0;
        Intrinsics.checkNotNullParameter(currentSpeed, "currentSpeed");
        this.LIZ = z;
        this.LIZIZ = currentSpeed;
        this.LIZJ = z2;
    }
}
